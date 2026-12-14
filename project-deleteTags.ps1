Write-Host

# Retrieve all local tags
$Tags = @(git tag --list)
if ($LASTEXITCODE -ne 0) {
    Write-Error "Failed to list local tags."
    Write-Host
    exit 1
}

# Handle the case where there are no local tags to delete.
if ($Tags.Count -eq 0) {
    Write-Host "No local tags found." -ForegroundColor Yellow
    Write-Host
    Exit
}

# Delete each local tag
foreach ($Tag in $Tags) {
    if ([string]::IsNullOrWhiteSpace($Tag)) {
        continue
    }
    Write-Host "Deleting tag: $Tag" -ForegroundColor Gray
    git tag --delete $Tag | Out-Null
}

Write-Host
Write-Host "Deleted $($Tags.Count) local tag(s)." -ForegroundColor Green

Write-Host
