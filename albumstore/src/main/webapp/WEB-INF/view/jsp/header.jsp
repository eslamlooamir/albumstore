<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>

<nav class="nav navbar-expand-sm bg-dark navbar-dark">
    <ul class="navbar-nav">
        <li class="nav-item">

            <a  href="/" class="nav-link">Home</a>
        </li>
        <sec:authorize access="!isAuthenticated()">
        <li class="nav-item">
            <a class="nav-link" href="/signuppage">Signup</a>
        </li>
        <li class="nav-item">

            <a class="nav-link" href="/login">Login</a>
        </li>
        </sec:authorize>
        <li class="nav-item">

            <a   href="/aboutus" class="nav-link">About us</a>
        </li>
        <sec:authorize access="hasRole('ROLE_ADMIN')">
        <li class="nav-item">

            <a   href="/admin/adminpage" class="nav-link">Admin panel</a>
        </li>
        </sec:authorize>
        <li class="nav-item">

            <a   href="/logout" class="nav-link">Logout</a>
        </li>

    </ul>

</nav>