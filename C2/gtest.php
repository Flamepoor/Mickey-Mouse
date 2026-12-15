<?php
header('Content-Type: text/plain; charset=utf-8');
echo "GTEST OK\n";
echo "PHP: " . PHP_VERSION . "\n";
echo "DIR: " . __DIR__ . "\n";
echo "TIME: " . date('c') . "\n\n";

$chalim = __DIR__ . "/chalim.php";
echo "chalim: " . (file_exists($chalim) ? "found" : "MISSING") . "\n";
if (!file_exists($chalim)) { exit; }

include $chalim;
echo "token: " . (empty($bot_token) ? "EMPTY" : substr($bot_token, 0, 15) . "...") . "\n";
echo "id_sender: " . (isset($id_sender) ? $id_sender : "MISSING") . "\n\n";

if (empty($bot_token) || empty($id_sender)) {
    echo "STOP: token or id_sender missing\n";
    exit;
}

$url = "https://api.telegram.org/bot{$bot_token}/sendMessage";
$ch = curl_init($url);
curl_setopt_array($ch, [
    CURLOPT_RETURNTRANSFER => true,
    CURLOPT_POST => true,
    CURLOPT_TIMEOUT => 20,
    CURLOPT_POSTFIELDS => [
        'chat_id' => $id_sender,
        'text' => "GTEST from server time=" . date('c')
    ]
]);
$r = curl_exec($ch);
$err = curl_error($ch);
$code = curl_getinfo($ch, CURLINFO_HTTP_CODE);
curl_close($ch);

echo "http: $code\n";
echo "curl_err: $err\n";
echo "response: $r\n";
