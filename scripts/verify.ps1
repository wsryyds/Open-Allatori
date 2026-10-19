param(
    [switch]$SkipBuild
)

# Unified verification entry. Delegates to Gradle, the single authoritative build.
#   .\scripts\verify.ps1              full verify (compile + jar + smoke)
#   .\scripts\verify.ps1 -SkipBuild   smoke only (reuse existing jar)

$ErrorActionPreference = "Stop"
$projectDir = [System.IO.Path]::GetFullPath((Join-Path $PSScriptRoot ".."))
$gradlew = Join-Path $projectDir "gradlew.bat"

if (-not (Test-Path -LiteralPath $gradlew)) {
    throw "gradlew.bat not found: $gradlew"
}

Push-Location $projectDir
try {
    if ($SkipBuild) {
        & $gradlew --console=plain smokeTest
    } else {
        & $gradlew --console=plain check
    }
    if ($LASTEXITCODE -ne 0) {
        throw "Gradle failed with exit code $LASTEXITCODE"
    }
} finally {
    Pop-Location
}

Write-Host "VERIFY OK: Gradle build and smoke test passed"