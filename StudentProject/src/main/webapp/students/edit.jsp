<%--
  Created by IntelliJ IDEA.
  User: vuquo
  Date: 10/11/2025
  Time: 2:45 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<a href="/students?action=home">Home</a>
<h1>Edit</h1>
<form action="/students?action=edit" method="post">
    <input type="number" name="id" placeholder="Id" value="${studentEdit.id}" readonly>
    <input type="text" name="name" placeholder="Name" value="${studentEdit.name}">
    <input type="number" name="age" placeholder="Age" value="${studentEdit.age}">
    <input type="text" name="image" placeholder="Image" value="${studentEdit.image}">
    <button>Submit</button>
</form>
</body>
</html>
