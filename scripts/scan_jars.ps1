Add-Type -AssemblyName System.IO.Compression.FileSystem
$libs = Get-ChildItem 'target\real-estate-portal\WEB-INF\lib' -Filter *.jar -ErrorAction SilentlyContinue
$found = $false
foreach ($jar in $libs) {
    try {
        $zip = [System.IO.Compression.ZipFile]::OpenRead($jar.FullName)
        foreach ($entry in $zip.Entries) {
            if ($entry.FullName -like '*com/sun/faces*' -or $entry.FullName -like '*javax/servlet/jsp*' -or $entry.FullName -like '*javax/faces*' -or $entry.FullName -like '*javax/servlet*') {
                Write-Output "$($jar.Name): $($entry.FullName)"
                $found = $true
                break
            }
        }
        $zip.Dispose()
    } catch {
        Write-Output "ERROR reading $($jar.Name): $($_.Exception.Message)"
    }
}
if (-not $found) { Write-Output 'No matches found' }
