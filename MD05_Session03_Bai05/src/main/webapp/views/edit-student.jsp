<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.example.md05_session03_bai05.model.Student" %>

<%
    Student student = (Student) request.getAttribute("student");
%>

<html>
<head><title>Sửa sinh viên</title></head>
<body>
<h2>Sửa thông tin sinh viên</h2>
<form action="edit-student" method="post">
    <input type="hidden" name="id" value="<%= student.getId() %>"/>
    Tên: <input type="text" name="name" value="<%= student.getName() %>"/><br/>
    Tuổi: <input type="number" name="age" value="<%= student.getAge() %>"/><br/>
    Địa chỉ: <input type="text" name="address" value="<%= student.getAddress() %>"/><br/>
    <input type="submit" value="Cập nhật"/>
</form>
</body>
</html>
