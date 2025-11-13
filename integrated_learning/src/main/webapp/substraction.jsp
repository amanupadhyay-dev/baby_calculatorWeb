<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Subtraction</title>


<%@include file="../enabling_bootstrap/bootstrap.jsp"%>

<link rel="stylesheet" href="common_css/common_css.css">
</head>

<body>
<%@include file="../navbar/navbar.jsp"%>

	<div class="container mt-2">
		<div class="main-container mt-3">
		
			<h5 style="color: blue; text-align: center;">Substraction
				Operation</h5>
		</div>
	</div>

	<div class="sub-container mt-3">

		<form action="./substractionServlet" method="post">
			<div class="mb-3">
				<label><b>First Number</b></label> <br>
				 <input type="number" name="firstData_S" placeholder="Enter First Number">
			</div>

			<div class="mb-3">
				<label><b>Second Number</b></label> <br> 
				<input type="number" name="secondData_S" placeholder="Enter Second Number">
			</div>

			<button type="submit" class="btn btn-info">Click to Subtract
				2 Numbers</button>
		</form>
	</div>

</body>

</html>
<%@include file="../footer/footer.jsp"%>