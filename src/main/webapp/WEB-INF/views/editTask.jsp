<%--
  Created by IntelliJ IDEA.
  User: dogia
  Date: 9/21/2025
  Time: 5:03 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Thêm công việc mới</title>
    <link rel="stylesheet" href="/css/add-css.css">
</head>
<body>
<div class="container">
    <a href="#" class="back-link">← Quay lại</a>

    <h1>Cập nhật công việc </h1>

    <form method="post" action="/tasks/edit/${task.taskId}">
        <!-- Tên công việc -->
        <div class="form-group">
            <label for="name">Tên công việc:</label>
            <input
                    type="text"
                    id="name"
                    name="taskName"
                    placeholder="Nhập tên công việc..."
                    value="${task.taskName}"
            >
        </div>

        <!-- Trạng thái -->
        <div class="form-group">
            <label for="status">Trạng thái:</label>
            <select id="status" name="status">
                <option value="false">Đang thực hiện</option>
                <option value="true">Hoàn thành</option>
            </select>
        </div>

        <!-- Mô tả -->
        <div class="form-group">
            <label for="description">Mô tả:</label>
            <textarea
                    id="description"
                    name="description"
                    placeholder="Nhập mô tả công việc..."
            >${task.description}</textarea>
        </div>

        <!-- Nút hành động -->
        <div class="form-actions">
            <a href="/tasks" class="btn btn-secondary">Hủy</a>
            <button type="submit" class="btn btn-primary">Cập nhật</button>
        </div>
        <input type="hidden" name="taskId" value="${task.taskId}">
    </form>
</div>
</body>
</html>