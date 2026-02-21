<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Connect with Bot | Project Hub</title>
    <link rel="stylesheet" href="/static/css/others/start_bot_page_${themePage}.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css">
</head>
<body>
<div class="bot-container">
    <div class="bot-card">
        <div class="bot-icon">
            <i class="fas fa-robot"></i>
        </div>
        <h1>Connect with Our Bot</h1>
        <p class="bot-description">Use the following code to link your account with our Telegram bot</p>

        <div class="code-container">
            <div class="code-display">${confirmationCode!''}</div>
            <div class="code-caption">Your verification code</div>
        </div>

        <a href="https://t.me/miguelsk81_bot" class="bot-link-btn">
            <i class="fab fa-telegram"></i> Start Chat with Bot
        </a>

        <div class="bot-instructions">
            <h3>How to connect:</h3>
            <ol>
                <li>Click the button above to open Telegram</li>
                <li>Send the verification code to the bot</li>
                <li>Start receiving notifications!</li>
            </ol>
        </div>
    </div>
</div>
</body>
</html>