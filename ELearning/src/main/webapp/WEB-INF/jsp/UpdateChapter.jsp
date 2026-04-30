<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@page isELIgnored="false"%>
<!DOCTYPE html>
<html lang="en">
<head>
<title>Update Chapter</title>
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

		<form name="enquiry" method="POST" action="FinalUpdateChapter">
			<c:forEach var="chapterDao" items="${singleChapter}">
				<div class="panel panel-default">
					<div class="panel-heading">
						<strong>Chapter Detail</strong>
					</div>
					<div class="panel-body">
						<div class="row">
							<div class="col-lg-6 col-sm-6 col-sx-6">
								<div class="form-group">
									<label for="Name">Chapter Id</label> <input type="text"
										class="form-control" value="${chapterDao.getChapterId()}"
										name="id" readonly="readonly">
								</div>
							</div>
							<div class="col-lg-6 col-sm-6 col-sx-6">
								<div class="form-group">
									<label for="Name">Chapter Name</label> <input type="text"
										class="form-control" value="${chapterDao.getChapterName()}"
										name="name">
								</div>
							</div>
						</div>
						<!-- third row-->
						<div class="row">
							<div class="col-lg-6 col-sm-6 col-sx-6">
								<div class="form-group">
									<button type="submit" name="sub" class="btn btn-primary"
										style="margin-left: 50px;">Update Chapter Detail</button>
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
			</c:forEach>
		</form>
	</div>
</body>
</html>
