# Filename of this script
$ScriptFilename = "project-update.ps1"

# Path to this script
$Self = Join-Path $PSScriptRoot $ScriptFilename

# Define repository details
$Owner  = "stlouisn"
$Repo   = "fabric_template"
$Branch = "master"

# Define gradle properties filenames
$GradleProperties   = "gradle.properties"
$GradleTemplate     = "gradle-template.properties"

# Suppress download progress messages
$ProgressPreference = 'SilentlyContinue'

function DownloadUpdateScript {

    # Compute before-hash
    $BeforeHash = (Get-FileHash -Path $Self -Algorithm SHA256).Hash

    # Download update script
    Write-Host "Downloading: $ScriptFilename ..." -ForegroundColor Gray
    Invoke-WebRequest -Uri "$BaseRawUrl/$ScriptFilename" -OutFile $ScriptFilename -ErrorAction Stop
    if (-not (Test-Path -Path $ScriptFilename)) {
        Write-Host
        Write-Host "Failed to download file: $ScriptFilename" -ForegroundColor Red
        throw "Script execution stopped due to missing download file."
    }

    # Compute after-hash
    $AfterHash = (Get-FileHash -Path $Self -Algorithm SHA256).Hash

    # Exit if the script updated itself
    if ($BeforeHash -ne $AfterHash) {
        Write-Host
        Write-Host "Script updated. You will need to restart it." -ForegroundColor Red
        Write-Host
        return $true
    }
    return $false
}

function DownloadProjectFiles {

    # Ensure inspectionProfiles path exists
    $InspectionProfilesDirectory = ".idea/inspectionProfiles"
    New-Item -ItemType Directory -Path $InspectionProfilesDirectory -Force | Out-Null

    # Ensure dictionaries path exists
    $DictionariesDirectory = ".idea/dictionaries"
    New-Item -ItemType Directory -Path $DictionariesDirectory -Force | Out-Null

    # Path to the shared directory
    $SharedDictionary = ".idea/dictionaries/shared.xml"

    # Allow the shared dictionary to be overwritten
    if (Test-Path -Path $SharedDictionary) {
        (Get-Item -Path $SharedDictionary).IsReadOnly = $false
    }

    # List of files to download
    $FilesToDownload = @(
        ".idea\dictionaries\shared.xml"
        ".idea\inspectionProfiles\Project_Default.xml"
        ".idea\betterCommentsSettings.xml"
        ".editorconfig"
        ".gitattributes"
        ".gitignore"
        ".java-style.xml"
        "build.gradle"
        "build-spotless.gradle"
        "gradlew"
        "gradlew.bat"
        "project-build.ps1"
        "project-deleteTags.ps1"
        "project-fileStructure.ps1"
        "project-genSources.ps1"
        "project-runClient.ps1"
        "project-runDatagen.ps1"
        "project-runSpotless.ps1"
        "settings.gradle"
    )

    # Download files from repository
    foreach ($File in $FilesToDownload) {
        Write-Host "Downloading: $File ..." -ForegroundColor Gray
        Invoke-WebRequest -Uri "$BaseRawUrl/$File" -OutFile $File -ErrorAction Stop
        if (-not (Test-Path -Path $File)) {
            Write-Host
            Write-Host "Failed to download file: $File" -ForegroundColor Red
            throw "Script execution stopped due to missing download file."
        }
    }

    Write-Host

    # Protect the shared dictionary from accidental edits
    (Get-Item -Path $SharedDictionary).IsReadOnly = $true
}

