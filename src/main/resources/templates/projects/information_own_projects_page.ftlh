<!DOCTYPE html>
<html lang="en" data-theme="${themePage}">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Project Information | ${project.name!''}</title>
    <link rel="stylesheet" href="/static/css/projects/information_own_projects_${themePage}.css">
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@300;400;500;600;700&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
</head>
<body>
<div class="project-container">
    <header class="project-header">
        <div class="header-content">
            <h1><i class="fas fa-project-diagram"></i> Project Information</h1>
            <p class="subtitle">Details and collaborators for your project</p>
        </div>
    </header>

    <main class="project-content">
        <#if project??>
            <section class="project-details">
                <div class="detail-card">
                    <div class="detail-header">
                        <i class="fas fa-tag"></i>
                        <h2>Project Name</h2>
                    </div>
                    <p class="detail-value">${project.name}</p>
                </div>

                <div class="detail-card">
                    <div class="detail-header">
                        <i class="fas fa-align-left"></i>
                        <h2>Description</h2>
                    </div>
                    <p class="detail-value">${project.description}</p>
                </div>
            </section>

            <section class="collaborators-section">
                <div class="section-header">
                    <h2><i class="fas fa-users"></i> Collaborators</h2>
                    <span class="collaborators-count">${users?size} members</span>
                </div>

                <#if users?? && users?size gt 0>
                    <div class="collaborators-list">
                        <#list users as user>
                            <div class="collaborator-card">
                                <div class="user-info">
                                    <div class="user-avatar">
                                        <i class="fas fa-user-circle"></i>
                                    </div>
                                    <div class="user-details">
                                        <h3 class="username">${user.username}</h3>
                                        <p class="email">${user.email}</p>
                                    </div>
                                </div>
                                <form action="/showMyCollaborationTasks" method="get" class="action-form">
                                    <input type="hidden" name="userId" value="${user.id}">
                                    <button type="submit" class="action-button">
                                        <i class="fas fa-tasks"></i> View Tasks
                                    </button>
                                </form>
                            </div>
                        </#list>
                    </div>
                <#else>
                    <div class="empty-state">
                        <div class="empty-icon">
                            <i class="fas fa-user-friends"></i>
                        </div>
                        <h3>No Collaborators Yet</h3>
                        <p>You haven't added any collaborators to this project</p>
                        <button class="invite-button">
                            <i class="fas fa-user-plus"></i> Invite Collaborators
                        </button>
                    </div>
                </#if>
            </section>
        <#else>
            <div class="no-project">
                <div class="empty-icon">
                    <i class="fas fa-exclamation-circle"></i>
                </div>
                <h3>No Project Selected</h3>
                <p>Please select a project to view its details</p>
                <a href="/projects" class="back-button">
                    <i class="fas fa-arrow-left"></i> Back to Projects
                </a>
            </div>
        </#if>
    </main>
</div>
</body>
</html>