<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<!-- Latest compiled and minified CSS -->
<link rel="stylesheet"
	href="https://maxcdn.bootstrapcdn.com/bootstrap/3.3.7/css/bootstrap.min.css">
<!-- jQuery library -->
<script
	src="https://ajax.googleapis.com/ajax/libs/jquery/3.3.1/jquery.min.js"></script>

<!-- Latest compiled JavaScript -->
<script
	src="https://maxcdn.bootstrapcdn.com/bootstrap/3.3.7/js/bootstrap.min.js"></script>
<link rel="stylesheet" type="text/css" href="css/bootstrap.min.css">
<script src="js/jquery.js"></script>
<script src="js/bootstrap.min.js"></script>
<link href="<c:url value="/css/techhub.css" />" rel="stylesheet">
<link href='https://fonts.googleapis.com/css?family=Lato'
	rel='stylesheet'>
<title>Admin Login</title>
<link rel="icon" type="image/png" href="jsp/images/techhub.png" />
</head>
<body>
	<%-- 	<jsp:include page="HomePageHeader.jsp"></jsp:include>
 --%>
	<div class="container">
		<form action="dashboard" method="post">
			<div class="panel panel-default"
				style="margin-left: 400px; height: 300px; margin-right: 200px">
				<div class="panel-heading">
					<strong>E Learning Admin Login</strong>
				</div>
				<div class="panel-body">

					<div class="row">
						<div class="col-lg-2 col-sm-2 col-sx-2"></div>
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<label for="Name">User Name:</label> <input type="text"
									class="form-control" placeholder="Enter User Name" name="user">
							</div>
						</div>
					</div>
					<div class="row">
						<div class="col-lg-2 col-sm-2 col-sx-2"></div>
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<label for="password">Password:</label> <input type="password"
									class="form-control" placeholder="Enter Password" name="pass">
							</div>
						</div>
					</div>
					<div class="row">
						<div class="col-lg-2 col-sm-2 col-sx-2"></div>
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<label for="password"></label>
								<button type="submit" name="sub" class="btn btn-primary"
									style="margin-left: 50px;">Login</button>
							</div>
						</div>
					</div>
				</div>
			</div>
		</form>
	</div>
	<%-- 	<jsp:include page="HomePageFooter.jsp"></jsp:include> --%>
</body>
</html>