<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Messages</title>
    <link rel="stylesheet" href="CSS/Messages/Messages_<%=color%>.css">
</head>
<body>
<h1>Messages :</h1>
<ul>
    <#if users?? && users?size gt 0>
        <#list users as user>
            <li>
                <h2>${user.username}</h2>
                <form action="/showMessages" method=get>
                    <input type = hidden name = "_csrf" value = "${_csrf.token}">
                    <input type="hidden" name="senderId" value="${user.id}">
                    <button type="submit">SEE</button>
                </form>
            </li>
        </#list>
    <#else>
        <h1> Not messages</h1>
    </#if>
</ul>
</body>
</html>
