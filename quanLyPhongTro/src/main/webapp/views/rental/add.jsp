<%--
  Created by IntelliJ IDEA.
  User: vuquo
  Date: 10/30/2025
  Time: 8:43 PM
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Thêm hợp đồng thuê phòng</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
</head>
<body class="bg-light">

<div class="container mt-5">
    <div class="card shadow">
        <div class="card-header bg-primary text-white">
            <h4>Thêm hợp đồng thuê phòng</h4>
        </div>
        <div class="card-body">
            <form action="${pageContext.request.contextPath}/rentals?action=add" method="post">
                <div class="mb-3">
                    <label class="form-label">Tên khách thuê:</label>
                    <input type="text" name="tenantName" class="form-control" required>
                </div>

                <div class="mb-3">
                    <label class="form-label">Số điện thoại:</label>
                    <input type="text" name="phone" class="form-control" required>
                </div>

                <div class="mb-3">
                    <label class="form-label">Hình thức thanh toán:</label>
                    <select name="paymentMethodId" class="form-select" required>
                        <option value="">-- Chọn hình thức thanh toán --</option>
                        <c:forEach var="pm" items="${paymentMethods}">
                            <option value="${pm.id}">${pm.name}</option>
                        </c:forEach>
                    </select>
                </div>

                <div class="mb-3">
                    <label class="form-label">Ngày bắt đầu thuê:</label>
                    <input type="date" name="startDate" class="form-control" required min="<%= java.time.LocalDate.now() %>">
                </div>

                <div class="mb-3">
                    <label class="form-label">Ghi chú:</label>
                    <textarea name="note" class="form-control" rows="3"></textarea>
                </div>

                <div class="d-flex justify-content-between">
                    <a href="${pageContext.request.contextPath}/rentals" class="btn btn-secondary">Quay lại</a>
                    <button type="submit" class="btn btn-success">Lưu hợp đồng</button>
                </div>
            </form>
        </div>
    </div>
</div>

</body>
</html>
