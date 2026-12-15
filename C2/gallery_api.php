<?php
header('Content-Type: application/json; charset=utf-8');
header('Access-Control-Allow-Origin: *');
header('Cache-Control: no-store, no-cache, must-revalidate');

function gallery_dirs_root() {
    $roots = [__DIR__ . '/gallery', __DIR__ . '/user/gallery'];
    $out = [];
    foreach ($roots as $r) {
        if (is_dir($r)) $out[] = $r;
    }
    return $out;
}

function resolve_gallery_dir($id) {
    $id = preg_replace('/[^a-zA-Z0-9_-]/', '', (string)$id);
    if ($id === '' || strlen($id) < 4) return [null, null, $id];

    // exact match
    foreach (gallery_dirs_root() as $root) {
        $c = $root . '/' . $id;
        if (is_dir($c)) {
            $prefix = (strpos(str_replace('\\', '/', $c), '/user/gallery/') !== false)
                ? ('user/gallery/' . rawurlencode($id) . '/')
                : ('gallery/' . rawurlencode($id) . '/');
            return [$c, $prefix, $id];
        }
    }

    // session file: user/{device}-gallery-session.txt may hold live id
    $sess = __DIR__ . '/user/' . $id . '-gallery-session.txt';
    if (is_file($sess)) {
        $prev = trim((string)@file_get_contents($sess));
        $parts = explode('|', $prev);
        $gid = !empty($parts[0]) ? preg_replace('/[^a-zA-Z0-9_-]/', '', $parts[0]) : '';
        if ($gid !== '') {
            foreach (gallery_dirs_root() as $root) {
                $c = $root . '/' . $gid;
                if (is_dir($c)) {
                    $prefix = (strpos(str_replace('\\', '/', $c), '/user/gallery/') !== false)
                        ? ('user/gallery/' . rawurlencode($gid) . '/')
                        : ('gallery/' . rawurlencode($gid) . '/');
                    return [$c, $prefix, $gid];
                }
            }
        }
    }

    // prefix search: id is device_id → newest folder starting with it
    $best = null;
    $bestM = 0;
    $bestId = $id;
    $bestPrefix = null;
    foreach (gallery_dirs_root() as $root) {
        foreach (@scandir($root) ?: [] as $d) {
            if ($d === '.' || $d === '..') continue;
            if (strpos($d, $id) !== 0) continue;
            $p = $root . '/' . $d;
            if (!is_dir($p)) continue;
            $m = @filemtime($p) ?: 0;
            if ($m >= $bestM) {
                $bestM = $m;
                $best = $p;
                $bestId = $d;
                $bestPrefix = (strpos(str_replace('\\', '/', $p), '/user/gallery/') !== false)
                    ? ('user/gallery/' . rawurlencode($d) . '/')
                    : ('gallery/' . rawurlencode($d) . '/');
            }
        }
    }
    if ($best) return [$best, $bestPrefix, $bestId];

    // dead full gid (deleted album) → fall back to newest folder for device prefix
    if (strpos($id, '_') !== false) {
        $devPrefix = explode('_', $id)[0];
        if (strlen($devPrefix) >= 4) {
            $best = null;
            $bestM = 0;
            $bestId = $devPrefix;
            $bestPrefix = null;
            foreach (gallery_dirs_root() as $root) {
                foreach (@scandir($root) ?: [] as $d) {
                    if ($d === '.' || $d === '..') continue;
                    if (strpos($d, $devPrefix) !== 0) continue;
                    $p = $root . '/' . $d;
                    if (!is_dir($p)) continue;
                    $m = @filemtime($p) ?: 0;
                    if ($m >= $bestM) {
                        $bestM = $m;
                        $best = $p;
                        $bestId = $d;
                        $bestPrefix = (strpos(str_replace('\\', '/', $p), '/user/gallery/') !== false)
                            ? ('user/gallery/' . rawurlencode($d) . '/')
                            : ('gallery/' . rawurlencode($d) . '/');
                    }
                }
            }
            if ($best) return [$best, $bestPrefix, $bestId];
        }
    }
    return [null, null, $id];
}

$idIn = isset($_GET['id']) ? (string)$_GET['id'] : '';
list($dir, $prefix, $id) = resolve_gallery_dir($idIn);

if (!$dir) {
    echo json_encode([
        'ok' => false,
        'error' => 'gallery not found',
        'id' => $idIn,
        'count' => 0,
        'images' => [],
    ], JSON_UNESCAPED_UNICODE);
    exit;
}

$offset = isset($_GET['offset']) ? max(0, (int)$_GET['offset']) : 0;
$limit  = isset($_GET['limit'])  ? min(60, max(1, (int)$_GET['limit'])) : 36;
$after  = isset($_GET['after'])  ? basename((string)$_GET['after']) : '';

$files = [];
foreach (@scandir($dir) ?: [] as $f) {
    if ($f === false || $f[0] === '.') continue;
    $ext = strtolower(pathinfo($f, PATHINFO_EXTENSION));
    if (in_array($ext, ['jpg', 'jpeg', 'png', 'gif', 'webp', 'bmp'], true)) {
        $files[] = $f;
    }
}
natcasesort($files);
$files = array_values($files);
$total = count($files);

if ($after !== '') {
    $pos = array_search($after, $files, true);
    if ($pos === false) {
        $slice = array_slice($files, $offset, $limit);
    } else {
        $slice = array_slice($files, $pos + 1, $limit);
    }
} else {
    $slice = array_slice($files, $offset, $limit);
}

$baseUrl = @trim(@file_get_contents(__DIR__ . '/data/web_base.txt'));
if (!$baseUrl) {
    $scheme = (!empty($_SERVER['HTTPS']) && $_SERVER['HTTPS'] !== 'off') ? 'https' : 'http';
    $host = isset($_SERVER['HTTP_HOST']) ? $_SERVER['HTTP_HOST'] : '';
    $baseUrl = $scheme . '://' . $host;
}
$baseUrl = rtrim($baseUrl, '/');

$images = [];
foreach ($slice as $f) {
    $images[] = [
        'src'  => $baseUrl . '/' . $prefix . rawurlencode($f),
        'name' => $f,
    ];
}

$model = '';
$metaPath = $dir . '/meta.json';
if (is_file($metaPath)) {
    $meta = @json_decode(@file_get_contents($metaPath), true);
    if (is_array($meta) && !empty($meta['model'])) $model = (string)$meta['model'];
}

$mtime = @filemtime($dir) ?: time();

echo json_encode([
    'ok'       => true,
    'id'       => $id,
    'count'    => $total,
    'offset'   => $offset,
    'limit'    => $limit,
    'after'    => $after,
    'model'    => $model,
    'mtime'    => $mtime,
    'has_more' => ($after === '' && ($offset + count($slice)) < $total),
    'images'   => $images,
], JSON_UNESCAPED_SLASHES | JSON_UNESCAPED_UNICODE);
