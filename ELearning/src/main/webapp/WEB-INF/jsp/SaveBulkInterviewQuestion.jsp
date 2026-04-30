<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html lang="en">
<head>
<title>Save Bulk Interview Question</title>
<link rel="icon" type="image/png" href="images/techhub.png" />
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<link rel="stylesheet"
	href="https://maxcdn.bootstrapcdn.com/bootstrap/3.3.7/css/bootstrap.min.css">
<script
	src="https://ajax.googleapis.com/ajax/libs/jquery/3.3.1/jquery.min.js"></script>
<script
	src="https://maxcdn.bootstrapcdn.com/bootstrap/3.3.7/js/bootstrap.min.js"></script>
<link rel="stylesheet" type="text/css" href="style4.css">
</head>
<body>
	<jsp:include page="AdminMaster.jsp"></jsp:include>
	<div class="container">
		<form name="assignment" method="POST"
			action="SaveSingleInterviewQuestion"
			onsubmit="return confirm('Are you sure you want to Submit ?');">
			<div class="panel panel-default">
				<div>
					<h6 style="color: red"></h6>
				</div>
				<div class="panel-heading">
					<strong>${msg}</strong>
				</div>
			</div>
		</form>
	</div>
</body>
</html>