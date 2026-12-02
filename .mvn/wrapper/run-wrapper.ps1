param([Parameter(ValueFromRemainingArguments = $true)][string[]]$MavenArgs)

$propsPath = Join-Path $PSScriptRoot "maven-wrapper.properties"
$verLine = Get-Content $propsPath | Where-Object { $_ -match '^distributionUrl=' }
$ver = ($verLine -replace '^distributionUrl=','') -replace '\\',''
$zip = Join-Path $env:TEMP "maven-wrapper-dist.zip"
$dir = Join-Path $env:TEMP "maven-wrapper-unpacked"

if (-not (Test-Path $dir)) {
    Invoke-WebRequest -Uri $ver -OutFile $zip
    Expand-Archive -Path $zip -DestinationPath $dir -Force
}

$mvn = Get-ChildItem -Path $dir -Recurse -Filter "mvn.cmd" | Select-Object -First 1
if (-not $mvn) {
    throw "No se encontro mvn.cmd dentro de $dir"
}

& $mvn.FullName @MavenArgs
exit $LASTEXITCODE
