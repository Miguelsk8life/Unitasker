<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport"
          content="width=device-width, user-scalable=no, initial-scale=1.0, maximum-scale=1.0, minimum-scale=1.0">
    <meta http-equiv="X-UA-Compatible" content="ie=edge">
    <title>Sign Up | Create Account</title>
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css">
    <link rel = "stylesheet" href="/static/css/signUp_Login_page/sign_up_page.css">
</head>
<body>
<div class="signup-container">
    <div class="signup-header">
        <div class="signup-icon">
            <i class="fas fa-user-plus"></i>
        </div>
        <h1>Create Your Account</h1>
        <p>Join our community by filling out the form below</p>
    </div>

    <form id="RegistrationForm" action="/signUp" method="post">
        <input type="hidden" name="_csrf" value="${_csrf.token}">

        <div class="form-row">
            <div class="form-group">
                <label for="name">First Name</label>
                <i class="fas fa-user input-icon"></i>
                <input id="name" type="text" name="name" class="input-field" placeholder="Enter your first name" required>
            </div>

            <div class="form-group">
                <label for="lastname">Last Name</label>
                <i class="fas fa-user-tag input-icon"></i>
                <input id="lastname" type="text" name="lastname" class="input-field" placeholder="Enter your last name" required>
            </div>
        </div>

        <div class="form-group">
            <label for="username">Username</label>
            <i class="fas fa-at input-icon"></i>
            <input id="username" type="text" name="username" class="input-field" placeholder="Choose a username" required>
        </div>

        <div class="form-group">
            <label for="email">Email Address</label>
            <i class="fas fa-envelope input-icon"></i>
            <input id="email" type="email" name="email" class="input-field" placeholder="Enter your email" required>
        </div>

        <div class="form-group">
            <label for="password">Password</label>
            <i class="fas fa-key input-icon"></i>
            <input id="password" type="password" name="password" class="input-field" placeholder="Create a password" required>
            <div class="password-strength">
                <div class="password-strength-bar" id="passwordStrength"></div>
            </div>
        </div>

        <div class="form-group">
            <label for="repeatPassword">Confirm Password</label>
            <i class="fas fa-key input-icon"></i>
            <input id="repeatPassword" type="password" name="repeatPassword" class="input-field" placeholder="Repeat your password" required>
        </div>

        <p id="errorMessage"></p>

        <button type="submit" class="submit-btn">
            Create Account <i class="fas fa-arrow-right"></i>
        </button>
    </form>

    <p class="footer-text">Already have an account? <a href="/sign_in">Sign in here</a></p>
</div>

<script src="/static/javascript/test.js"></script>
</body>
</html>