function DownloadDocs {

    # Ensure docs path exists
    $DocsDirectory = "docs"
    New-Item -ItemType Directory -Path $DocsDirectory -Force | Out-Null

    # Download docs from repository
    $DocsTreeUrl = "https://api.github.com/repos/$Owner/$Repo/git/trees/${TreeSha}?recursive=1"
    $DocsTree = Invoke-RestMethod -Uri $DocsTreeUrl -Headers @{ "User-Agent" = "PowerShell" }
    $DocsPaths = $DocsTree.tree | Where-Object { $_.type -eq "blob" -and $_.path.StartsWith("docs/") } | ForEach-Object { $_.path }
    foreach ($SourcePath in $DocsPaths) {
        $DestinationDirectory = Split-Path -Parent $SourcePath
        if ($DestinationDirectory) {
            New-Item -ItemType Directory -Path $DestinationDirectory -Force | Out-Null
        }
        $EncodedPath = ($SourcePath -split "/" | ForEach-Object { [Uri]::EscapeDataString($_) }) -join "/"
        Write-Host "Downloading: $SourcePath" -ForegroundColor Gray
        Invoke-WebRequest -Uri "$BaseRawUrl/$EncodedPath" -OutFile $SourcePath -ErrorAction Stop
    }
    Write-Host
}

function DownloadAPIFiles {

    # Extract download_api boolean
    $DownloadDatagenLine = Get-Content $GradleTemplate | Where-Object { $_ -match '^\s*download_api\s*=' } | Select-Object -First 1
    if (-not $DownloadDatagenLine) {
        throw "Could not find 'download_api' in $GradleTemplate."
    }
    $DownloadDatagen = ($DownloadDatagenLine -replace '^\s*download_api\s*=\s*', '').Trim()

    # Return unless download_api is true
    if ($DownloadDatagen -ine "true") {
        Write-Host "API download is not enabled ... skipping" -ForegroundColor Gray
        Write-Host
        return
    }

    $SourceDirectory = "src/main/java/dev/mod_id"
    $DestinationDirectory = "src/main/java/$MavenDomain/$MavenArtifact"

    # Fetch the tree to detect version-specific overrides
    $TreeUrl = "https://api.github.com/repos/$Owner/$Repo/git/trees/${TreeSha}?recursive=1"
    $Tree = Invoke-RestMethod -Uri $TreeUrl -Headers @{ "User-Agent" = "PowerShell" }

    # List of files to download
    $FilesToDownload = @(
        "Constants.java"
    )

    # Download files from repository
    foreach ($File in $FilesToDownload) {
        $SourcePath = "$SourceDirectory/$File"
        $VersionSourcePath = "versions/$MinecraftVersion/$SourcePath"
        if ($Tree.tree | Where-Object { $_.type -eq "blob" -and $_.path -eq $VersionSourcePath }) {
            $SourcePath = $VersionSourcePath
        }
        $DestinationPath = "$DestinationDirectory/$File"
        Write-Host "Downloading: $File ..." -ForegroundColor Gray
        Invoke-WebRequest -Uri "$BaseRawUrl/$SourcePath" -OutFile $DestinationPath -ErrorAction Stop
        if (-not (Test-Path -Path $DestinationPath)) {
            Write-Host
            Write-Host "Failed to download file: $File" -ForegroundColor Red
            throw "Script execution stopped due to missing download file."
        }
        $Content = [System.IO.File]::ReadAllText($DestinationPath)
        $Content = $Content.Replace("dev.mod_id", $MavenGroup)
        $Content = $Content.Replace('"mod_id"', '"' + $ModId + '"')
        $Content = $Content.Replace('"mod_name"', '"' + $ModName + '"')
        [System.IO.File]::WriteAllText($DestinationPath, $Content, [System.Text.UTF8Encoding]::new($false))
    }
    Write-Host
}

