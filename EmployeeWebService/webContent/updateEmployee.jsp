<%@ page import="service.EmployeeServiceImpl,model.Employee" %>
<%
    String id=request.getParameter("id");
    String name=request.getParameter("name");
    String salary=request.getParameter("salary");

    if(request.getParameter("update")!=null){
        EmployeeServiceImpl s=new EmployeeServiceImpl();
        s.updateEmployee(new Employee(
                Integer.parseInt(request.getParameter("id")),
                request.getParameter("name"),
                Double.parseDouble(request.getParameter("salary"))
        ));
        response.sendRedirect("index.jsp");
    }
%>
<html><body>
<h2>Update Employee</h2>
<form>
    <input type="hidden" name="id" value="<%=id%>"/>
    Name: <input type="text" name="name" value="<%=name%>"/><br/>
    Salary: <input type="text" name="salary" value="<%=salary%>"/><br/>
    <input type="submit" name="update" value="Update"/>
</form>
</body></html>
