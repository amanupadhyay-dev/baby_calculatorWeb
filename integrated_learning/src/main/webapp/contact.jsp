<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Contact</title>

<style>
/*CSS style for the Registration from container */
.registration-container {
width: 600px;              /* Set The Width of the container*/
margin: 0 auto;           /* Center the Container horizontally */
padding: 20px;            /* Add some padding inside the container */
border: 2px solid #ccc;  /* Add a Border */ 
border-radius: 10px;      /* Add some border Radius */
background-color: #f9f9f9; /* Background Color */
}

/* CSS style for the heading */
.registration-heading {
text-align: center;         /* Center the Heading Text */
}
/* CSS style for input */
.input-field{
width: 100%;
padding: 8px;
margin: 5px 0;
box-sizing: border-box;
}

h1{
background-color: #3377ff;
color: #ffffff;
border-radius: 25px;
font-family: "Comic Sans MS", "Comic Sans", cursive;
}
</style>

<%@include file="../enabling_bootstrap/bootstrap.jsp"%>

<link rel="stylesheet" href="common_css/common_css.css">

</head>
<body>
<%@include file="../navbar/navbar.jsp"%>

<div class="registration-container mt-3">
		<div class="container">
			
			<div class="row">
			<div class="col-md-12 offset-md">
			
			   <div class="card mt-3">
			   <div class="card-header bg-secondary text-white text-center">
			   <h2>Submit Your Query to Us :</h2>
			   </div>
			<div class="card-body">
			<form action="./ContactUs" method="post">
			<div class="from-group">
			<label for="name" style="color: black;"><b>Name</b></label>
			<input name="user_name" type="text" class="form-control" id="name"
			aria-describedby="emailHelp" placeholder="Enter Your Name Here...!!">
			</div>
			
			<div class="from-group">
			<label for="email" style="color:black;"><b>Email-ID</b></label>
				<input name="user_email" type="email" class="form-control" id="email"
			aria-describedby="emailHelp" placeholder="Enter Your Email-ID Here...!!">
			</div>
			
			<div class="form-group">
			<label for="phone" style="color: black;"><b>Phone Number</b></label>
			<input name="user_phone" type="number" class="form-control" id="phone"
			aria-describedby="emailHelp" placeholder="Enter Your Phone Number Here...!!">
			</div>
			
			<div class="form-group">
			<label for="subject" style="color: black;"><b>Subject</b></label>
			<input name="subjectOfQuery" type="text" class="form-control"
			id="subjectOfQuery" aria-describedby="emailHelp"
			placeholder="Enter your Subject Related to Your Query Here...!!">
			</div>
			
			<div class="form-group">
			<label for="yourProblem" style="color: black;"><b>Your Thoughts</b></label>
			<textarea name="yourProblem" style="height: 150px;" class="from-control"
			placeholder="Enter Your Statement for Query Here...!!"></textarea>
			</div>
			 
			 <div class="d-grid gap-2 d-md-flex justify-content-md-end mt-2">
			 <button class="btn btn-warning me-md-2">Submit Your Issue</button>
			 <!-- <button class="btn btn-warning" type="submit">Rejected All</button> -->
			 </div>
			
			<!-- <div class="container text-center" 
			<button class="btn btn-warning mt-2"> Submit Your Issue</button>
			<a href="login.jsp" class="text-right d-block mb-2" 
			<h6 style="color: blue;">Login Page </h6>
			</a>  </div>  -->
			
			</form>
			</div>
			</div>
			
			</div>
			
			</div>
			
		</div>
	</div>

</body>
</html>
<%@include file="../footer/footer.jsp"%>