<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Assign Tasks | Project Hub</title>
    <link rel="stylesheet" href="/static/css/tasks/creation_tasks_page_${themePage}.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css">
</head>
<body>
<div class="tasks-container">
    <div class="tasks-header">
        <i class="fas fa-tasks"></i>
        <h1>Assign Tasks to Your Project</h1>
        <p>Define the tasks needed to complete your project</p>
    </div>

    <form class="tasks-form" action="/creationTasks" method="post">
        <input type="hidden" name="_csrf" value="${_csrf.token}">
        <input type="hidden" name="projectId" value="${projectId}">

        <div class="tasks-list">
            <#list 0..<taskNumber as number>
                <div class="task-card">
                    <div class="task-header">
                        <i class="fas fa-list-ol"></i>
                        <h3>Task ${number + 1}</h3>
                    </div>

                    <input type="hidden" name="tasks[${number}].dummy" value="">

                    <div class="form-group">
                        <label for="tasks${number}.taskName">
                            <i class="fas fa-tag"></i> Task Name
                        </label>
                        <input id="tasks${number}.taskName" type="text"
                               name="tasks[${number}].taskName"
                               placeholder="Enter task name" required>
                    </div>

                    <div class="form-group">
                        <label for="tasks${number}.description">
                            <i class="fas fa-align-left"></i> Description
                        </label>
                        <textarea rows="4" id="tasks${number}.description"
                                  name="tasks[${number}].description"
                                  placeholder="Describe the task details..." required></textarea>
                    </div>
                </div>
            </#list>
        </div>

        <button type="submit" class="save-btn">
            <i class="fas fa-save"></i> Save All Tasks
        </button>
    </form>
</div>
</body>
</html>