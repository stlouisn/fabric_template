## Forcefully terminate all java.exe processes silently
Stop-Process -Name "java" -Force -ErrorAction SilentlyContinue

$wrapperProperties = Join-Path $PSScriptRoot "gradle\wrapper\gradle-wrapper.properties"
if (-not (Test-Path $wrapperProperties)) {
    throw "Gradle wrapper properties file not found: $wrapperProperties"
}

$gradlew = Join-Path $PSScriptRoot "gradlew.bat"
if (-not (Test-Path $gradlew)) {
    throw "Gradle wrapper script not found: $gradlew"
}

# Fetch Gradle versions
$gradleVersions = Invoke-RestMethod "https://services.gradle.org/versions/all"

# Find the latest stable release
$gradleLatest = ( $gradleVersions | Where-Object { $_.current -eq $true } | Select-Object -First 1 ).version
if ([string]::IsNullOrWhiteSpace($gradleLatest)) {
    throw "Could not determine the latest stable Gradle version."
}

$distributionUrl = "distributionUrl=https\://services.gradle.org/distributions/gradle-$gradleLatest-bin.zip"

$properties = [System.IO.File]::ReadAllText($wrapperProperties)

if ($properties -match '(?m)^distributionUrl=.*$') {
    $properties = [regex]::Replace(
        $properties,
        '(?m)^distributionUrl=.*$',
        [System.Text.RegularExpressions.MatchEvaluator]{
            param($match)
            return $distributionUrl
        },
        1
    )
} else {
    $properties = $properties.TrimEnd() + "`r`n$distributionUrl`r`n"
}

$utf8NoBom = New-Object System.Text.UTF8Encoding($false)
[System.IO.File]::WriteAllText($wrapperProperties, $properties, $utf8NoBom)

# Update the Gradle Wrapper to the latest version
& $gradlew --console=colored wrapper --gradle-version $gradleLatest --distribution-type bin

if ($LASTEXITCODE -ne 0) {
    throw "Gradle wrapper update failed with exit code $LASTEXITCODE."
}

Write-Host
Write-Host "Gradle Wrapper: $gradleLatest" -ForegroundColor Green
Write-Host
