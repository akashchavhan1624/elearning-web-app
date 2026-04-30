<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@page isELIgnored="false"%>
<!DOCTYPE html>
<html lang="en">
<head>
<title>Update Assignment</title>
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
		<c:set var="assignmentDao" value="${assignmentDetail}" scope="page" />
		<form name="assignment" method="POST" action="FinalUpadateAssignment">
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
									name="assignmentId" readonly="readonly">
							</div>
						</div>
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<label for="Name">Topic Id</label> <input type='text'
									class="form-control" value='${assignmentDao.getTopicId()}'
									name='topicId' readonly="readonly" />
							</div>
						</div>
					</div>

					<div class="row">
						<div class="col-lg-12 col-sm-12 col-sx-12">
							<div class="form-group">
								<label for="Name">Question</label>
								<textarea class="form-control" name="question">${assignmentDao.getQuestion()}</textarea>
							</div>
						</div>
					</div>

					<div class="row">
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<label for="Name">Assignment Description Url</label> <input
									type="text" class="form-control"
									value="${assignmentDao.getDescription()}" name="description">
							</div>
						</div>
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<label for="ExpectedDate">Assignment Type</label> <select
									name="type" class="form-control" id="selectAsssignmentType">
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