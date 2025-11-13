<%@ page import="service.EmployeeServiceImpl,model.Employee" %>
<%
    if(request.getParameter("submit")!=null){
        String name=request.getParameter("name");
        double salary=Double.parseDouble(request.getParameter("salary"));
        EmployeeServiceImpl s=new EmployeeServiceImpl();
        s.addEmployee(new Employee(0,name,salary));
        response.sendRedirect("index.jsp");
    }
%>
<html><body>
<h2>Add Employee</h2>
<form>
    Name: <input type="text" name="name"/><br/>
    Salary: <input type="text" name="salary"/><br/>
    <input type="submit" name="submit" value="Add"/>
</form>
</body></html>
