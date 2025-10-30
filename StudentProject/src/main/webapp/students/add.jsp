<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: vuquo
  Date: 10/9/2025
  Time: 9:35 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<a href="/students?action=home">home</a>
<h1>Form Add</h1>
<form action="/students?action=add" method="post">
    <input type="text" name="name" placeholder="Name">
    <input type="number" name="age" placeholder="Age">
    <input type="text" name="image" placeholder="Image">
    <select name="classId" id="">
        <c:forEach var="item" items="${classes}">
            <option value="${item.id}">${item.name}</option>
        </c:forEach>
    </select>
    <button>Submit</button>

</form>
</body>
</html>
