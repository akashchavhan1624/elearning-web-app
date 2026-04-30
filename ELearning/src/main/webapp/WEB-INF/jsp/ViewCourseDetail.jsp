<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@page isELIgnored="false"%>
<%@page import="org.elearning.admin.model.CourseModel"%>
<!DOCTYPE html>
<html lang="en">
<head>
<title>View Course Details</title>
<link rel="icon" type="image/png" href="images/techhub.png" />
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<link rel="stylesheet"
	href="https://maxcdn.bootstrapcdn.com/bootstrap/3.3.7/css/bootstrap.min.css">
<script
	src="https://ajax.googleapis.com/ajax/libs/jquery/3.3.1/jquery.min.js"></script>
<script
	src="https://maxcdn.bootstrapcdn.com/bootstrap/3.3.7/js/bootstrap.min.js"></script>
<script>
	$(document).ready(function() {
		$("#search").keyup(function() {
			var searchVal = $("#search").val();
			$.ajax({
				type : 'GET',
				url : '/ELearning/SearchEnquiry?searchVal=' + searchVal,
				success : function(result) {

					$("#Grid").html(result);
				}
			});
		});
	});
</script>
</head>
<body>
	<jsp:include page="AdminMaster.jsp"></jsp:include>
	<c:set var="listEnq" scope="session" value="${listforpage}" />
	<div class="container">
		<form name="enquiry" method="POST" action="">
			<div class="panel panel-default">
				<div class="panel-heading">
					<strong>View Course Details</strong>
				</div>
				<div class="panel-body">

					<div class="table-responsive">
						<table class="table table-bordered table-striped example1"
							id="Grid">
							<thead>
								<tr class="active">
									<th>Chapter Number</th>
									<th>Chapter Name</th>
									<th>View Chapter Detail</th>
								</tr>
							</thead>
							<tbody>
								<%
								int count = 0;
								%>
								<c:forEach var="chapterDao" items="${chapterList}">
									<tr>
										<td><%=++count%></td>
										<td>${chapterDao.getCourseName()}</td>
										<td class="color"><a
											href='EnquiryDetails?e=${chapterDao.getChapterId()}'>View
												Syllabus</a></td>
									</tr>
								</c:forEach>
							</tbody>
						</table>
					</div>
				</div>
			</div>
		</form>
	</div>
	<script src="plugins/datatables/jquery.dataTables.min.js"></script>
	<script src="plugins/datatables/dataTables.bootstrap.min.js"></script>
	<script>
		$(function() {
			$(".example1").DataTable();
			$('#example2').DataTable({
				"paging" : true,
				"lengthChange" : false,
				"searching" : false,
				"ordering" : true,
				"info" : true,
				"autoWidth" : false
			});
		});
	</script>
</body>
</html>