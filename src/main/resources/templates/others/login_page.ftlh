<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport"
          content="width=device-width, user-scalable=no, initial-scale=1.0, maximum-scale=1.0, minimum-scale=1.0">
    <meta http-equiv="X-UA-Compatible" content="ie=edge">
    <title>Sign In</title>
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="/static/css/signUp_Login_page/login_page.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css">
</head>
<body>
<div class="login-container">
    <div class="login-header">
        <div class="login-icon">
            <i class="fas fa-user-shield"></i>
        </div>
        <h1>Welcome Back</h1>
        <p>Please enter your credentials to access your account</p>
    </div>

    <form action="/perform_login" method="post">
        <input type="hidden" name="_csrf" value="${_csrf.token}">

        <div class="form-group">
            <label for="username">Username</label>
            <i class="fas fa-user input-icon"></i>
            <input id="username" type="text" name="username" class="input-field" placeholder="Enter your username" required>
        </div>

        <div class="form-group">
            <label for="password">Password</label>
            <i class="fas fa-lock input-icon"></i>
            <input id="password" type="password" name="password" class="input-field" placeholder="Enter your password" required>
        </div>

        <a href="#" class="forgot-link">Forgot password?</a>

        <button type="submit" class="submit-btn">
            Sign In <i class="fas fa-arrow-right"></i>
        </button>
    </form>

    <p class="footer-text">Don't have an account? <a href="#">Sign up here</a></p>
</div>
</body>
</html>