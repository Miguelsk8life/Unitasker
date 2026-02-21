<!DOCTYPE html>
<html lang="en">
<head>
    <title>Profile</title>
    <link rel="stylesheet" href="CSS/Creation_Projects/Creation_Projects_${color}.css">
</head>
<body>
<div class="profile-container">
    <img src="<%=user.getRout_picture()%>" alt="User Profile" class="profile-image">

    <form action="Profile_Pictures" method="post" enctype="multipart/form-data" class="upload-form">
        <label for="image" class="upload-label">Submit Profile Picture</label>
        <input type="file" id="image" name="picture" class="file-input">
        <br>
        <button id="confirm-button" type="submit">Upload</button>
    </form>

    <form action="Default_Profile_Pictures.jsp">
        <label for="profile_picture">Or you can also choose an avatar here </label>
        <br>
        <input type="submit" id=profile_picture value="SEE">
    </form>

    <h1 class="profile-title">Your Information</h1>
    <div class="profile-info">
        <h2>Username: <span class="info-value"><%= user.getUsername() %></span></h2>
        <h2>Password: <span class="info-value">********</span></h2>
        <h2>Email: <span class="info-value"><%= user.getEmail() %></span></h2>
    </div>

    <br>
    <br>
    <br>

    <form action="EditProfile.jsp" method="get" class="edit-profile-form">
        <input type="hidden" name="username" value="<%= user.getUsername() %>">
        <button type="submit" class="edit-button">Edit Profile</button>
    </form>
</div>
</body>


</html>