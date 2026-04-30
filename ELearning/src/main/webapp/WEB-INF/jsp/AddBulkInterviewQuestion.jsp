<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@page isELIgnored="false"%>
<!DOCTYPE html>
<html lang="en">
<head>
<title>Add Bulk Interview Question</title>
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
		<form method="post" action="SaveBulkInterviewQuestion"
			enctype="multipart/form-data"
			onsubmit="return confirm('Are you sure you want to Submit ?');">
			<div class="panel panel-default">
				<div>
					<h6 style="color: red">${msg}</h6>
				</div>
				<div class="panel-heading">
					<strong>Interview Question Details</strong>
				</div>
				<div class="panel-body">
					<div class="row">
						<!-- half row ended-->
						<div class="col-lg-12 col-sm-12 col-sx-12">
							<div class="form-group">

								<label for="Age">Upload Interview Question List</label> <input
									type="file" class="form-control" placeholder="Upload CSV File"
									name="interviewFile"> <input type='hidden'
									name='topicId' value='${topicId}' />
							</div>
						</div>
					</div>
					<div class="row">
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<button type="submit" name="sub" class="btn btn-primary"
									style="margin-left: 50px;">Submit</button>
							</div>
						</div>
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<label for="Age">${filesuccess}</label>
							</div>
						</div>
					</div>
				</div>
			</div>
		</form>
	</div>
</body>
</html>