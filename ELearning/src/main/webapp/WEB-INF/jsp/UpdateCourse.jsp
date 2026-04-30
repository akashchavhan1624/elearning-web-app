<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@page isELIgnored="false"%>
<!DOCTYPE html>
<html lang="en">
<head>
<title>Update Course</title>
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

		<form name="enquiry" method="POST" action="FinalUpdateCourse"
			enctype="multipart/form-data">

			<c:forEach var="courseDao" items="${courseList}">

				<%-- 		<div class="row">
					<div class="row vdivide">
						<div class="col-sm-8 text-right">
							<h5>
								<a href='UpdateEnquiry?courseId=${courseDao.getId()}'>Update
									Course</a>
							</h5>
						</div>
						<div class="col-sm-3 text-center">
							<h5>
								<a href='javascript:AlertIt(e=);'>Delete Profile</a>
							</h5>
						</div>
					</div>
				</div> --%>
				<div class="panel panel-default">

					<div class="panel-heading">
						<strong>Course Detail</strong>
					</div>
					<div class="panel-body">
						<div class="row">
							<div class="col-lg-6 col-sm-6 col-sx-6">
								<div class="form-group">
									<label for="Name">Id:</label> <input type="text"
										class="form-control" value="${courseDao.getId()}" name="id"
										readonly="readonly">
								</div>
							</div>
							<div class="col-lg-6 col-sm-6 col-sx-6">
								<div class="form-group">
									<label for="Name">Course Name:</label> <input type="text"
										class="form-control" value="${courseDao.getName()}"
										name="name">
								</div>
							</div>
						</div>
						<!--start-->
						<div class="row">
							<div class="col-lg-6 col-sm-6 col-sx-6">
								<div class="form-group">
									<label for="Name">Course Fees:</label> <input type="text"
										class="form-control" value="${courseDao.getFees()}"
										name="fees">
								</div>
							</div>
							<div class="col-lg-6 col-sm-6 col-sx-6">
								<div class="form-group">
									<label for="Age">Number of Hourse:</label> <input type="text"
										class="form-control" value="${courseDao.getHour()}"
										name="hour">
								</div>
							</div>
						</div>
						<!--end-->

						<div class="row">
							<div class="col-lg-6 col-sm-6 col-sx-6">
								<div class="form-group">
									<label for="Age">Course Pre Requisite:</label> <input
										type="text" class="form-control"
										value="${courseDao.getPreRequisite()}" name="preRequisite">
								</div>
							</div>
							<div class="col-lg-6 col-sm-6 col-sx-6">
								<div class="form-group">
									<label for="ExpectedDate">Course Type</label> <select
										name="type" class="form-control" id="selectAsssignmentType">
										<option>Select Course Type</option>
										<option ${courseDao.getType() == 'Paid' ? 'selected' : ''}>Paid</option>
										<option ${courseDao.getType() == 'Free' ? 'selected' : ''}>Free</option>
									</select>
								</div>
							</div>
						</div>
						<!--end-->

						<div class="row">
							<div class="col-lg-6 col-sm-6 col-sx-6">
								<div class="form-group">
									<%
										ServletContext context = session.getServletContext();
											String path = context.getRealPath("/");

											String cpath = path + "resources/techhubstyle/jsp/images/";
									%>
									<c:set var="filename" value="${courseDao.getPath()}"
										scope="session"></c:set>
									<label for="Age">Course Banner:</label><img
										class="img-responsive" style="height: 90px; width: 90px"
										src="images/course/banner/${courseDao.getPath()}" alt="Snow">
								</div>
							</div>
							<div class="col-lg-6 col-sm-6 col-sx-6">
								<div class="form-group">
									<label for="Age">Upload New Image:</label> <input type='file'
										class="form-control" name="banner"
										value='${courseDao.getPath()}' />
								</div>
							</div>
						</div>

						<div class="row">
							<div class="col-lg-12 col-sm-12 col-sx-12">
								<div class="form-group">
									<label for="Age">Course Objective:</label>
									<textarea class="form-control" name="objective">${courseDao.getObjective()}</textarea>
								</div>
							</div>
						</div>

						<!-- third row-->
						<div class="row">
							<div class="col-lg-6 col-sm-6 col-sx-6">
								<div class="form-group">
									<button type="submit" name="sub" class="btn btn-primary"
										style="margin-left: 50px;">Update Course Detail</button>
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
