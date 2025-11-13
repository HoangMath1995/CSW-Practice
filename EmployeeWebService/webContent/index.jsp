<%@ page import="service.EmployeeServiceImpl,model.Employee,java.util.*" %>
<%
    EmployeeServiceImpl service = new EmployeeServiceImpl();
    List<Employee> list = service.getEmployees();
%>
<html>
<head><title>Employees</title></head>
<body>
<h2>All Employees</h2>
<table border="1">
    <tr><th>ID</th><th>Name</th><th>Salary</th><th>Action</th></tr>
    <% for (Employee e : list) { %>
    <tr>
        <td><%=e.getId()%></td>
        <td><%=e.getName()%></td>
        <td><%=e.getSalary()%></td>
        <td>
            <a href="updateEmployee.jsp?id=<%=e.getId()%>&name=<%=e.getName()%>&salary=<%=e.getSalary()%>">Edit</a>
        </td>
    </tr>
    <% } %>
</table>
<br/>
<a href="addEmployee.jsp">Add New Employee</a>
</body>
</html>
