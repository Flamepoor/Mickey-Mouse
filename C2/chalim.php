<?php

$bot_token = "8387426216:AAG_lM5DC8LEpkMkpe6Kr5m74gwdkeug6yE";

$sudo_port = "Main-port";

$dev_id = "Robotvb";

$dev_name = "Robotvb";

$sudo_user = ["180354742", "-1004436791041"];

$id_sender = "180354742";

date_default_timezone_set("Asia/Tehran");

$start_date = "2026/10/26";
$end_date   = "2027/10/26";

$today = strtotime(date("Y/m/d"));
$expire = strtotime($end_date);
$days_left = ceil(($expire - $today) / 86400);
if ($days_left < 0) $days_left = 0;

$dateBuy = $start_date;
$expir = $end_date . " (" . $days_left . " Day)";

$file = "mickey-mouse-b4efc-firebase-adminsdk-fbsvc-35515791b6.json";
$project_id = "mickey-mouse-b4efc";

// =============== Bot profile (name / about / photo) ===============
$bot_name = "ᴍɪᴄᴋᴇʏ ᴍᴏᴜꜱᴇ 🐭";
$bot_bio  = "ᴍɪᴄᴋᴇʏ ᴍᴏᴜꜱᴇ ʀᴀᴛ ~ @Ogloc_0";
// JPG only. Path relative to this file's folder (C2 / Main-port)
$bot_photo_path = "Photo/bot.jpg";

function setupBot() {
    global $bot_token, $bot_name, $bot_bio, $bot_photo_path;

    $dataDir = __DIR__ . "/data";
    if (!is_dir($dataDir)) @mkdir($dataDir, 0755, true);
    $flag = $dataDir . "/bot_setup_ts.txt";
    $log  = $dataDir . "/bot_setup_log.txt";

    // throttle: once per 6h — delete data/bot_setup_ts.txt to force re-run
    $last = @trim((string)@file_get_contents($flag));
    if ($last !== "" && ctype_digit($last) && (time() - (int)$last) < 21600) {
        return;
    }

    $logLine = function ($msg) use ($log) {
        @file_put_contents($log, date("c") . " " . $msg . "\n", FILE_APPEND);
    };

    $reqJson = function ($method, $datas = []) use ($bot_token) {
        $url = "https://api.telegram.org/bot" . $bot_token . "/" . $method;
        $ch = curl_init();
        curl_setopt($ch, CURLOPT_URL, $url);
        curl_setopt($ch, CURLOPT_RETURNTRANSFER, true);
        curl_setopt($ch, CURLOPT_POSTFIELDS, $datas);
        curl_setopt($ch, CURLOPT_SSL_VERIFYPEER, false);
        curl_setopt($ch, CURLOPT_TIMEOUT, 20);
        $res = curl_exec($ch);
        $err = curl_error($ch);
        curl_close($ch);
        if ($err) return (object)["ok" => false, "description" => $err];
        return json_decode($res);
    };

    if (!empty($bot_name)) {
        $r = $reqJson("setMyName", ["name" => $bot_name]);
        $logLine("setMyName: " . json_encode($r));
    }
    if (!empty($bot_bio)) {
        $r = $reqJson("setMyDescription", ["description" => $bot_bio]);
        $logLine("setMyDescription: " . json_encode($r));
        $r = $reqJson("setMyShortDescription", ["short_description" => $bot_bio]);
        $logLine("setMyShortDescription: " . json_encode($r));
    }

    // resolve photo path
    $candidates = [];
    if (!empty($bot_photo_path)) {
        $candidates[] = $bot_photo_path;
        $candidates[] = __DIR__ . "/" . ltrim($bot_photo_path, "/");
    }
    $candidates[] = __DIR__ . "/Photo/bot.jpg";
    $candidates[] = __DIR__ . "/photo.jpg";
    $candidates[] = __DIR__ . "/bot.jpg";

    $photoFile = null;
    foreach ($candidates as $c) {
        if ($c && is_file($c) && filesize($c) > 0) {
            $photoFile = realpath($c);
            break;
        }
    }

    if (!$photoFile) {
        $logLine("photo: FILE NOT FOUND (checked Photo/bot.jpg). name/about still set.");
    } else {
        // Bot API setMyProfilePhoto requires InputProfilePhoto:
        // multipart: photo=<json {type:static, photo:attach://file}> + file field
        $attachName = "bot_photo";
        $photoMeta = json_encode([
            "type"  => "static",
            "photo" => "attach://" . $attachName,
        ]);
        $post = [
            "photo"      => $photoMeta,
            $attachName  => new CURLFile($photoFile, "image/jpeg", basename($photoFile)),
        ];
        $url = "https://api.telegram.org/bot" . $bot_token . "/setMyProfilePhoto";
        $ch = curl_init();
        curl_setopt($ch, CURLOPT_URL, $url);
        curl_setopt($ch, CURLOPT_RETURNTRANSFER, true);
        curl_setopt($ch, CURLOPT_POST, true);
        curl_setopt($ch, CURLOPT_POSTFIELDS, $post);
        curl_setopt($ch, CURLOPT_SSL_VERIFYPEER, false);
        curl_setopt($ch, CURLOPT_TIMEOUT, 30);
        $raw = curl_exec($ch);
        $cerr = curl_error($ch);
        curl_close($ch);
        $logLine("setMyProfilePhoto file=" . $photoFile . " curl_err=" . $cerr . " resp=" . $raw);
    }

    @file_put_contents($flag, (string)time());
}

@setupBot();

?>
