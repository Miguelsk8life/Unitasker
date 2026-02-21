<!DOCTYPE html>
<html lang="en">
<head>
    <title>Edit_Profile</title>
    <link rel="stylesheet" href="CSS/Creation_Projects/Creation_Projects_${color}.css">
</head>
<body>
<form action="Edit_Profile" method="post">
    <input type="hidden" name="username" value="<%=username%>">

    <label for="edit_profile">EDIT PROFILE</label>
    <input id="edit_profile" type="text" name="new_username" placeholder="Enter new username">

    <label for="edit_email">EDIT EMAIL</label>
    <input id="edit_email" type="text" name="new_email" placeholder="Enter new email">

    <label for="edit_password">EDIT PASSWORD</label>
    <input id="edit_password" type="password" name="new_password" placeholder="Enter new password">

    <button type="submit">SAVE CHANGE</button>
</form>
</body>
</html>