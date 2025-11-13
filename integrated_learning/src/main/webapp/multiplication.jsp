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
			<h5 style="color: blue; text-align: center;">Multiplication
				Operation</h5>
		</div>
	</div>

	<div class="add-container mt-3">

		<form action="./multiplicationServlet" method="post" >            
			<div class="mb-3">
				<label><b>First Number</b></label> <br> 
				<!-- Name Attribute name="firstData is most Imp Don't Forgot -->
				<input type="number" name="firstData_M" placeholder="Enter First Number">
			</div>

			<div class="mb-3">
				<label><b>Second Number</b></label> <br> 
				<input type="number" name="secondData_M" placeholder="Enter Second Number">
			</div>


			<button type="submit" class="btn btn-info">Click to Multiply 2
				Numbers</button>
		</form>

	</div>

</body>
</html>
<%@include file="../footer/footer.jsp"%>