function DownloadDatagenFiles {

    # Extract download_datagen boolean
    $DownloadDatagenLine = Get-Content $GradleTemplate | Where-Object { $_ -match '^\s*download_datagen\s*=' } | Select-Object -First 1
    if (-not $DownloadDatagenLine) {
        throw "Could not find 'download_datagen' in $GradleTemplate."
    }
    $DownloadDatagen = ($DownloadDatagenLine -replace '^\s*download_datagen\s*=\s*', '').Trim()

    # Return unless download_datagen is true
    if ($DownloadDatagen -ine "true") {
        Write-Host "Datagen download is not enabled ... skipping" -ForegroundColor Gray
        Write-Host
        return
    }

    $DatagenDirectory = "src/main/java/$MavenDomain/$MavenArtifact/datagen"

    # Ensure datagen paths exist
    New-Item -ItemType Directory -Path $DatagenDirectory/adapter -Force | Out-Null
    New-Item -ItemType Directory -Path $DatagenDirectory/compat -Force | Out-Null
    New-Item -ItemType Directory -Path $DatagenDirectory/provider -Force | Out-Null

    # List of mapped folders to download
    $FolderMappings = @(
        @{
            Source      = "src/main/java/dev/mod_id/datagen/builder"
            Destination = "$DatagenDirectory/builder"
        },
        @{
            Source      = "src/main/java/dev/mod_id/datagen/model"
            Destination = "$DatagenDirectory/model"
        },
        @{
            Source      = "src/main/java/dev/mod_id/datagen/util"
            Destination = "$DatagenDirectory/util"
        }
    )

    # Conditionally append the data folder mapping if it does not exist
    $DatagenDataDirectory = "$DatagenDirectory/data"
    if (-not (Test-Path -Path $DatagenDataDirectory)) {
        $FolderMappings +=
        @{
            Source      = "src/main/java/dev/mod_id/datagen/data"
            Destination = $DatagenDataDirectory
        }
    }

    # Download folder contents from repository
    $TreeUrl = "https://api.github.com/repos/$Owner/$Repo/git/trees/${TreeSha}?recursive=1"
    $Tree = Invoke-RestMethod -Uri $TreeUrl -Headers @{ "User-Agent" = "PowerShell" }
    foreach ($Mapping in $FolderMappings) {
        $SourcePrefix = "$($Mapping.Source)/"
        $VersionSourcePrefix = "versions/$MinecraftVersion/$($Mapping.Source)/"
        $Paths = $Tree.tree | Where-Object {
            $_.type -eq "blob" -and ($_.path.StartsWith($SourcePrefix) -or $_.path.StartsWith($VersionSourcePrefix))
        } | ForEach-Object { $_.path } | Sort-Object
        foreach ($SourcePath in $Paths) {
            if ($SourcePath.StartsWith($VersionSourcePrefix)) {
                $RelativePath = $SourcePath.Substring($VersionSourcePrefix.Length)
            }
            else {
                $RelativePath = $SourcePath.Substring($SourcePrefix.Length)
            }
            $DestinationPath = Join-Path $Mapping.Destination $RelativePath
            $DestinationDirectory = Split-Path -Parent $DestinationPath
            New-Item -ItemType Directory -Path $DestinationDirectory -Force | Out-Null
            $EncodedPath = ($SourcePath -split "/" | ForEach-Object { [Uri]::EscapeDataString($_) }) -join "/"
            Write-Host "Downloading: $DestinationPath" -ForegroundColor Gray
            Invoke-WebRequest -Uri "$BaseRawUrl/$EncodedPath" -OutFile $DestinationPath -ErrorAction Stop
            $Content = [System.IO.File]::ReadAllText($DestinationPath)
            $Content = $Content.Replace("dev.mod_id", $MavenGroup)
            $Content = $Content.Replace('"mod_id"', '"' + $ModId + '"')
            $Content = $Content.Replace('"mod_name"', '"' + $ModName + '"')
            [System.IO.File]::WriteAllText($DestinationPath, $Content, [System.Text.UTF8Encoding]::new($false))
        }
        Write-Host
    }

    # Ensure datagen/adapter path exist
    $AdapterDirectory = "src/main/java/$MavenDomain/$MavenArtifact/datagen/adapter"
    New-Item -ItemType Directory -Path $AdapterDirectory -Force | Out-Null

    # Ensure datagen/compat/create path exist
    $CompatCreateDirectory = "src/main/java/$MavenDomain/$MavenArtifact/datagen/compat/create"
    New-Item -ItemType Directory -Path $CompatCreateDirectory -Force | Out-Null

    # Ensure datagen/provider path exist
    $ProviderDirectory = "src/main/java/$MavenDomain/$MavenArtifact/datagen/provider"
    New-Item -ItemType Directory -Path $ProviderDirectory -Force | Out-Null

    $SourceDirectory = "src/main/java/dev/mod_id/datagen"
    $DestinationDirectory = "src/main/java/$MavenDomain/$MavenArtifact/datagen"

    # List of files to download
    $FilesToDownload = @(
        "adapter\package-info.java"
        "compat\create\package-info.java"
        "provider\package-info.java"
    )

    # Download files from repository
    foreach ($File in $FilesToDownload) {
        $SourcePath = "$SourceDirectory/$File"
        $DestinationPath = "$DestinationDirectory/$File"
        Write-Host "Downloading: $File ..." -ForegroundColor Gray
        Invoke-WebRequest -Uri "$BaseRawUrl/$SourcePath" -OutFile $DestinationPath -ErrorAction Stop
        if (-not (Test-Path -Path $DestinationPath)) {
            Write-Host
            Write-Host "Failed to download file: $File" -ForegroundColor Red
            throw "Script execution stopped due to missing download file."
        }
        $Content = [System.IO.File]::ReadAllText($DestinationPath)
        $Content = $Content.Replace("dev.mod_id", $MavenGroup)
        $Content = $Content.Replace('"mod_id"', '"' + $ModId + '"')
        $Content = $Content.Replace('"mod_name"', '"' + $ModName + '"')
        [System.IO.File]::WriteAllText($DestinationPath, $Content, [System.Text.UTF8Encoding]::new($false))
    }
    Write-Host
}

