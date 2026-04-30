<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@page isELIgnored="false"%>
<!DOCTYPE html>
<html lang="en">
<head>
<title>View Course Wise Students</title>
<link rel="icon" type="image/png" href="images/techhub.png" />
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1">

<link rel="stylesheet"
	href="https://maxcdn.bootstrapcdn.com/bootstrap/3.3.7/css/bootstrap.min.css">

<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.3.1/jquery.min.js"></script>
<script src="https://maxcdn.bootstrapcdn.com/bootstrap/3.3.7/js/bootstrap.min.js"></script>

</head>

<body>

	<!-- Admin Layout -->
	<jsp:include page="AdminMaster.jsp"></jsp:include>

	<div class="container">

		<form method="get" action="ViewCourseWiseStudents">

			<div class="panel panel-default">

				<div class="panel-heading">
					<strong>View Student Details</strong>
				</div>

				<div class="panel-body">

					<!-- DROPDOWN -->
					<div class="row">
						<div class="col-lg-6">

							<label>Select Course</label>

							<select name="courseId"
								class="form-control"
								onchange="this.form.submit()">

								<option value="">Select Course</option>

						<c:forEach var="course" items="${courseList}">
    						<option value="${course.id}"
        						${course.id == param.courseId ? 'selected' : ''}>
        							${course.name}
    						</option>
						</c:forEach>

							</select>

						</div>
					</div>

					<br>

					<!-- STUDENT TABLE -->
					<div class="table-responsive">

						<table class="table table-bordered table-striped">

							<thead>
								<tr class="active">
									<th>Name</th>
									<th>Mobile No</th>
									<th>Email</th>
								</tr>
							</thead>

							<tbody>

								<c:if test="${empty userProfiles}">
									<tr>
										<td colspan="3" align="center">No Students Found</td>
									</tr>
								</c:if>

								<c:forEach var="user" items="${userProfiles}">
									<tr>
										<td>${user.name}</td>
										<td>${user.mobileNo}</td>
										<td>${user.emailId}</td>
									</tr>
								</c:forEach>

							</tbody>

						</table>

					</div>

				</div>
			</div>

		</form>

	</div>

</body>
</html>