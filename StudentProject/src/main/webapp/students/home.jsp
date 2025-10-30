<%--
  Created by IntelliJ IDEA.
  User: vuquo
  Date: 10/7/2025
  Time: 7:22 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Student Management</title>
    <link rel="stylesheet" href="<c:url value="/style/home.css"/>">
</head>
<body>
<p>Username: ${currentUser.username} - Id: ${currentUser.id}</p>
<a href="/users?action=logout">Logout</a>
<a href="/students?action=add">add student</a>
<h1>Student List</h1>
<form action="/students?action=home" method="get">
    <input type="text" name="action" value="home" hidden="">
    <input type="search" name="search" placeholder="Search here...">
    <button>Search</button>
</form>
<table border="1">
    <tr>
        <td>Id</td>
        <td>Name</td>
        <td>Age</td>
        <td>Image</td>
        <td>Class</td>
        <th colspan="2">Action</th>
    </tr>
    <c:forEach var="item" items="${students}">
        <tr>
            <td>${item.id}</td>
            <td>${item.name}</td>
            <td>${item.age}</td>
            <td><img src="${item.image}" alt=""></td>
            <td>${item.classes.name}</td>
            <td>
                <a href="/students?action=edit&idEdit=${item.id}">Edit</a>
            </td>
            <td>
                <a href="/students?action=delete&idDelete=${item.id}">Delete</a>
            </td>
        </tr>
    </c:forEach>
</table>
</body>
</html>
