<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Already Joined | Task Collaboration</title>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Montserrat:wght@300;400;600&family=Poppins:wght@500;600&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <link rel = "stylesheet" href="/static/css/others/alreadyJoined_page.css">
</head>
<body>
<div class="warning-container">
    <div class="warning-icon">
        <i class="fas fa-exclamation-circle"></i>
    </div>
    <h1>You've already joined this project task</h1>

    <form action="showMyCollaborationTasks" method="get">
        <input type="hidden" name="projectId" value="${projectId}">
        <button type="submit" class="btn">
            <i class="fas fa-tasks"></i> View My Collaborations
        </button>
    </form>
</div>
</body>
</html>