<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.example.md05_session03_bai05.model.Student" %>
<%@ page import="java.util.List" %>

<html>
<head><title>Danh sách sinh viên</title></head>
<body>
<h2>Danh sách sinh viên</h2>
<table border="1">
    <tr>
        <th>ID</th><th>Họ tên</th><th>Tuổi</th><th>Địa chỉ</th><th>Hành động</th>
    </tr>
    <%
        List<Student> list = (List<Student>) request.getAttribute("students");
        for (Student s : list) {
    %>
    <tr>
        <td><%= s.getId() %></td>
        <td><%= s.getName() %></td>
        <td><%= s.getAge() %></td>
        <td><%= s.getAddress() %></td>
        <td>
            <a href="edit-student?id=<%= s.getId() %>">Sửa</a> |
            <a href="delete-student?id=<%= s.getId() %>"
               onclick="return confirm('Bạn có chắc chắn muốn xóa sinh viên này?');">Xóa</a>
        </td>
    </tr>
    <% } %>
</table>
</body>
</html>
