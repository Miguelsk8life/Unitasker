<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Create New Project | Project Hub</title>
    <link rel="stylesheet" href="/static/css/projects/creation_project_page_${themePage}.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css">
</head>
<body>
<div class="creation-container">
    <div class="creation-header">
        <i class="fas fa-plus-circle"></i>
        <h1>Create a New Project</h1>
        <p>Fill in the details below to start your new project</p>
    </div>

    <form class="project-form" action="/createProject" method="POST">
        <input type="hidden" name="_csrf" value="${_csrf.token}">

        <div class="form-group">
            <label for="name">
                <i class="fas fa-tag"></i> Project Name
            </label>
            <input id="name" type="text" name="projectName" placeholder="Enter project name" required>
        </div>

        <div class="form-group">
            <label for="project">
                <i class="fas fa-align-left"></i> Project Description
            </label>
            <textarea rows="5" id="project" name="description" placeholder="Describe your project..." required></textarea>
        </div>

        <div class="form-group">
            <label for="subject">
                <i class="fas fa-book"></i> Subject
            </label>
            <input list="subject_options" id="subject" name="subject" placeholder="Write or choose subject">
            <datalist id="subject_options">
                <option value="Programming">
                <option value="Architecture">
                <option value="Design">
                <option value="Robotics">
            </datalist>
        </div>

        <div class="form-group">
            <label for="tasks">
                <i class="fas fa-tasks"></i> Number of Tasks (1-10)
            </label>
            <input id="tasks" type="number" name="number" min="1" max="10" placeholder="Enter number of tasks" required>
        </div>

        <button type="submit" class="create-btn">
            <i class="fas fa-plus"></i> Create Project
        </button>
    </form>
</div>
</body>
</html>