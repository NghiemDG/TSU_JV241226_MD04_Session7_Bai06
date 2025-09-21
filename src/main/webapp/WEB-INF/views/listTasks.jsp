<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: dogia
  Date: 9/21/2025
  Time: 4:57 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Danh sách công việc</title>
    <link rel="stylesheet" href="/css/list-css.css">
</head>
<body>
<div class="container">
    <div class="header">
        <h1>📋 Danh sách công việc</h1>
        <a href="/tasks/add" class="add-btn">+ Thêm công việc</a>
    </div>

    <table>
        <thead>
        <tr>
            <th>Tên công việc</th>
            <th>Trạng thái</th>
            <th>Mô tả</th>
            <th>Hành động</th>
        </tr>
        </thead>
        <tbody>
<%--        <tr class="completed">--%>
<c:forEach items="${tasks}" var="t">
    <tr class="${t.status? "completed" : ""}">
        <td class="task-name">${t.taskName}</td>
        <td><span class="status status-in-progress">${t.status? "Hoàn thành" : "Đang thực hiện"}</span></td>
        <td class="description">${t.description}</td>
        <td class="actions">
            <a href="/tasks/edit/${t.taskId}" class="btn btn-edit">Sửa</a>
            <a href="/tasks/delete/${t.taskId}" onclick="return confirm('Bạn có muốn xóa công việc ${t.taskName} chứ?')" class="btn btn-delete">Xóa</a>
        </td>
    </tr>
</c:forEach>

        </tbody>
    </table>
</div>
</body>
</html>