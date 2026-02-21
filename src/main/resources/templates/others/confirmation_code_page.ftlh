<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Verification Code</title>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link rel = "stylesheet" href = "/static/css/others/confirmation_code_page.css">
    <link href="https://fonts.googleapis.com/css2?family=Montserrat:wght@300;400;500;600&family=Poppins:wght@500;600&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
</head>
<body>
<div class="verification-container">
    <div class="verification-header">
        <h1>Verify Your Account</h1>
        <p>Enter your email and verification code to continue</p>
    </div>

    <form action="/confirm" method="post" class="verification-body">
        <input type="hidden" name="_csrf" value="${_csrf.token}">

        <div class="form-group icon-input">
            <label for="email">Email Address</label>
            <i class="fas fa-envelope"></i>
            <input type="email" id="email" name="email" class="form-control" placeholder="your@email.com" required>
        </div>

        <div class="form-group icon-input">
            <label for="code">Verification Code</label>
            <i class="fas fa-lock"></i>
            <input type="text" id="code" name="code" class="form-control" placeholder="Enter 6-digit code" required>
        </div>

        <button type="submit" class="btn">
            <i class="fas fa-check-circle" style="margin-right: 8px;"></i>
            Confirm Verification
        </button>

        <div class="verification-footer">
            Didn't receive a code? <a href="#">Resend verification code</a>
        </div>
    </form>
</div>
</body>
</html>