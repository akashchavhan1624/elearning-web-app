<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html lang="en">
<head>
<title>Add Single Practice Question</title>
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
			action="SaveSinglePracticeQuestion"
			onsubmit="return confirm('Are you sure you want to Submit ?');">
			<div class="panel panel-default">
				<div>
					<h6 style="color: red">${msg}</h6>
				</div>
				<div class="panel-heading">
					<strong>Practice Question Details</strong>
				</div>
				<div class="panel-body">
					<!--start-->
					<div class="row">
						<div class="col-lg-12 col-sm-12 col-sx-12">
							<div class="form-group">
								<label for="Name">Practice Question</label>
								<textarea class="form-control"
									placeholder="Enter Practice Question" name="question"
									required="required"></textarea>
								<input type='hidden' name='topicId' value='${topicId}' />
							</div>
						</div>
					</div>
					<!--end-->

					<div class="row">
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<label for="Age">Option 1</label>
								<textarea class="form-control"
									placeholder="Enter the First Option" name="option1"
									required="required"></textarea>
							</div>
						</div>
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<label for="Age">Option 2</label>
								<textarea class="form-control"
									placeholder="Enter the Second Option" name="option2"
									required="required"></textarea>
							</div>
						</div>
					</div>

					<div class="row">
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<label for="Age">Option 3</label>
								<textarea class="form-control"
									placeholder="Enter the Third Option" name="option3"
									required="required"></textarea>
							</div>
						</div>
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<label for="Age">Option 4</label>
								<textarea class="form-control"
									placeholder="Enter the Fourth Option" name="option4"
									required="required"></textarea>
							</div>
						</div>
					</div>

					<div class="row">
						<div class="col-lg-12 col-sm-12 col-sx-12">
							<div class="form-group">
								<label for="Name">Practice Question Solution Description</label>
								<textarea class="form-control"
									placeholder="Enter Practice Question Solution Description"
									name="description" required="required"></textarea>
							</div>
						</div>
					</div>

					<div class="row">
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<label for="Age">Correct Answer</label> <select name="answer"
									class="form-control" required="required">
									<option value="0">Select Option</option>
									<option value="1">Option 1</option>
									<option value="2">Option 2</option>
									<option value="3">Option 3</option>
									<option value="4">Option 4</option>
								</select>
								<!-- <input type="number" class="form-control" name="answer"
									required="required"> -->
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