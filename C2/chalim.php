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

?>
