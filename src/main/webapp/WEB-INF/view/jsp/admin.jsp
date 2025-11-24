<%--
  Created by IntelliJ IDEA.
  User: 98917
  Date: 3/28/2022
  Time: 10:32 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>
<%@ taglib prefix = "c" uri = "http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <title>Admin</title>
    <meta name="viewport" content="width=device-width, initial-scal=1,shrink-to-fit=no">

    <link rel="stylesheet" type="text/css"
          href="webjars/bootstrap/5.1.3/css/bootstrap.min.css"/>
    <link href="<c:url value="/webjars/bootstrap/5.1.3/css/bootstrap.min.css"/>" rel="stylesheet">
</head>
<body>
<%@include file="header.jsp"%>
<div class="container">
    <br>
    <c:if test="${singers ne null}">

        <table class="table table-striped">
            <thead >
            <tr>
                <td scope="col" width="50">#</td>
                <td scope="col" width="150">First Name</td>
                <td scope="col" width="150">Last Name</td>
                <td scope="col" width="150">Nick Name</td>
                <td scope="col" width="100">Open</td>
            </tr>
            </thead>

            <c:forEach items="${singers}" var="s">

                <tbody>
                <td scope="row"> <c:out value="${s.id}"/> </td>
                <td scope="row"> <c:out value="${s.firstname}"/> </td>
                <td scope="row"> <c:out value="${s.lastname}"/> </td>
                <td scope="row"> <c:out value="${s.nickname}"/> </td>
                <td scope="row"> <a href='/admin/visitalbum/?id=${s.id}'>${s.id}</a> </td>
                </tbody>
            </c:forEach>

        </table>

    </c:if>
    <button class="btn btn-primary" onclick="window.location.href = '/admin/addsingerpage'">Add Singer</button>
    <button class="btn btn-primary" onclick="window.location.href = '/admin/categorylist'"> best selling album</button>
    <button class="btn btn-primary" onclick="window.location.href = '/admin/topvote'"> best Vote album</button>
</div>
<br>
<br>
</body>
</html>
