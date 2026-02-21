<!DOCTYPE html>
<html lang="en" data-theme="light">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Main Page | Project Hub</title>
    <link rel = "stylesheet" href="/static/css/main_page/main_page_${theme}.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css">
</head>
<body>
<div class="container">
    <header>
        <div class="welcome-message">
            <h1>Welcome back, ${username}!</h1>
        </div>

        <div class="theme-switcher">
            <h2>Select Theme</h2>
            <form class="theme-form" action="/theme" method="get">
                <select name="theme" id="theme-select">
                    <option value="light">Light Mode</option>
                    <option value="dark">Dark Mode</option>
                </select>
            </form>
        </div>
    </header>

    <main class="dashboard">
        <div class="card">
            <div class="card-icon">
                <i class="fas fa-plus-circle"></i>
            </div>
            <h3>Create Project</h3>
            <p>Start a new project from scratch</p>
            <form action="/creationProjectPage" method="get">
                <button type="submit">CREATE</button>
            </form>
        </div>

        <div class="card">
            <div class="card-icon">
                <i class="fas fa-project-diagram"></i>
            </div>
            <h3>My Projects</h3>
            <p>View and manage your existing projects</p>
            <form action="/showOwnProjects" method="get">
                <button type="submit">VIEW</button>
            </form>
        </div>

        <div class="card search-card">
            <div class="card-icon">
                <i class="fas fa-search"></i>
            </div>
            <h3>Find Projects</h3>
            <p>Search for projects by subject</p>
            <form action="/showProjectsBySubject" method="get">
                <input class="search-input" id="projects" type="text" name="subject" placeholder="Enter subject to search...">
                <button type="submit">SEARCH</button>
            </form>
        </div>

        <div class="card">
            <div class="card-icon">
                <i class="fas fa-users"></i>
            </div>
            <h3>Collaborations</h3>
            <p>View projects you're collaborating on</p>
            <form action="/showMyCollaborations" method="get">
                <button type="submit">VIEW</button>
            </form>
        </div>

        <div class="card">
            <div class="card-icon">
                <i class="fas fa-user-circle"></i>
            </div>
            <h3>Profile</h3>
            <p>View and edit your profile</p>
            <form action="/showProfile" method="get">
                <button type="submit">PROFILE</button>
            </form>
        </div>

        <div class="card">
            <div class="card-icon">
                <i class="fas fa-sign-out-alt"></i>
            </div>
            <h3>Logout</h3>
            <p>Sign out of your account</p>
            <form action="/perform_logout" method="post">
                <input type = "hidden" name = "_csrf" value="${_csrf.token}">
                <button type="submit">LOGOUT</button>
            </form>
        </div>

        <div class="card">
            <div class="card-icon">
                <i class="fas fa-lock"></i>
            </div>
            <h3>Admin Panel</h3>
            <p>Access administrative functions</p>
            <form action="/getAdminPage" method="get">
                <button type="submit">ADMIN</button>
            </form>
        </div>
    </main>
</div>
</body>
</html>