<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%--
  Created by IntelliJ IDEA.
  User: 98917
  Date: 3/26/2022
  Time: 11:27 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix = "c" uri = "http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>

<html>
<head>
<meta name="viewport" content="width=device-width, initial-scal=1,shrink-to-fit=no">
<title>signup</title>
<link rel="stylesheet" type="text/css"
      href="webjars/bootstrap/5.1.3/css/bootstrap.min.css"/>
</head>
<body>
<%@include file="header.jsp"%>
<div class="container">
    <br>
    <br>
    <div class="card">
        <h1 class="text-center">Login</h1>
        <form class="text-center border border-light p-5" action="/login" method="post">
            <input class="form-controll mb-4" type="text" name="username" required placeholder="Username"/>
            <br>
            <br>
            <input class="form-controll mb-4"  type="password" name="password" required placeholder="Password"/>
            <br>
            <br>
<%--
           <input type="checkbox" name="remember-me" />
--%>
            <input class="btn btn-info btn-block my-4" value="Submit"  type="submit">
        </form>
        <c:if test="${param.error ne null}">
            <h4 class="text-danger text-center">You don't have any account or your username or password is invalid!</h4>
        </c:if>
        <c:if test="${param.logout ne null}">
            <h4 class="text-success text-center">You have been successfully logged out!</h4>
        </c:if>

    </div>
</div>
</body>
</html>
