<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@page isELIgnored="false"%>
<!DOCTYPE html>
<html lang="en">
<head>
<title>Update Faculty Profile</title>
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

		<form name="enquiry" method="POST" action="FinalUpdateFacultyProfile"
			enctype="multipart/form-data">

			<div class="panel panel-default">

				<div class="panel-heading">
					<strong>Faculty Profile Detail</strong>
				</div>
				<div class="panel-body">
					<div class="row">
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<label for="Name">Faculty Id : </label> <input type="text"
									class="form-control" value="${facultyProfile.getFacultyId()}"
									name="facultyId" readonly="readonly">
							</div>
						</div>
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<label for="Name">Faculty Name : </label> <input type="text"
									class="form-control" value="${facultyProfile.getFacultyName()}"
									name="facultyName">
							</div>
						</div>
					</div>
					<div class="row">
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<%
									ServletContext context = session.getServletContext();
									String path = context.getRealPath("/");

									String cpath = path + "resources/images/faculty/profile/";
								%>
								<c:set var="filename" value="${facultyProfile.getPhotoPath()}"
									scope="session"></c:set>
								<label for="Age">Faculty Photo : </label><img
									class="img-responsive" style="height: 90px; width: 90px"
									src="images/faculty/profile/${facultyProfile.getPhotoPath()}"
									alt="Snow">
							</div>
						</div>
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<label for="Age">Upload New Photo : </label> <input type='file'
									class="form-control" name="profilePhoto"
									value='${facultyProfile.getPhotoPath()}' />
							</div>
						</div>
					</div>
					<div class="row">
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<label for="Name">Faculty Designation : </label> <input
									type="text" class="form-control"
									value="${facultyProfile.getDesignation()}" name="designation">
							</div>
						</div>
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<label for="Name">Faculty Qualification : </label> <input
									type="text" class="form-control"
									value="${facultyProfile.getQualification()}"
									name="qualification">
							</div>
						</div>
					</div>
					<div class="row">
						<div class="col-lg-12 col-sm-12 col-sx-12">
							<div class="form-group">
								<label for="Age">Skill Set : </label>
								<textarea class="form-control" name="skillset">${facultyProfile.getSkillset()}</textarea>
							</div>
						</div>
					</div>

					<div class="row">
						<div class="col-lg-12 col-sm-12 col-sx-12">
							<div class="form-group">
								<label for="Age">Experience : </label>
								<textarea class="form-control" name="experience">${facultyProfile.getExperience()}</textarea>
							</div>
						</div>
					</div>

					<!-- third row-->
					<div class="row">
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<button type="submit" name="sub" class="btn btn-primary"
									style="margin-left: 50px;">Update Faculty Detail</button>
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