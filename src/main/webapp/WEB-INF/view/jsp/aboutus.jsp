<%--
  Created by IntelliJ IDEA.
  User: 98917
  Date: 3/13/2022
  Time: 9:41 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix = "c" uri = "http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <title>Title</title>
</head>
<body>
<%@include file="header.jsp"%>
<div class="container">

  <div class="card">
    <h1 class="text-center text-info"><%=out.println(request.getAttribute("appcreator"))%></h1>
    <h2 class="text-center text-info"><%=out.println(request.getAttribute("appprofessor"))%></h2>
    <h3 class="text-center text-info"><%=out.println(request.getAttribute("appuniversity"))%></h3>
  </div>
</div>

</body>
</html>
