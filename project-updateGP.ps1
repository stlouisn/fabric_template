## Forcefully terminate all java.exe processes silently
Stop-Process -Name "java" -Force -ErrorAction SilentlyContinue

# Define the Gradle properties file path
$GradleProperties = Join-Path $PSScriptRoot "gradle.properties"

# Define the Gradle template file path
$GradleTemplate = Join-Path $PSScriptRoot "gradle-template.properties"
if (-not (Test-Path $GradleTemplate)) {
    throw "Gradle template properties file not found: $GradleTemplate"
}

# Define the project versions file path
$ProjectVersions = Join-Path $PSScriptRoot "project-versions.properties"
if (-not (Test-Path $ProjectVersions)) {
    throw "Project versions properties file not found: $ProjectVersions"
}

# Resolve the Minecraft version
$MinecraftVersionLine = Get-Content $GradleTemplate | Where-Object { $_ -match '^\s*minecraft_version\s*=' } | Select-Object -First 1
if (-not $MinecraftVersionLine) {
    throw "Could not find 'minecraft_version' in $GradleTemplate."
}
$MinecraftVersion = ($MinecraftVersionLine -replace '^\s*minecraft_version\s*=\s*', '').Trim()

# Define the version-specific project versions file path
$VersionProjectVersions = Join-Path $PSScriptRoot "versions\$MinecraftVersion\project-versions.properties"
if (-not (Test-Path $VersionProjectVersions)) {
    throw "Version properties file not found: $VersionProjectVersions"
}

# Build gradle properties
try {
    Write-Host
    Write-Host "Combining '$(Split-Path -Leaf $GradleTemplate)', '$(Split-Path -Leaf $ProjectVersions)', and 'versions/$MinecraftVersion/$(Split-Path -Leaf $VersionProjectVersions)' into '$(Split-Path -Leaf $GradleProperties)'" -ForegroundColor Yellow
    (Get-Content -Path $GradleTemplate -Raw -ErrorAction Stop).TrimStart().TrimEnd() | Set-Content -Path $GradleProperties -Force -ErrorAction Stop
    Add-Content -Path $GradleProperties -Value "" -ErrorAction Stop
    (Get-Content -Path $ProjectVersions -ErrorAction Stop | Select-Object -Skip 2).TrimStart().TrimEnd() | Add-Content -Path $GradleProperties -ErrorAction Stop
    Add-Content -Path $GradleProperties -Value "" -ErrorAction Stop
    (Get-Content -Path $VersionProjectVersions -ErrorAction Stop | Select-Object -Skip 2).TrimStart().TrimEnd() | Add-Content -Path $GradleProperties -ErrorAction Stop
} catch {
    Write-Host
    Write-Host "Failed to generate '$GradleProperties': $_" -ForegroundColor Red
    throw "Script execution stopped because required property files could not be processed."
}

# Display script result
Write-Host
Write-Host "Generated '$GradleProperties' successfully." -ForegroundColor Green
Write-Host
