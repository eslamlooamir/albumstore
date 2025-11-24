<%--
  Created by IntelliJ IDEA.
  User: 98917
  Date: 3/29/2022
  Time: 12:00 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix = "c" uri = "http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <title>Add Singer</title>
    <meta name="viewport" content="width=device-width, initial-scal=1,shrink-to-fit=no">
    <link href="<c:url value="/webjars/bootstrap/5.1.3/css/bootstrap.min.css"/>" rel="stylesheet">

</head>
<body>
<%@include file="header.jsp"%>
<div class="container">
    <div class="card">
        <form class="text-center border border-light p-5" action="/admin/addsingertodb" method="post">

            <p class=" h4 mb-4">Add Singer</p>


            <input type="text"  class="form-control mb-4" placeholder="First name" name="fname" required>
            <input type="text"  class="form-control mb-4" placeholder="Last name" name="lname" required>
            <input type="text"  class="form-control mb-4" placeholder="Nick name" name="nickname" required>



            <button class="btn btn-info btn-block my-4" type="submit">Submit</button>


        </form>
    </div>

</div>

<c:if test="${error ne null}">
    <br>
    <span>error: ${error}</span>
</c:if>
</body>
</html>
