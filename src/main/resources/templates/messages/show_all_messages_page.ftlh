<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Show Messages</title>
    <link rel="stylesheet" href="CSS/Show_Messages/Show_Messages_blue.css">
</head>
<body>
<div class="container">
    <h1>Messages : </h1>
    <#if messages?? && messages?size gt 0>
        <#list messages as message>
            <div class="message">
                <h2>${message.content}</h2>
                <h3>From :
                    <#list Users as user>
                        <#if user.id == message.id>
                            ${user.username}
                        </#if>
                    </#list>
                </h3>
            </div>
        </#list>
    <#else>
        <h2>No messages available.</h2>
    </#if>
</div>
</body>
</html>