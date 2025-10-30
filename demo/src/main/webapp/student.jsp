<%@ page import="com.demo.Student" %>
<%@ page import="java.util.List" %><%--
  Created by IntelliJ IDEA.
  User: vuquo
  Date: 10/2/2025
  Time: 5:26 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Danh sách sinh viên</title>
</head>
<body>
<h2>Danh sách sinh viên</h2>
<table border="1" cellpadding="10">
    <tr>
        <th>ID</th>
        <th>Tên</th>
        <th>Ảnh</th>
    </tr>
    <%
        List<Student> studentList = (List<Student>) request.getAttribute("studentList");
        if (studentList != null) {
            for (Student s : studentList) {
    %>
    <tr>
        <td><%= s.getId() %>
        </td>
        <td><%= s.getName() %>
        </td>
        <td><img src="<%= s.getImg() %>" width="100"/></td>
    </tr>
    <%
            }
        }
    %>
</table>
</body>
</html>
