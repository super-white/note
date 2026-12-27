<#
.SYNOPSIS
    重新生成 algorithm-core 的算法索引（algorithm-index.txt）。

.DESCRIPTION
    algorithm-service 启动时会读取 algorithm-core/src/main/resources/algorithm-index.txt 来发现
    所有带 main 方法的类。打包成 fat jar 后类被塞进 BOOT-INF/lib，运行时扫不到，所以索引是
    打包场景下的唯一可靠来源。

    平时用 IDE / mvn spring-boot:run 时，服务还会额外扫描 class 目录，新增的类不用跑这个脚本
    也能立刻出现；但**提交前建议跑一次**，保证打包后的行为一致。

.EXAMPLE
    pwsh tools/Generate-AlgorithmIndex.ps1
#>
param(
    [string]$RepoRoot = (Resolve-Path (Join-Path $PSScriptRoot '..')).Path
)

$javaRoot = Join-Path $RepoRoot 'algorithm-core\src\main\java'
$target = Join-Path $RepoRoot 'algorithm-core\src\main\resources\algorithm-index.txt'

if (-not (Test-Path -LiteralPath $javaRoot)) {
    throw "找不到算法源码目录：$javaRoot"
}

New-Item -ItemType Directory -Force -Path (Split-Path -Parent $target) | Out-Null

$entries = foreach ($file in Get-ChildItem -LiteralPath $javaRoot -Recurse -File -Filter *.java) {
    $text = [IO.File]::ReadAllText($file.FullName)
    $mainMatches = [regex]::Matches($text, 'static\s+void\s+main')
    if ($mainMatches.Count -eq 0) { continue }

    $pkgMatch = [regex]::Match($text, '(?m)^\s*package\s+([\w\.]+)\s*;')
    $package = if ($pkgMatch.Success) { $pkgMatch.Groups[1].Value } else { '' }
    $className = [IO.Path]::GetFileNameWithoutExtension($file.Name)
    $prefix = if ($package) { "$package." } else { '' }

    # 文件名同名类一定先作为候选
    "$prefix$className"

    # 有的刷题文件把 main 写在内层 class 里（例如 A01Sort 里的 SmallSum），
    # 这种情况二进制名是 Outer$Inner。这里把可能的写法都作为候选抛出去，
    # 真正的判定交给运行时反射，不满足 main 签名的候选会被丢弃。
    foreach ($mainMatch in $mainMatches) {
        $before = $text.Substring(0, $mainMatch.Index)
        $classMatches = [regex]::Matches($before, '(?:class|record|enum)\s+(\w+)')
        if ($classMatches.Count -eq 0) { continue }
        $inner = $classMatches[$classMatches.Count - 1].Groups[1].Value
        if ($inner -ne $className) {
            "$prefix$className`$$inner"
            "$prefix$inner"
        }
    }
}

$sorted = @($entries | Sort-Object -Unique)
[IO.File]::WriteAllLines($target, $sorted, (New-Object System.Text.UTF8Encoding $false))
Write-Output ("index written: {0} entries -> {1}" -f $sorted.Count, $target)
