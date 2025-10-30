<%--
  Created by IntelliJ IDEA.
  User: vuquo
  Date: 10/7/2025
  Time: 3:39 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<a href="http://localhost:8080/products?action=home">Home</a>
<form action="http://localhost:8080/products?action=add" method="post">
    <input type="number" name="id" placeholder="ID">
    <input type="text" name="name" placeholder="Name">
    <input type="number" name="price" placeholder="Price">
    <input type="text" name="image" placeholder="Image">
    <input type="submit">
</form>
</body>
</html>
