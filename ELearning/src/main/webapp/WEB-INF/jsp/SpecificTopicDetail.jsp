<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@page isELIgnored="false"%>
<!DOCTYPE html>
<html lang="en">
<head>
<title>Specific Topic Details</title>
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

		<form name="enquiry" method="POST" action="">
			<c:forEach var="topicModel" items="${singleTopic}">

				<div class="row">
					<div class="row vdivide">
						<div class="col-sm-9 text-right">
							<h5>
								<a href='UpdateTopic?topicId=${topicModel.getTopicId()}'>Update
									Topic</a>
							</h5>
						</div>
						<div class="col-sm-3 text-left">
							<h5>
								<a href='DeleteTopic?topicId=${topicModel.getTopicId()}'>Delete
									Topic</a>
							</h5>
						</div>
					</div>
				</div>
				<div class="panel panel-default">
					<div class="panel-heading">
						<strong>Topic Detail</strong>
					</div>
					<div class="panel-body">
						<div class="row">
							<div class="col-lg-6 col-sm-6 col-sx-6">
								<div class="form-group">
									<label for="Name">Topic Id</label> <input type="text"
										class="form-control" value="${topicModel.getTopicId()}"
										name="topicId" disabled>
								</div>
							</div>
							<div class="col-lg-6 col-sm-6 col-sx-6">
								<div class="form-group">
									<label for="Name">Topic Name</label> <input type="text"
										class="form-control" value="${topicModel.getTopicName()}"
										name="topicName" disabled>
								</div>
							</div>
						</div>
						<!--start-->
						<div class="row">
							<div class="col-lg-12 col-sm-12 col-sx-12">
								<div class="form-group">
									<label for="Name">Topic Title</label> <input type="text"
										class="form-control" value="${topicModel.getTitle()}"
										name="title" disabled>
								</div>
							</div>
						</div>
						<!--end-->

						<div class="row">
							<div class="col-lg-12 col-sm-12 col-sx-12">
								<div class="form-group">
									<label for="Age">Topic Description</label>
									<textarea class="form-control" name="description" disabled>${topicModel.getDescription()}</textarea>
								</div>
							</div>
						</div>

						<div class="row">
							<div class="col-lg-12 col-sm-12 col-sx-12">
								<div class="form-group">
									<label for="Age">Video Lecture Url</label>
									<textarea class="form-control" name="url" disabled>${topicModel.getUrl()}</textarea>
								</div>
							</div>
						</div>
					</div>
				</div>
			</c:forEach>
		</form>
	</div>
</body>
</html>