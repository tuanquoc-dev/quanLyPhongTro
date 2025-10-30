<%--
  Created by IntelliJ IDEA.
  User: vuquo
  Date: 10/7/2025
  Time: 7:22 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Student Management</title>
    <style>
        img {
            width: 100px;
            height: 100px;
            object-fit: cover;
        }
    </style>
</head>
<body>
<a href="">add student</a>
<h1>Student List</h1>
<table border="1">
    <tr>
        <td>Id</td>
        <td>Name</td>
        <td>Age</td>
        <td>Image</td>
        <td colspan="2">Action</td>
    </tr>
    <c:forEach var="item" items="${students}">
        <tr>
            <td>${item.id}</td>
            <td>${item.name}</td>
            <td>${item.age}</td>
            <td><img src="${item.image}" alt=""></td>
            <td>
                <button>edit</button>
            </td>
            <td>
                <button>delete</button>
            </td>
        </tr>
    </c:forEach>
</table>
</body>
</html>
