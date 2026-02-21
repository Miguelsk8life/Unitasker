<!DOCTYPE html>
<html lang = "en">
<head>
    <meta charset = "UTF-8">
    <meta name="viewport"
          content="width=device-width, user-scalable=no, initial-scale=1.0, maximum-scale=1.0, minimum-scale=1.0">
    <meta http-equiv="X-UA-Compatible" content="ie=edge">
    <title>Send SMS</title>
</head>
<body>
<form method="post" action="/sendSms">
    <label for = "number">ENTER THE PHONE NUMBER TO SEND A SMS</label>
    <br>
    <input id = "number" type = "tel" name = "phoneNumber">
    <br>
    <label for = "text">ENTER THE TEXT, WHICH YOU WANT TO SEND</label>
    <br>
    <input id ="text" type = "text" name = "message">
    <br>
    <button type = "submit">SEND SMS</button>
</form>
</body>
</html>