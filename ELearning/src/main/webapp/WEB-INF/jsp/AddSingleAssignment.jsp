<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html lang="en">
<head>
<title>Add Single Assignment</title>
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
		<form name="assignment" method="POST" action="SaveAssignment"
			onsubmit="return confirm('Are you sure you want to Submit ?');">
			<div class="panel panel-default">
				<div>
					<h6 style="color: red">${msg}</h6>
				</div>
				<div class="panel-heading">
					<strong>Assignment Details</strong>
				</div>
				<div class="panel-body">
					<!--start-->
					<div class="row">
						<div class="col-lg-12 col-sm-12 col-sx-12">
							<div class="form-group">
								<label for="Name">Assignment Question</label>
								<textarea class="form-control"
									placeholder="Enter Assignment Question" name="question"
									required="required"></textarea>
								<input type='hidden' name='topicId' value='${topicId}' />
							</div>
						</div>
					</div>
					<!--end-->

					<div class="row">
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<label for="ExpectedDate">Assignment Type</label> <select
									name="type" class="form-control">
									<option>Select Assignment Type</option>
									<option>Solved</option>
									<option>Practice</option>
								</select>
							</div>
						</div>

						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<label for="Age">Assignment Description Url</label> <input
									type="text" class="form-control"
									placeholder="Enter Assignment Description Url"
									name="description" required="required">
							</div>
						</div>
					</div>

					<!-- third row-->
					<div class="row">
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<button type="submit" name="sub" class="btn btn-primary"
									style="margin-left: 50px;">Add New Assignment</button>
							</div>
						</div>
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<button type="Reset" name="reset" class="btn btn-primary"
									style="margin-left: 50px;">Reset</button>
							</div>
						</div>
					</div>
				</div>
			</div>
		</form>
	</div>
</body>
</html>