<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html lang="en">
<head>
<title>New Course</title>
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
		<form name="enquiry" method="POST" action="SaveCourse"
			onsubmit="return confirm('Are you sure you want to Submit ?');"
			enctype="multipart/form-data">
			<div class="panel panel-default">
				<div>
					<h6 style="color: red">${msg}</h6>
				</div>

				<div class="panel-heading">
					<strong>Course Details</strong>
				</div>
				<div class="panel-body">
					<!--start-->
					<div class="row">
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<label for="Name">Course Name</label> <input type="text"
									class="form-control" placeholder="Enter Course Name"
									name="name" required="required">
							</div>
						</div>
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<label for="ExpectedDate">Course Fees</label> <input type="text"
									class="form-control" placeholder="Enter Course Fees"
									name="fees" required="required">
							</div>
						</div>
					</div>
					<!--end-->

					<div class="row">
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<label for="Age">Number of Hours</label> <input type="text"
									class="form-control" placeholder="Enter Course Hours"
									name="hour" required="required">
							</div>
						</div>
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<label for="Age">Pre Requisite</label> <input type="text"
									class="form-control"
									placeholder="Enter Pre Requisite for Course "
									name="preRequisite" required="required">
							</div>
						</div>
					</div>
					<!--end-->
					<div class="row">
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">

								<label for="Age">Upload Banner</label> <input type="file"
									class="form-control" placeholder="Select Banner Image"
									name="banner" required="required">
							</div>
						</div>
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<label for="paidDropDown">Course Type</label> <select
									name="type" class="form-control">
									<option>Select Course Type</option>
									<option>Paid</option>
									<option>Free</option>
								</select>
							</div>
						</div>
					</div>
					<div class="row">
						<div class="col-lg-12 col-sm-12 col-sx-12">
							<div class="form-group">
								<label for="Age">Course Objective</label>
								<textarea class="form-control"
									placeholder="Enter Course Objective" name="objective"
									required="required" rows='5' cols='50'></textarea>

							</div>
						</div>
					</div>

					<!-- third row-->
					<div class="row">
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<button type="submit" name="sub" class="btn btn-primary"
									style="margin-left: 50px;">Submit</button>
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