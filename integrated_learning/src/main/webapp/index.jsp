<html>
<head>
<title>Welcome Page</title>

<!-- BootStrap Link add kiya hmne   -->

<%@include file="../enabling_bootstrap/bootstrap.jsp"%>

<!-- CSS Link ko add kiya hmne hm ... -->

<link rel="stylesheet" href="common_css/common_css.css">
</head>


<body>
<%@include file="../navbar/navbar.jsp"%>


	<div class="container">
		<div class="row">
			<div class="col-md-12 mx-auto">

				<div class="col-sm-12 mt-3">
					<div class="card bg-light">
						<div class="card-header bg-warning">
							<h5 class="card-title">
								<b style="font-family: monospace; color: white; color: black;">Objective</b>
							</h5>
						</div>
						<div class="card-body">
							<p class="card-text">
								This is the Baby Calculator...<br> Which will perform
								Addition Subtraction Multiplication and division of 2 Numbers
							</p>
						</div>
					</div>
				</div>
			</div>
		</div>
	</div>
	
	
	<div class="container">
		<div class="row">
			<div class="col-md-12 mx-auto">
                <div class="row mt-3">
				<div class="col-sm-6">
					<div class="card bg-light">
						<div class="card-header bg-warning">
							<h5 class="card-title">
								<b style="font-family: monospace; color: black;">Add Operation:</b>
							</h5>
						</div>
						<div class="card-body">
							<p class="card-text">
								This Section will perform addition of 2 Numbers
							</p>
							<div class="d-grid gap-2 col-6 mx-auto mt-4">
							<a href="addition.jsp" class="btn btn-outline-info">Perform Addition Operation -</a>
							</div>
						</div>
					</div>
				</div>
				
				
				<div class="col-sm-6">
					<div class="card bg-light">
						<div class="card-header bg-warning">
							<h5 class="card-title">
								<b style="font-family: monospace; color: black;">Subtraction Operation:</b>
							</h5>
						</div>
						<div class="card-body">
							<p class="card-text">
								This Section will perform subtraction of 2 Numbers
							</p>
							<div class="d-grid gap-2 col-6 mx-auto mt-4">
							<a href="substraction.jsp" class="btn btn-outline-info">Perform Subtraction Operation -</a>
							</div>
						</div>
					</div>
				</div>
				
				<div class="col-sm-6">
					<div class="card bg-light">
						<div class="card-header bg-warning">
							<h5 class="card-title">
								<b style="font-family: monospace; color: black;">Multiplication Operation :</b>
							</h5>
						</div>
						<div class="card-body">
							<p class="card-text">
								This Section will perform multiplication of 2 Numbers
							</p>
							<div class="d-grid gap-2 col-6 mx-auto mt-4">
							<a href="multiplication.jsp" class="btn btn-outline-info">Perform Subtraction Operation -</a>
							</div>
						</div>
					</div>
				</div>
				
				<div class="col-sm-6">
					<div class="card bg-light">
						<div class="card-header bg-warning">
							<h5 class="card-title">
								<b style="font-family: monospace; color: black;">Division Operation :</b>
							</h5>
						</div>
						<div class="card-body">
							<p class="card-text">
								This Section will perform division of 2 Numbers
							</p>
							<div class="d-grid gap-2 col-6 mx-auto mt-4">
							<a href="division.jsp" class="btn btn-outline-info">Perform Division Operation -</a>
							</div>
						</div>
					</div>
				</div>
				
				
				
			</div>
		</div>
	</div>
	</div>

	<div class="container mt-2">
		<div class="main-container mt-4">
			<h4 style="color:Blue">Welcome to Baby Calculator Web Application</h4>
			<h5 style="color: Goldenrod">A lightweight and interactive web-based calculator designed to perform basic 
			arithmetic operations quickly and accurately.
			This project focuses on providing a clean, user-friendly, and responsive interface
			- all within a minimal and elegant layout</h5>
			<h5 style="color: Turquoise; text-align: center;">Using this Web Application
			A small Baby can perform below Operations</h5> <br>
			<h3 style="color: Teal;"> 1 - Addition of Two Numbers</h3>
			<h3 style="color: Teal;"> 2 -Subtraction of Two Numbers</h3>
			<h3 style="color: Teal;"> 3 -Multiplication of Two Numbers</h3>
			<h3 style="color: Teal;"> 4 -Division of Two Numbers</h3>
		</div>
	</div>

	
</body>
</html>

<%@include file="../footer/footer.jsp"%>
