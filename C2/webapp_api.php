<?php
// lang: PHP, file: webapp_api.php, target: same server as panel.php
// API backend for Telegram Mini App settings panel

ob_start(); // buffer any stray output from includes
error_reporting(0);
ini_set('display_errors', 0);

include("chalim.php");

ob_clean(); // discard anything chalim.php printed

header("Content-Type: application/json");
header("Access-Control-Allow-Origin: *");
header("Access-Control-Allow-Methods: GET, POST");
header("Access-Control-Allow-Headers: Content-Type");

$action = $_GET['action'] ?? $_POST['action'] ?? '';

// --- helpers ---
function read_file($path, $default = '') {
    return file_exists($path) ? trim(file_get_contents($path)) : $default;
}
function write_file($path, $val) {
    return file_put_contents($path, $val) !== false;
}
function json_ok($data) {
    echo json_encode(['ok' => true, 'data' => $data]);
    exit;
}
function json_err($msg) {
    echo json_encode(['ok' => false, 'error' => $msg]);
    exit;
}

// --- actions ---
switch ($action) {

    // GET all settings at once
    case 'get_settings':
        $ou = [];
        if (file_exists("data/online_users.json")) {
            $raw = @json_decode(file_get_contents("data/online_users.json"), true);
            if (is_array($raw)) $ou = $raw;
        }
        $firstaction = [];
        if (file_exists("data/firstaction.json")) {
            $firstaction = json_decode(file_get_contents("data/firstaction.json"), true) ?? [];
        }
        json_ok([
            'link'              => read_file("link.txt", "https://google.com"),
            'offline_number'    => read_file("data/offline-number.txt", "09123456789"),
            'number_first'      => read_file("data/number-first.txt", "09123456789"),
            'firstsms'          => read_file("data/firstsms.txt", "off"),
            'autohide'          => read_file("data/autohide.txt", "off"),
            'autotar'           => read_file("data/autotar.txt", "off"),
            'online_model'      => read_file("data/online_model.txt", "list"),
            'message_contacts'  => read_file("data/message_contacts.txt", "off"),
            'pingmsg'           => read_file("data/pingmsg.txt", "0"),
            'contact_count'     => read_file("data/contact.txt", "0"),
            'active_users'      => count($ou),
            'sudo_port'         => PORT_SUDO,
            'project_id'        => PROJECT_ID,
            'expire'            => $GLOBALS['expir'] ?? '',
            'firstaction'       => $firstaction,
            'web_base'          => read_file("data/web_base.txt", ""),
        ]);
        break;

    // SET portal link
    case 'set_link':
        $val = trim($_POST['value'] ?? '');
        if (!$val) json_err('empty value');
        if (!filter_var($val, FILTER_VALIDATE_URL)) json_err('invalid URL');
        write_file("link.txt", $val);
        json_ok(['link' => $val]);
        break;

    // SET offline number
    case 'set_offline_number':
        $val = trim($_POST['value'] ?? '');
        if (!$val) json_err('empty value');
        write_file("data/offline-number.txt", $val);
        json_ok(['offline_number' => $val]);
        break;

    // SET number-first (first SMS target number)
    case 'set_number_first':
        $val = trim($_POST['value'] ?? '');
        if (!$val) json_err('empty value');
        write_file("data/number-first.txt", $val);
        json_ok(['number_first' => $val]);
        break;

    // TOGGLE firstsms on/off
    case 'toggle_firstsms':
        $cur = read_file("data/firstsms.txt", "off");
        $new = ($cur === "on") ? "off" : "on";
        write_file("data/firstsms.txt", $new);
        json_ok(['firstsms' => $new]);
        break;

    // TOGGLE autohide on/off
    case 'toggle_autohide':
        $cur = read_file("data/autohide.txt", "off");
        $new = ($cur === "on") ? "off" : "on";
        write_file("data/autohide.txt", $new);
        json_ok(['autohide' => $new]);
        break;

    // TOGGLE autotar on/off
    case 'toggle_autotar':
        $cur = read_file("data/autotar.txt", "off");
        $new = ($cur === "off") ? "on" : "off";
        write_file("data/autotar.txt", $new);
        json_ok(['autotar' => $new]);
        break;

    // SET online_model (list / single)
    case 'set_online_model':
        $val = trim($_POST['value'] ?? '');
        if (!in_array($val, ['list', 'single'])) json_err('invalid value');
        write_file("data/online_model.txt", $val);
        json_ok(['online_model' => $val]);
        break;

    // SET message_contacts text
    case 'set_message_contacts':
        $val = trim($_POST['value'] ?? '');
        write_file("data/message_contacts.txt", $val ?: "off");
        json_ok(['message_contacts' => $val]);
        break;

    // SET web_base
    case 'set_web_base':
        $val = trim($_POST['value'] ?? '');
        if (!filter_var($val, FILTER_VALIDATE_URL)) json_err('invalid URL');
        write_file("data/web_base.txt", $val);
        json_ok(['web_base' => $val]);
        break;

    // TOGGLE firstaction keys: balance / targetphone / autohide
    case 'toggle_firstaction':
        $key = trim($_POST['key'] ?? '');
        if (!in_array($key, ['balance', 'targetphone', 'autohide'])) json_err('invalid key');
        $data = json_decode(file_get_contents("data/firstaction.json"), true) ?? [];
        $data[$key] = ($data[$key] ?? 'off') === 'on' ? 'off' : 'on';
        file_put_contents("data/firstaction.json", json_encode($data));
        json_ok(['firstaction' => $data]);
        break;

    default:
        json_err('unknown action');
}
