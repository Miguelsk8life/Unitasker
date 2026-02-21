<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Join Project Tasks | ${projectName!''}</title>
    <link rel="stylesheet" href="/static/css/tasks/show_informationTasks_page_${themePage}.css">
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@300;400;500;600;700&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
</head>
<body>
<div class="join-container">
    <header class="join-header">
        <h1><i class="fas fa-project-diagram"></i> ${projectName!''}</h1>
        <p class="subtitle">Available tasks to join</p>
    </header>

    <main class="join-content">
        <section class="project-description">
            <div class="description-card">
                <h2><i class="fas fa-align-left"></i> Project Description</h2>
                <p>${description!''}</p>
            </div>
        </section>

        <section class="tasks-section">
            <div class="section-header">
                <h2><i class="fas fa-tasks"></i> Available Tasks</h2>
                <span class="tasks-count">${tasks?size} tasks</span>
            </div>

            <#if tasks?? && tasks?size gt 0>
                <div class="tasks-grid">
                    <#list tasks as task>
                        <div class="task-card">
                            <div class="task-header">
                                <h3 class="task-title">${task.name}</h3>
                                <span class="task-status">Open</span>
                            </div>

                            <div class="task-body">
                                <div class="task-detail">
                                    <label><i class="fas fa-info-circle"></i> Description:</label>
                                    <p>${task.description!''}</p>
                                </div>

                                <form action="/JoiningProjectTask" method="post" class="join-form">
                                    <input type="hidden" name="_csrf" value="${_csrf.token}">
                                    <input type="hidden" name="projectId" value="${projectId}">
                                    <input type="hidden" name="taskId" value="${task.id}">
                                    <button type="submit" class="join-button">
                                        <i class="fas fa-user-plus"></i> Join Task
                                    </button>
                                </form>
                            </div>
                        </div>
                    </#list>
                </div>
            <#else>
                <div class="empty-tasks">
                    <div class="empty-icon">
                        <i class="fas fa-clipboard-list"></i>
                    </div>
                    <h3>No Tasks Available</h3>
                    <p>There are currently no tasks available to join in this project</p>
                </div>
            </#if>
        </section>
    </main>

    <footer class="join-footer">
        <a href="/projects" class="back-link">
            <i class="fas fa-arrow-left"></i> Back to Projects
        </a>
    </footer>
</div>
</body>
</html>