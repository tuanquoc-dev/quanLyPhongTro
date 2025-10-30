<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: vuquo
  Date: 10/2/2025
  Time: 8:37 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Student</title>
</head>
<body>
<h1>Danh sách sinh viên</h1>
<table border="1" cellpadding="5" cellspacing="0">
  <tr>
    <td>ID</td>
    <td>Họ tên</td>
    <td>Tuổi</td>
  </tr>

<c:forEach var="student" items="${students}">
  <tr>
    <td>${student.id}</td>
    <td>${student.name}</td>
    <td>${student.age}</td>
  </tr>
</c:forEach>
</table>

</body>
</html>
