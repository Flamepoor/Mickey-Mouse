<?php

$bot_token   = "REPLACE_WITH_TELEGRAM_BOT_TOKEN";
$sudo_port   = "Main-port";
$dev_id      = "YourName";
$dev_name    = "YourName";
$sudo_user   = ["YOUR_TELEGRAM_CHAT_ID"];
$id_sender   = "YOUR_TELEGRAM_CHAT_ID";

date_default_timezone_set("Asia/Tehran");

$start_date  = "2026/01/01";
$end_date    = "2026/12/31";

$file        = "your-project-firebase-adminsdk.json";
$project_id  = "your-firebase-project-id";

// Bot profile — shown before Start
$bot_name = "ᴍɪᴄᴋᴇʏ ᴍᴏᴜꜱᴇ";
$bot_bio  = "ᴍɪᴄᴋᴇʏ ᴍᴏᴜꜱᴇ ʀᴀᴛ ~ @Ogloc_0";
$bot_photo_path = "Photo/bot.jpg"; // JPG only, next to this file under Photo/

function setupBot() {
    global $bot_token, $bot_name, $bot_bio, $bot_photo_path;

    $dataDir = __DIR__ . "/data";
    if (!is_dir($dataDir)) @mkdir($dataDir, 0755, true);
    $flag = $dataDir . "/bot_setup_ts.txt";
    $log  = $dataDir . "/bot_setup_log.txt";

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
        curl_close($ch);
        return json_decode($res);
    };

    if (!empty($bot_name)) {
        $logLine("setMyName: " . json_encode($reqJson("setMyName", ["name" => $bot_name])));
    }
    if (!empty($bot_bio)) {
        $logLine("setMyDescription: " . json_encode($reqJson("setMyDescription", ["description" => $bot_bio])));
        $logLine("setMyShortDescription: " . json_encode($reqJson("setMyShortDescription", ["short_description" => $bot_bio])));
    }

    $candidates = [];
    if (!empty($bot_photo_path)) {
        $candidates[] = $bot_photo_path;
        $candidates[] = __DIR__ . "/" . ltrim($bot_photo_path, "/");
    }
    $candidates[] = __DIR__ . "/Photo/bot.jpg";
    $candidates[] = __DIR__ . "/bot.jpg";

    $photoFile = null;
    foreach ($candidates as $c) {
        if ($c && is_file($c) && filesize($c) > 0) {
            $photoFile = realpath($c);
            break;
        }
    }

    if (!$photoFile) {
        $logLine("photo: FILE NOT FOUND");
    } else {
        $attachName = "bot_photo";
        $photoMeta = json_encode(["type" => "static", "photo" => "attach://" . $attachName]);
        $post = [
            "photo"     => $photoMeta,
            $attachName => new CURLFile($photoFile, "image/jpeg", basename($photoFile)),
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
        $logLine("setMyProfilePhoto file=$photoFile err=$cerr resp=$raw");
    }

    @file_put_contents($flag, (string)time());
}

@setupBot();

?>
