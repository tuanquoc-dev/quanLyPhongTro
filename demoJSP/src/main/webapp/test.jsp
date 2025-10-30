<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%--
  Created by IntelliJ IDEA.
  User: vuquo
  Date: 10/2/2025
  Time: 7:30 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
  <title>Test</title>
</head>
<body>
<% String name = (String) request.getAttribute("name");%>
<h1>Hello ${name}</h1>

<h1>Danh sách tên</h1>
<c:forEach var="item" items="${names}">
  <c:if test="${item.startsWith('L')}">
          <p>Name: ${item} </p>
  </c:if>
</c:forEach>




<%--JSTL: là 1 thư viện sử dụng các giá trí mà sẻvlet truyền
sang jsp 1 cách dễ dàng
in ra được giá trị
chạy vòng lặp
sử dụng cấu trúc điều kiện
--%>
</body>
</html>
