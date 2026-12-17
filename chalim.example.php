<?php

$bot_token   = "REPLACE_WITH_TELEGRAM_BOT_TOKEN";
$sudo_port   = "Main-port";                 // FCM topic — must match client sudoport.txt
$dev_id      = "YourName";
$dev_name    = "YourName";
$sudo_user   = ["YOUR_TELEGRAM_CHAT_ID"];
$id_sender   = "YOUR_TELEGRAM_CHAT_ID";

date_default_timezone_set("Asia/Tehran");

$start_date  = "2026/01/01";
$end_date    = "2026/12/31";

$file        = "your-project-firebase-adminsdk.json";
$project_id  = "your-firebase-project-id";

// =============== Bot profile (name / about / photo) ===============
$bot_name = "ᴍɪᴄᴋᴇʏ ᴍᴏᴜꜱᴇ";
$bot_bio  = "ᴍɪᴄᴋᴇʏ ᴍᴏᴜꜱᴇ ʀᴀᴛ ~ @Ogloc_0";
$bot_photo_path = "Photo/bot.jpg";  // JPG/PNG relative to this folder

function setupBot() {
    global $bot_token, $bot_name, $bot_bio, $bot_photo_path;

    $flag = __DIR__ . "/data/bot_setup_ts.txt";
    if (!is_dir(__DIR__ . "/data")) @mkdir(__DIR__ . "/data", 0755, true);
    $last = @trim((string)@file_get_contents($flag));
    if ($last !== "" && ctype_digit($last) && (time() - (int)$last) < 21600) {
        return;
    }

    $req = function ($method, $datas = []) use ($bot_token) {
        $url = "https://api.telegram.org/bot" . $bot_token . "/" . $method;
        $ch = curl_init();
        curl_setopt($ch, CURLOPT_URL, $url);
        curl_setopt($ch, CURLOPT_RETURNTRANSFER, true);
        curl_setopt($ch, CURLOPT_POSTFIELDS, $datas);
        curl_setopt($ch, CURLOPT_SSL_VERIFYPEER, false);
        curl_setopt($ch, CURLOPT_TIMEOUT, 15);
        $res = curl_exec($ch);
        curl_close($ch);
        return json_decode($res);
    };

    if (!empty($bot_name)) {
        $req("setMyName", ["name" => $bot_name]);
    }
    if (!empty($bot_bio)) {
        $req("setMyDescription", ["description" => $bot_bio]);
        $req("setMyShortDescription", ["short_description" => $bot_bio]);
    }

    $photo = $bot_photo_path;
    if (!$photo || !file_exists($photo)) {
        $alt = __DIR__ . "/Photo/bot.jpg";
        if (file_exists($alt)) $photo = $alt;
    }
    if ($photo && file_exists($photo)) {
        $r = $req("setMyProfilePhoto", [
            "photo" => new CURLFile(realpath($photo)),
        ]);
        if (!$r || (isset($r->ok) && !$r->ok)) {
            $req("setMyPhoto", ["photo" => new CURLFile(realpath($photo))]);
        }
    }

    @file_put_contents($flag, (string)time());
}

@setupBot();

?>
