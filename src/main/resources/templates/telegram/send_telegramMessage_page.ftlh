<!doctype html>
<html lang = en>
<head>
    <meta charset="UTF-8">
    <meta name="viewport"
          content="width=device-width, user-scalable=no, initial-scale=1.0, maximum-scale=1.0, minimum-scale=1.0">
    <meta http-equiv="X-UA-Compatible" content="ie=edge">
    <title>Send_Telegram_Message</title>
</head>
<body>
<form action="/sendTelegramMessage" method="post">
    <div>
        <input type = "hidden" name="_csrf" value = "${_csrf.token}">
        <label for = "chatId">WRITE THE CHAT_ID</label>
        <input id = "chatId" type="text" name = "chatId">
    </div>
    <div>
        <label for = "message">WRITE THE MESSAGE TO SEND</label>
        <input id = "message" type = text name = "message">
    </div>
    <button type = "submit">SEND_MESSAGE</button>
</form>
</body>
</html>




