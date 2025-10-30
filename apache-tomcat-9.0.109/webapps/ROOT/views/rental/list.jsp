<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
  <title>Danh sách thuê phòng</title>
  <style>
    body {
      font-family: Arial, sans-serif;
      background: #f3f4f6;
      margin: 0;
      padding: 0;
    }
    .container {
      width: 90%;
      margin: 30px auto;
      background: #fff;
      border-radius: 8px;
      padding: 20px;
      box-shadow: 0 0 10px rgba(0,0,0,0.1);
    }
    h2 {
      text-align: center;
      color: #333;
    }
    form {
      margin-bottom: 15px;
    }
    table {
      width: 100%;
      border-collapse: collapse;
      margin-top: 15px;
    }
    th, td {
      padding: 10px;
      border: 1px solid #ccc;
      text-align: center;
    }
    th {
      background: #f0f0f0;
    }
    .actions a, .actions button {
      text-decoration: none;
      padding: 6px 12px;
      background: #007bff;
      color: #fff;
      border-radius: 4px;
      margin: 0 3px;
    }
    .actions a:hover, .actions button:hover {
      background: #0056b3;
    }
    .delete-btn {
      background: #dc3545 !important;
    }
    .top-actions {
      display: flex;
      justify-content: space-between;
      align-items: center;
    }
    input[type="text"] {
      padding: 6px;
      width: 250px;
      border: 1px solid #ccc;
      border-radius: 4px;
    }
    input[type="submit"] {
      padding: 6px 12px;
      background: #28a745;
      color: white;
      border: none;
      border-radius: 4px;
    }
    input[type="submit"]:hover {
      background: #218838;
    }
  </style>
</head>
<body>
<div class="container">
  <h2>Danh sách thuê phòng</h2>

  <div class="top-actions">
    <form action="${pageContext.request.contextPath}/rentals" method="get">
      <input type="hidden" name="action" value="search">
      <input type="text" name="keyword" placeholder="Tìm theo mã phòng, tên, SĐT..." value="${param.keyword}">
      <input type="submit" value="Tìm kiếm">
    </form>
    <div>
      <a href="${pageContext.request.contextPath}/rentals?action=add">➕ Thêm mới</a>
    </div>
  </div>

  <form action="${pageContext.request.contextPath}/rentals?action=deleteMany" method="post" id="deleteManyForm">
    <table>
      <thead>
      <tr>
        <th><input type="checkbox" id="selectAll"></th>
        <th>ID</th>
        <th>Mã phòng</th>
        <th>Tên người thuê</th>
        <th>Số điện thoại</th>
        <th>Ngày bắt đầu</th>
        <th>Hình thức TT</th>
        <th>Ghi chú</th>
        <th>Hành động</th>
      </tr>
      </thead>
      <tbody>
      <c:forEach var="r" items="${rentals}">
        <tr>
          <td><input type="checkbox" name="ids" value="${r.id}"></td>
          <td>${r.id}</td>
          <td>${r.roomCode}</td>
          <td>${r.tenantName}</td>
          <td>${r.phone}</td>
          <td>${r.startDate}</td>
          <td>${r.paymentMethodName}</td>
          <td>${r.note}</td>
          <td class="actions">
            <a href="${pageContext.request.contextPath}/rentals?action=edit&id=${r.id}">Sửa</a>
            <a href="${pageContext.request.contextPath}/rentals?action=delete&id=${r.id}"
               class="delete-btn"
               onclick="return confirm('Bạn có chắc chắn muốn xóa không?')">Xóa</a>
          </td>
        </tr>
      </c:forEach>

      <c:if test="${empty rentals}">
        <tr>
          <td colspan="9">Không có dữ liệu</td>
        </tr>
      </c:if>
      </tbody>
    </table>

    <br>
    <button type="submit" class="delete-btn"
            onclick="return confirm('Bạn có chắc chắn muốn xóa các mục đã chọn không?')">🗑 Xóa nhiều
    </button>
  </form>
</div>

<script>
  // Chọn / bỏ chọn tất cả checkbox
  document.getElementById("selectAll").addEventListener("change", function () {
    const checkboxes = document.querySelectorAll("input[name='ids']");
    for (const cb of checkboxes) {
      cb.checked = this.checked;
    }
  });
</script>
</body>
</html>
