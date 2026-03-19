<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<html>
<head>
    <title>Employee Management</title>
</head>
<body>

<h2>Add Employee</h2>

<form action="saveEmployee" method="post">
    Name: <input type="text" name="name"><br><br>
    Department: <input type="text" name="department"><br><br>
    Salary: <input type="number" name="salary"><br><br>
    <input type="submit" value="Save">
</form>

<hr>

<h2>Employee List</h2>

<table border="1">
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Department</th>
        <th>Salary</th>
        <th>Action</th>
    </tr>

    <c:forEach var="emp" items="${list}">
        <tr>
            <td>${emp.id}</td>
            <td>${emp.name}</td>
            <td>${emp.department}</td>
            <td>${emp.salary}</td>
            <td>
                <a href="delete/${emp.id}">Delete</a>
            </td>
        </tr>
    </c:forEach>

</table>

</body>
</html>