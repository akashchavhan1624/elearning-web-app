<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@page isELIgnored="false"%>
<!DOCTYPE html>
<html lang="en">
<head>
<title>Specific Practice Question</title>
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
<script type="text/javascript">
	function AlertIt(e) {
		var answer = confirm("Warning...!  Are You Confirm To Delete This Record..?")
		if (answer)
			window.location = "DeleteEnquiry?e=" + e;
	}
</script>
</head>
<body>
	<jsp:include page="AdminMaster.jsp"></jsp:include>
	<div class="container">
		<c:set var="practiceDao" value="${practiceDetail}" scope="page" />
		${msg}
		<form name="enquiry" method="POST" action="">
			<div class="row">
				<div class="row vdivide">
					<div class="col-sm-9 text-right">
						<h5>
							<a
								href='UpdatePracticeQuestion?practiceId=${practiceDao.getPracticeTestId()}&topicId=${practiceDao.getTopicId()}'>Update
								Practice Question</a>
						</h5>
					</div>
					<div class="col-sm-3 text-left">
						<h5>
							<a
								href='DeletePracticeQuestion?practiceId=${practiceDao.getPracticeTestId()}'>Delete
								Practice Question</a>
						</h5>
					</div>
				</div>
			</div>
			<div class="panel panel-default">
				<div class="panel-heading">
					<strong>Practice Question Detail</strong>
				</div>
				<div class="panel-body">
					<div class="row">
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<label for="Name">Practice Question Id</label> <input
									type="text" class="form-control"
									value="${practiceDao.getPracticeTestId()}"
									name="practiceTestId" disabled>
							</div>
						</div>
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<label for="Name">Practice Question Id</label> <input
									type='text' class="form-control"
									value='${practiceDao.getTopicId()}' name='topicId' disabled />

							</div>
						</div>
					</div>

					<!--start-->
					<div class="row">
						<div class="col-lg-12 col-sm-12 col-sx-12">
							<div class="form-group">
								<label for="Name">Question</label>
								<textarea class="form-control" name="question" disabled>${practiceDao.getQuestion()}</textarea>
							</div>
						</div>
					</div>
					<!--end-->

					<!--start-->
					<div class="row">
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<label for="Name">Option 1</label> <input type="text"
									class="form-control" value="${practiceDao.getOption1()}"
									name="option1" disabled>
							</div>
						</div>
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<label for="Name">Option 2</label> <input type="text"
									class="form-control" value="${practiceDao.getOption2()}"
									name="option2" disabled>
							</div>
						</div>
					</div>
					<!--end-->

					<!--start-->
					<div class="row">
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<label for="Name">Option 3</label> <input type="text"
									class="form-control" value="${practiceDao.getOption3()}"
									name="option3" disabled>
							</div>
						</div>
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<label for="Name">Option 4</label> <input type="text"
									class="form-control" value="${practiceDao.getOption4()}"
									name="option4" disabled>
							</div>
						</div>
					</div>
					<!--end-->

					<!--start-->
					<div class="row">
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<label for="Name">Answer</label> <input type="text"
									class="form-control" value="${practiceDao.getAnswer()}"
									name="answer" disabled>
							</div>
						</div>
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<label for="Name">Practice Question Description:</label> <input
									type="text" class="form-control"
									value="${practiceDao.getDescription()}" name="description"
									disabled>
							</div>
						</div>
					</div>
					<!--end-->

					<div class="row">
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<label for="Name">Topic Name :</label> <input type="text"
									class="form-control" value="${topicName}" name="topicName"
									disabled>
							</div>
						</div>
					</div>
				</div>
			</div>
		</form>
	</div>
</body>
</html>