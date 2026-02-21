<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Error ${statusCode} | Our Application</title>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Montserrat:wght@300;400;600&family=Poppins:wght@500;600&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <style>
        :root {
            --error-color: #e63946;
            --error-dark: #d62839;
            --primary-color: #4361ee;
            --light-color: #f8f9fa;
            --dark-color: #212529;
            --text-color: #495057;
            --border-color: #e9ecef;
        }

        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: 'Montserrat', sans-serif;
            background-color: #f8f9fa;
            color: var(--text-color);
            display: flex;
            justify-content: center;
            align-items: center;
            min-height: 100vh;
            padding: 20px;
            line-height: 1.6;
        }

        .error-container {
            background: white;
            border-radius: 16px;
            box-shadow: 0 10px 30px rgba(0, 0, 0, 0.1);
            width: 100%;
            max-width: 500px;
            padding: 40px;
            text-align: center;
            animation: fadeIn 0.4s ease-out;
        }

        .error-icon {
            display: inline-flex;
            align-items: center;
            justify-content: center;
            width: 80px;
            height: 80px;
            background: linear-gradient(135deg, var(--error-color), var(--error-dark));
            border-radius: 50%;
            color: white;
            font-size: 2.5rem;
            margin-bottom: 25px;
            box-shadow: 0 5px 15px rgba(230, 57, 70, 0.3);
        }

        h1 {
            font-family: 'Poppins', sans-serif;
            font-weight: 600;
            font-size: 1.8rem;
            color: var(--dark-color);
            margin-bottom: 20px;
        }

        .error-details {
            background-color: var(--light-color);
            border-radius: 8px;
            padding: 20px;
            margin: 25px 0;
            text-align: left;
        }

        .error-code {
            font-weight: 600;
            color: var(--error-color);
            margin-bottom: 10px;
            display: flex;
            align-items: center;
        }

        .error-code i {
            margin-right: 10px;
        }

        .error-message {
            color: var(--text-color);
            margin-top: 10px;
        }

        .home-link {
            display: inline-block;
            background: var(--primary-color);
            color: white;
            padding: 14px 28px;
            border-radius: 50px;
            font-size: 1rem;
            font-weight: 600;
            text-decoration: none;
            transition: all 0.3s ease;
            margin-top: 15px;
            box-shadow: 0 4px 10px rgba(67, 97, 238, 0.3);
        }

        .home-link:hover {
            background: var(--error-dark);
            transform: translateY(-2px);
            box-shadow: 0 6px 15px rgba(67, 97, 238, 0.4);
        }

        .home-link i {
            margin-right: 8px;
        }

        @keyframes fadeIn {
            from {
                opacity: 0;
                transform: translateY(20px);
            }
            to {
                opacity: 1;
                transform: translateY(0);
            }
        }

        @media (max-width: 576px) {
            .error-container {
                padding: 30px 20px;
            }

            h1 {
                font-size: 1.5rem;
            }

            .home-link {
                padding: 12px 24px;
                font-size: 0.9rem;
            }
        }
    </style>
</head>
<body>
<div class="error-container">
    <div class="error-icon">
        <i class="fas fa-exclamation-triangle"></i>
    </div>
    <h1>Something Went Wrong</h1>

    <div class="error-details">
        <div class="error-code">
            <i class="fas fa-code"></i>
            <span>Error Code: ${statusCode}</span>
        </div>
        <div class="error-message">
            <i class="fas fa-info-circle"></i>
            <span>${errorMessage!''}</span>
        </div>
    </div>

    <a href="/" class="home-link">
        <i class="fas fa-home"></i> Return to Home
    </a>
</div>
</body>
</html>