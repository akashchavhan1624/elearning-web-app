<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@page isELIgnored="false"%>
<!DOCTYPE html>
<html lang="en">
<head>
<title>Update Practice Question</title>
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

		<form name="practice" method="POST"
			action="FinalUpadatePracticeQuestion">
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
									name="practiceTestId" readonly="readonly">
							</div>
						</div>
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<label for="Name">Practice Question Id</label> <input
									type='text' class="form-control"
									value='${practiceDao.getTopicId()}' name='topicId'
									readonly="readonly" />

							</div>
						</div>
					</div>

					<!--start-->
					<div class="row">
						<div class="col-lg-12 col-sm-12 col-sx-12">
							<div class="form-group">
								<label for="Name">Question</label>
								<textarea class="form-control" name="question">${practiceDao.getQuestion()}</textarea>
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
									name="option1">
							</div>
						</div>
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<label for="Name">Option 2</label> <input type="text"
									class="form-control" value="${practiceDao.getOption2()}"
									name="option2">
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
									name="option3">
							</div>
						</div>
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<label for="Name">Option 4</label> <input type="text"
									class="form-control" value="${practiceDao.getOption4()}"
									name="option4">
							</div>
						</div>
					</div>
					<!--end-->

					<!--start-->
					<div class="row">
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<label for="Name">Answer</label> <select name="answer"
									class="form-control">
									<option>Select Option</option>
									<option value="1"
										${practiceDao.getAnswer() == 1 ? 'selected' : ''}>Option
										1</option>
									<option value="2"
										${practiceDao.getAnswer() == 2 ? 'selected' : ''}>Option
										2</option>
									<option value="3"
										${practiceDao.getAnswer() == 3 ? 'selected' : ''}>Option
										3</option>
									<option value="4"
										${practiceDao.getAnswer() == 4 ? 'selected' : ''}>Option
										4</option>
								</select>
							</div>
						</div>
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<label for="Name">Practice Question Description Url</label> <input
									type="text" class="form-control"
									value="${practiceDao.getDescription()}" name="description" />
							</div>
						</div>
					</div>
					<!--end-->

					<div class="row">
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<label for="Name">Topic Name</label> <input type="text"
									class="form-control" value="${topicName}" name="topicName"
									disabled>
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