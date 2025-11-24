<%--
  Created by IntelliJ IDEA.
  User: 98917
  Date: 3/13/2022
  Time: 8:22 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>
<%@ taglib prefix = "c" uri = "http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
  <meta name="viewport" content="width=device-width, initial-scal=1,shrink-to-fit=no">
    <title>signup</title>
  <link href="<c:url value="/webjars/bootstrap/5.1.3/css/bootstrap.min.css"/>" rel="stylesheet">


</head>
<body>
<%@include file="header.jsp"%>
<div class="container">

<br>
<br>
  <div class="card">
    <h1 class="text-center">Signup</h1>
<form class="text-center border border-light p-5" action="/signuppage/signup" method="post">
  <input class="form-controll mb-4" type="text" name="username" required placeholder="Username"/>
  <br>
  <br>
  <input class="form-controll mb-4"  type="password" name="password" required placeholder="Password"/>
  <br>
  <br>
  <input class="btn btn-info btn-block my-4" value="Submit" type="submit">
</form>
    <br>
    <h4 class="text-warning">
      <% String error = (String) request.getAttribute("signuperror");
        if(error!=null && error.isEmpty()==false){
          out.println(error);

        }

      %>
    </h4>
    <br>
  </div>
</div>
</body>
</html>
