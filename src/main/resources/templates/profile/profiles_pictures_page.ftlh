<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Choose an Avatar</title>
    <link rel="stylesheet" href="CSS/Creation_Projects/Creation_Projects_${color}.css">
</head>
<body>

<div class="container">
    <h1>Choose Your Avatar</h1>
    <form action="Default_Profile_Pictures" method="post" enctype="multipart/form-data">
        <div class="avatar-selection">
            <div class="avatar-item">
                <img src="DEFAULT_PROFILE_PICTURES/red.png" alt="Avatar 1" class="avatar">
                <button name="default_picture" type="submit" value="red.png">Choose</button>
            </div>
            <div class="avatar-item">
                <img src="DEFAULT_PROFILE_PICTURES/blue.png" alt="Avatar 2" class="avatar">
                <button name="default_picture" type="submit" value="blue.png">Choose</button>
            </div>
            <div class="avatar-item">
                <img src="DEFAULT_PROFILE_PICTURES/green.png" alt="Avatar 3" class="avatar">
                <button name="default_picture" type="submit" value="green.png">Choose</button>
            </div>
            <div class="avatar-item">
                <img src="DEFAULT_PROFILE_PICTURES/purple.png" alt="Avatar 4" class="avatar">
                <button name="default_picture" type="submit" value="purple.png">Choose</button>
            </div>
            <div class="avatar-item">
                <img src="DEFAULT_PROFILE_PICTURES/orange.png" alt="Avatar 5" class="avatar">
                <button name="default_picture" type="submit" value="orange.png">Choose</button>
            </div>
        </div>
    </form>
</div>

</body>
</html>
