<!DOCTYPE html>
<html lang="en" data-theme="${themePage}">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Projects by Subject</title>
    <link rel="stylesheet" href="/static/css/projects/show_projects_page_${themePage}.css">
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@300;400;500;600;700&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
</head>
<body>
<div class="projects-container">
    <header class="projects-header">
        <div class="subject-info">
            <h1><i class="fas fa-book-open"></i> Projects for: ${subject!''}</h1>
            <p class="subject-description">Explore all available projects for this subject</p>
        </div>
        <div class="stats-badge">
            <span class="stat-count">${projects?size}</span>
            <span class="stat-label">Total Projects</span>
        </div>
    </header>

    <main class="projects-content">
        <#if projects?? && projects?size gt 0>
            <div class="projects-grid">
                <#list projects as project>
                    <article class="project-card">
                        <div class="card-header">
                            <h3 class="project-title">
                                <i class="fas fa-project-diagram"></i> ${project.projectName}
                            </h3>
                            <span class="project-status">Active</span>
                        </div>

                        <div class="card-body">
                            <div class="project-meta">
                                <div class="meta-item">
                                    <i class="fas fa-user-tie"></i>
                                    <span>Professor: ${project.professorName!''}</span>
                                </div>
                                <div class="meta-item">
                                    <i class="fas fa-calendar-alt"></i>
                                    <span>Description: ${project.description!''}</span>
                                </div>
                            </div>

                            <form action="/tasksInformation" method="get" class="project-actions">
                                <input type="hidden" name="projectId" value="${project.id}">
                                <button type="submit" class="details-btn">
                                    <i class="fas fa-info-circle"></i> View Details
                                </button>
                            </form>
                        </div>
                    </article>
                </#list>
            </div>
        <#else>
            <div class="empty-state">
                <div class="empty-icon">
                    <i class="fas fa-folder-open"></i>
                </div>
                <h3>No Projects Available</h3>
                <p>There are currently no projects for this subject. Check back later or contact your professor.</p>
            </div>
        </#if>
    </main>

    <footer class="projects-footer">
        <a href="/subjects" class="back-link">
            <i class="fas fa-arrow-left"></i> Back to Subjects
        </a>
    </footer>
</div>
</body>
</html>