function ExtractMinecraftVersion {

    # Extract minecraft version
    $MinecraftVersionLine = Get-Content $GradleTemplate |Where-Object { $_ -match '^\s*minecraft_version\s*=' } |Select-Object -First 1
    if (-not $MinecraftVersionLine) {
        throw "Could not find 'minecraft_version' in $GradleTemplate."
    }

    # Return minecraft version
    return ($MinecraftVersionLine -replace '^\s*minecraft_version\s*=\s*', '').Trim()
}

function ExtractMavenGroup {

    # Extract maven group
    $MavenGroupLine = Get-Content $GradleTemplate |Where-Object { $_ -match '^\s*maven_group\s*=' } |Select-Object -First 1
    if (-not $MavenGroupLine) {
        throw "Could not find 'maven_group' in $GradleTemplate."
    }

    # Return maven group
    return ($MavenGroupLine -replace '^\s*maven_group\s*=\s*', '').Trim()
}

function ExtractMavenDomain {

    # Required param
    param([string]$MavenGroup)

    # Extract maven domain
    $MavenParts = $MavenGroup.Split('.')
    if ($MavenParts.Length -lt 2) {
        throw "Invalid maven_group value '$MavenGroup'; expected at least two dot-separated segments."
    }

    # Return maven domain
    return $MavenParts[0..($MavenParts.Length - 2)] -join [IO.Path]::DirectorySeparatorChar
}

function ExtractMavenArtifact {

    # Required param
    param([string]$MavenGroup)

    # Extract maven artifact
    $MavenParts = $MavenGroup.Split('.')
    if ($MavenParts.Length -lt 2) {
        throw "Invalid maven_group value '$MavenGroup'; expected at least two dot-separated segments."
    }

    # Return maven artifact
    return $MavenParts[-1]
}

function ExtractModId {

    # Extract mod id
    $ModIdLine = Get-Content $GradleTemplate |Where-Object { $_ -match '^\s*mod_id\s*=' } |Select-Object -First 1
    if (-not $ModIdLine) {
        throw "Could not find 'mod_id' in $GradleTemplate."
    }

    # Return mod id
    return ($ModIdLine -replace '^\s*mod_id\s*=\s*', '').Trim()
}

function ExtractModName {

    # Extract mod name
    $ModNameLine = Get-Content $GradleTemplate |Where-Object { $_ -match '^\s*mod_name\s*=' } |Select-Object -First 1
    if (-not $ModNameLine) {
        throw "Could not find 'mod_name' in $GradleTemplate."
    }

    # Return mod name
    return ($ModNameLine -replace '^\s*mod_name\s*=\s*', '').Trim()
}

