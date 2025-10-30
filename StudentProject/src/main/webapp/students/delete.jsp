<%--
  Created by IntelliJ IDEA.
  User: vuquo
  Date: 10/12/2025
  Time: 4:00 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Delete</title>
</head>
<body>
<center>
    <h2>Are u sure delete ${studentDelete.name}</h2>
    <form action="/students?action=delete&id=${studentDelete.id}" method="post">
        <button>yes</button>
    </form>
    <a href="/students?action=home"><button>No</button></a>
</center>

</body>
</html>
