<!DOCTYPE html>
<html lang = "en">
<head>
    <title>Collaborated_Tasks</title>
    <link rel="stylesheet" href="/static/css/collaborations/show_collaboratedTasks_page_${themePage}.css">
</head>
<body>
<h1>Collaborated Tasks:</h1>
<#if tasks?? && tasks?size gt 0>
    <#list tasks as task>
        <div class="task">
            <h2>TASK NAME:</h2>
            <h3>${task.name}</h3>
            <h2>TASK DESCRIPTION:</h2>
            <h3>${task.description}</h3>
        </div>
        <br>
    </#list>
    <#else>
    <h2> There aren't collaborated tasks</h2>
</#if>
</body>
</html>