function UpdateGradleProperties {

    # Build gradle properties
    try {
        Write-Host "Combining '$GradleTemplate', 'project-versions.properties', and 'versions/$MinecraftVersion/project-versions.properties' into '$GradleProperties'" -ForegroundColor Yellow
        (Get-Content -Path $GradleTemplate -Raw -ErrorAction Stop).TrimStart().TrimEnd() | Set-Content -Path $GradleProperties -Force -ErrorAction Stop
        Add-Content -Path $GradleProperties -Value "" -ErrorAction Stop
        ((Invoke-WebRequest -Uri "$BaseRawUrl/project-versions.properties" -ErrorAction Stop).Content.TrimStart().TrimEnd() -split '\r?\n' | Select-Object -Skip 2) | Add-Content -Path $GradleProperties -ErrorAction Stop
        Add-Content -Path $GradleProperties -Value "" -ErrorAction Stop
        ((Invoke-WebRequest -Uri "$BaseRawUrl/versions/$MinecraftVersion/project-versions.properties" -ErrorAction Stop).Content.TrimStart().TrimEnd() -split '\r?\n' | Select-Object -Skip 2) | Add-Content -Path $GradleProperties -ErrorAction Stop
    } catch {
        Write-Host
        Write-Host "Failed to generate '$GradleProperties': $_" -ForegroundColor Red
        throw "Script execution stopped because required property files could not be processed."
    }

    Write-Host
    Write-Host "Generated '$GradleProperties' successfully." -ForegroundColor Green
}

function UpdateGradleWrapper {

    # Fetch Gradle versions
    $gradleVersions = Invoke-RestMethod "https://services.gradle.org/versions/all"

    # Find the latest stable release
    $gradleLatest = ($gradleVersions | Where-Object { $_.current -eq $true }).version

    # Update the Gradle Wrapper to the latest version
    ./gradlew --console=colored wrapper --quiet --gradle-version $gradleLatest --distribution-type bin
    Write-Host
    Write-Host "Gradle Wrapper: $gradleLatest" -ForegroundColor Green
}

# Forcefully terminate all java.exe processes silently
Stop-Process -Name "java" -Force -ErrorAction SilentlyContinue

Write-Host
Write-Host "Updating '$ModName' project..." -ForegroundColor Cyan
Write-Host

# Fetch the latest Commit SHA
Write-Host "Fetching latest Commit SHA for '$Branch'..." -ForegroundColor Yellow
try {
    $ApiUrl = "https://api.github.com/repos/$Owner/$Repo/commits/$Branch"
    $CommitInfo = Invoke-RestMethod -Uri $ApiUrl -Headers @{ "User-Agent" = "PowerShell" }
    $CommitSha = $CommitInfo.sha
    $TreeSha = $CommitInfo.commit.tree.sha
    Write-Host
    Write-Host "Latest Commit: $CommitSha" -ForegroundColor Green
} catch {
    Write-Host
    Write-Host "Failed to fetch commit SHA, falling back to branch name..." -ForegroundColor Red
    $CommitSha = $Branch
}

# Base URL for GitHub raw content
$BaseRawUrl = "https://raw.githubusercontent.com/$Owner/$Repo/$CommitSha"

# Extract properties
$MinecraftVersion = ExtractMinecraftVersion
$MavenGroup = ExtractMavenGroup
$MavenDomain = ExtractMavenDomain($MavenGroup)
$MavenArtifact = ExtractMavenArtifact($MavenGroup)
$ModId = ExtractModId
$ModName = ExtractModName

Write-Host
Write-Host "Downloading files..." -ForegroundColor Yellow
Write-Host

# Download this script and exit if it changed
if (DownloadUpdateScript) {
    exit 1
}

# Download template files
DownloadProjectFiles

# Download docs
DownloadDocs

# Download API files
DownloadAPIFiles

# Download datagen files
DownloadDatagenFiles

Write-Host "Downloads complete." -ForegroundColor Green
Write-Host

# Update gradle properties
UpdateGradleProperties

# Update gradle wrapper
UpdateGradleWrapper

Write-Host
