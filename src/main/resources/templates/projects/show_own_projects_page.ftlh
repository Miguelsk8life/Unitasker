<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>My Projects | Project Hub</title>
    <link rel="stylesheet" href="/static/css/projects/show_own_projects_page_${themePage}.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css">
</head>
<body>
<div class="projects-container">
    <div class="projects-header">
        <i class="fas fa-project-diagram"></i>
        <h1>My Projects</h1>
        <p>Here you can view and manage all your created projects</p>
    </div>

    <div class="projects-list">
        <#if projects?? && projects?size gt 0>
            <#list projects as project>
                <div class="project-card">
                    <div class="project-info">
                        <h3>${project.name}</h3>
                        <form action="/showInformationOwnProjects" method="get">
                            <input type="hidden" name="_csrf" value="${_csrf.token}">
                            <input type="hidden" name="projectId" value="${project.id}">
                            <button type="submit" class="details-btn">
                                <i class="fas fa-info-circle"></i> View Details
                            </button>
                        </form>
                    </div>
                </div>
            </#list>
        <#else>
            <div class="empty-state">
                <i class="fas fa-folder-open"></i>
                <h2>No Projects Found</h2>
                <p>You haven't created any projects yet. Start by creating a new one!</p>
            </div>
        </#if>
    </div>
</div>
</body>
</html>




<#--
<form action="/changeStatusProject" method="post">
    <label for="eliminate_project"> ELIMINATE PROJECT </label>
    <input style=" width: 200px;" id="eliminate_project" type="text" name="eliminatedProject"
           value="Please, write the project name">
    <button style="height: 50px; width: 100px;"> ELIMINATE</button>
</form>-->
