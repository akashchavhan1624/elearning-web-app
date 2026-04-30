<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@page isELIgnored="false"%>
<!DOCTYPE html>
<html lang="en">
<head>
<title>Specific Assignment Details</title>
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
		<c:set var="assignmentDao" value="${assignmentDetail}" scope="page" />
		${msg}
		<form name="enquiry" method="POST" action="">
			<div class="row">
				<div class="row vdivide">
					<div class="col-sm-9 text-right">
						<h5>
							<a
								href='UpdateAssignment?assignmentId=${assignmentDao.getAssignmentId()}&topicId=${assignmentDao.getTopicId()}'>Update
								Assignment</a>
						</h5>
					</div>
					<div class="col-sm-3 text-left">
						<h5>
							<a
								href='DeleteAssignment?assignmentId=${assignmentDao.getAssignmentId()}'>Delete
								Assignment</a>
						</h5>
					</div>
				</div>
			</div>

			<div class="panel panel-default">
				<div class="panel-heading">
					<strong>Assignment Detail</strong>
				</div>
				<div class="panel-body">
					<div class="row">
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<label for="Name">Assignment Id</label> <input type="text"
									class="form-control" value="${assignmentDao.getAssignmentId()}"
									name="assignmentId" disabled>
							</div>
						</div>
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<label for="Name">Topic Id</label> <input type='text'
									class="form-control" value='${assignmentDao.getTopicId()}'
									name='topicId' disabled />
							</div>
						</div>
					</div>

					<div class="row">
						<div class="col-lg-12 col-sm-12 col-sx-12">
							<div class="form-group">
								<label for="Name">Question</label>
								<textarea class="form-control" name="question" disabled>${assignmentDao.getQuestion()}</textarea>
							</div>
						</div>
					</div>

					<div class="row">
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<label for="Name">Assignment Description Url</label> <input
									type="text" class="form-control"
									value="${assignmentDao.getDescription()}" name="description"
									disabled>
							</div>
						</div>
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<label for="ExpectedDate">Assignment Type</label> <select
									name="type" class="form-control" id="selectAsssignmentType"
									disabled>
									<option>Select Assignment Type</option>
									<option
										${assignmentDao.getType() == 'Solved' ? 'selected' : ''}>Solved</option>
									<option
										${assignmentDao.getType() == 'Practice' ? 'selected' : ''}>Practice</option>
								</select>
							</div>
						</div>
					</div>

					<div class="row">
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<label for="Age">Topic Name</label> <input type=text
									value="${topicName}" class="form-control" name="topicName"
									disabled />
							</div>
						</div>
					</div>
				</div>
			</div>
		</form>
	</div>
</body>
</html>