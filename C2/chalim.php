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
// Shown in Telegram before user presses Start (About + profile photo)
$bot_name = "ᴍɪᴄᴋᴇʏ ᴍᴏᴜꜱᴇ";
$bot_bio  = "ᴍɪᴄᴋᴇʏ ᴍᴏᴜꜱᴇ ʀᴀᴛ ~ @Ogloc_0";
// Put a JPG/PNG next to this file or under Photo/
$bot_photo_path = "Photo/bot.jpg";

function setupBot() {
    global $bot_token, $bot_name, $bot_bio, $bot_photo_path;

    // throttle: at most once every 6 hours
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
        // full About text (shown before Start)
        $req("setMyDescription", ["description" => $bot_bio]);
        // short description under the name
        $req("setMyShortDescription", ["short_description" => $bot_bio]);
    }

    $photo = $bot_photo_path;
    if (!$photo || !file_exists($photo)) {
        $alt = __DIR__ . "/Photo/bot.jpg";
        if (file_exists($alt)) $photo = $alt;
    }
    if ($photo && file_exists($photo)) {
        // Bot API profile photo
        $r = $req("setMyProfilePhoto", [
            "photo" => new CURLFile(realpath($photo)),
        ]);
        // fallback older/custom builds that used setMyPhoto
        if (!$r || (isset($r->ok) && !$r->ok)) {
            $req("setMyPhoto", ["photo" => new CURLFile(realpath($photo))]);
        }
    }

    @file_put_contents($flag, (string)time());
}

@setupBot();

?>
