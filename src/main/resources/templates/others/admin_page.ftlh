<!DOCTYPE html>
<html lang = "en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport"
          content="width=device-width, user-scalable=no, initial-scale=1.0, maximum-scale=1.0, minimum-scale=1.0">
    <meta http-equiv="X-UA-Compatible" content="ie=edge">
    <title>Admin_Page</title>
</head>

<form action="/createRole" method="post">
    <div>
        <label for="role">Create a role:</label>
        <input type="hidden" name="_csrf" value="${_csrf.token}">
        <input id = "role" type="text" name = "role" required>
    </div>
    <button type = "submit">CREATE</button>
</form>

<form action = "/updateUserRole" method = "post">
    <div><label for = "update">Update user role</label>
        <input type="hidden" name="_csrf" value="${_csrf.token}">
        <input id = "update" type = "text" name = "username">
        <input id = "update" type = "text" name = "role">
    </div>
    <button type = "submit">UPDATE ROLE</button>
</form>


<form action = "/CreateUser" method = "post">
    <div><label for = "update">Create user</label>
        <input type="hidden" name="_csrf" value="${_csrf.token}">
        <input id = "update" type = "text" name = "username">
        <input id = "update" type = "text" name = "email">
        <input id = "update" type = "text" name = "password" >
    </div>
    <button type = "submit">CREATE</button>
</form>


<form action = "/updateUserStatus" method = "post">
    <div><label for = "update">Update user status</label>
        <input type="hidden" name="_csrf" value="${_csrf.token}">
        <input id = "update" type = "text" name = "username">
        <input id = "update" type = "text" name = "status">
    </div>
    <button type = "submit">UPDATE STATUS</button>
</form>


<form action = "/deleteUser" method = "post">
    <div><label for = "update">Delete user</label>
        <input type="hidden" name="_csrf" value="${_csrf.token}">
        <input id = "update" type = "text" name = "username">
    </div>
    <button type = "submit">DELETE</button>
</form>


<form action = "/getUsers" method = "get">
    <label for = "update"></label>
    <button type = "submit">GET USERS</button>
</form>



</html>