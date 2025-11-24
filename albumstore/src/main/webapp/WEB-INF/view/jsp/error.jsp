<%--
  Created by IntelliJ IDEA.
  User: amireslamlou
  Date: 3/27/22
  Time: 5:16 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>
<%@ taglib prefix = "c" uri = "http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <link href="<c:url value="/webjars/bootstrap/5.1.3/css/bootstrap.min.css"/>" rel="stylesheet">

    <title>error</title>
</head>
<body>
<%@include file="header.jsp"%>
${status}
${error}
</body>
</html>
