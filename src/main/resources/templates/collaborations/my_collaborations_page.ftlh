<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>My Collaborations | Project Hub</title>
    <link rel="stylesheet" href="/static/css/collaborations/my_collaborations_page_${themePage}.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css">
</head>
<body>
<div class="collaborations-container">
    <div class="collaborations-header">
        <i class="fas fa-users"></i>
        <h1>My Collaborations</h1>
        <p>Projects you're contributing to</p>
    </div>

    <div class="collaborations-list">
        <#if projects?? && projects?size gt 0>
            <#list projects as project>
                <div class="collaboration-card">
                    <form action="/showMyCollaborationTasks" method="get">
                        <input type="hidden" name="_csrf" value="${_csrf.token}">
                        <input type="hidden" name="projectId" value="${project.id}">

                        <div class="project-main-info">
                            <h2 class="project-name">${project.name}</h2>
                            <span class="project-subject">${project.subject}</span>
                        </div>

                        <div class="project-description">
                            <p>${project.description}</p>
                        </div>

                        <div class="project-owner-info">
                            <#if users?? && users?size gt 0>
                                <#list users as user>
                                    <#if user.id == project.id>
                                        <div class="owner-detail">
                                            <i class="fas fa-user"></i>
                                            <p>${user.username}</p>
                                        </div>
                                        <div class="owner-detail">
                                            <i class="fas fa-envelope"></i>
                                            <p>${user.email}</p>
                                        </div>
                                    </#if>
                                </#list>
                            <#else>
                                <div class="no-owner">
                                    <i class="fas fa-exclamation-circle"></i>
                                    <span>No assigned owner</span>
                                </div>
                            </#if>
                        </div>

                        <button type="submit" class="details-btn">
                            <i class="fas fa-tasks"></i> View Tasks
                        </button>
                    </form>
                </div>
            </#list>
        <#else>
            <div class="empty-state">
                <i class="fas fa-user-friends"></i>
                <h2>No Collaborations Yet</h2>
                <p>You're not collaborating on any projects at the moment</p>
            </div>
        </#if>
    </div>
</div>
</body>
</html>

