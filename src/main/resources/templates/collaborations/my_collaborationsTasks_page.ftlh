<!DOCTYPE html>
<html lang="en" data-theme="${themePage}">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>My Collaboration Tasks</title>
    <link rel="stylesheet" href="/static/css/collaborations/my_collaborationsTasks_page_${themePage}.css">
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
</head>
<body>
<div class="page-wrapper">
    <header class="page-header">
        <h1><i class="fas fa-tasks"></i>THE TASKS I AM COLLABORATING ON</h1>
        <p class="subtitle">Tasks of the project you are collaborating on</p>
    </header>

    <main class="content-container">
        <#if tasks?? && tasks?size gt 0>
            <div class="tasks-grid">
                <#list tasks as task>
                    <article class="task-card">
                        <div class="task-card-header">
                            <h2 class="task-title">
                                <i class="fas fa-clipboard-list"></i> ${task.name!''}
                            </h2>
                            <span class="task-status-badge">Active</span>
                        </div>

                        <div class="task-card-body">
                            <div class="task-detail">
                                <label><i class="fas fa-align-left"></i> Description:</label>
                                <p class="task-description">${task.description!''}</p>
                            </div>

                            <#--<div class="task-meta">
                                <div class="meta-item">
                                    <i class="fas fa-user-friends"></i>
                                    <span>Collaborators: 3</span>
                                </div>
                                <div class="meta-item">
                                    <i class="fas fa-calendar-alt"></i>
                                    <span>Due: 15 Jun 2023</span>
                                </div>
                            </div>-->
                        </div>

                        <div class="task-card-actions">
                            <button class="action-btn view-btn">
                                <i class="fas fa-eye"></i> View Details
                            </button>
                            <button class="action-btn edit-btn">
                                <i class="fas fa-edit"></i> Edit
                            </button>
                        </div>
                    </article>
                </#list>
            </div>
        <#else>
            <div class="empty-state">
                <div class="empty-state-icon">
                    <i class="fas fa-inbox"></i>
                </div>
                <h3>No Active Collaborations</h3>
                <p>You're not currently collaborating on any tasks. Join a project to start collaborating!</p>
                <button class="primary-btn">
                    <i class="fas fa-plus"></i> Create New Task
                </button>
            </div>
        </#if>
    </main>

    <footer class="page-footer">
        <a href="/functions" class="back-link">
            <i class="fas fa-arrow-left"></i> Back to Dashboard
        </a>
        <div class="footer-info">
            <span>Total Tasks: <#if tasks??>${tasks?size}<#else>0</#if></span>
        </div>
    </footer>
</div>
</body>
</html>