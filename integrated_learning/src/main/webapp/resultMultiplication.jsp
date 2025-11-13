<%@page import="java.sql.Connection"%>
<%@page import="utility.DBConnection"%>
<%@page import="java.sql.Statement"%>
<%@page import="java.sql.ResultSet"%>

<html>
<head>
<title>Multiplication</title>

<!-- BootStrap Link add kiya hmne File adding   -->

<%@include file="../enabling_bootstrap/bootstrap.jsp"%>

<!-- CSS Link ko add kiya hmne hm ... -->

<link rel="stylesheet" href="common_css/common_css.css">
</head>
<body>
<%@include file="../navbar/navbar.jsp"%>

	<div class="container mt-2">
		<div class="main-container mt-3">
			<h5 style="color: blue; text-align: center;">Result of Multiplication page is -</h5>
		</div>
		<table class="table mt-3">
  
    <tr class="table-info">
      <th scope="col">First Input</th>
      <th scope="col">Second Input</th>
      <th scope="col">Result</th>
    </tr>
 
  <!-- Servelet se Communication MYSQL se   Java Code -->
  <% 
   try{
	   Connection  conn = DBConnection.getConnection();
	   Statement stmt = conn.createStatement();
	   String query = "select *from multiplication_data where id_mul In (select Max(id_mul) from multiplication_data)";
	   ResultSet rs = stmt.executeQuery(query);
	   while(rs.next()){
		
  %>
  
    <tr>
      <td><%=rs.getString(2) %></td>
      <td><%=rs.getString(3) %></td>
      <td><%=rs.getString(4) %></td>
    </tr>
   
    <%
	   }
   }catch(Exception e){
	 System.out.println(e);
   }
    
    %>
    
 
</table>
		
	</div>

</body>
</html>
<%@include file="../footer/footer.jsp"%>
