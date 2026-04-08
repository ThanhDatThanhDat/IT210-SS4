<%--
  Created by IntelliJ IDEA.
  User: dt222
  Date: 08/04/2026
  Time: 9:16 CH
  To change this template use File | Settings | File Templates.
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Kết quả lọc món ăn</title>
    <style>
        body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; line-height: 1.6; padding: 30px; }
        .container { border: 1px solid #ddd; padding: 20px; border-radius: 8px; background-color: #f9f9f9; width: 400px; }
        .highlight { color: #e74c3c; font-weight: bold; }
        .success-msg { color: #27ae60; font-style: italic; }
    </style>
</head>
<body>
<div class="container">
    <h2>KẾT QUẢ TÌM KIẾM</h2>
    <p class="success-msg">Trạng thái: ${msg}</p>
    <hr>
    <p>Danh mục lựa chọn: <span class="highlight">${cate}</span></p>
    <p>Giới hạn hiển thị: <span class="highlight">${lim}</span> sản phẩm</p>
</div>
</body>
</html>
