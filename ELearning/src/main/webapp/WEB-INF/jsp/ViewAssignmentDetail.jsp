<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@page isELIgnored="false"%>
<%@page import="org.elearning.admin.model.CourseModel"%>
<!DOCTYPE html>
<html lang="en">
<head>
<title>View Assignment</title>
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
	<div class="container">
		<form name="enquiry" method="POST" action="">
			<div class="panel panel-default">
				<div class="panel-heading">
					<strong>View Assignment Details</strong>
				</div>
				<div class="panel-body">
					<div class="table-responsive">
						<table class="table table-bordered table-striped example1"
							id="Grid">
							<thead>
								<tr class="active">
									<th>Question</th>
									<th>Description Link</th>
									<th>Assignment Type</th>
									<th>View More Detail</th>
								</tr>
							</thead>
							<tbody>
								<%
								ServletContext context = session.getServletContext();
								String path = context.getRealPath("/");
								String cpath = path + "resources/techhubstyle/jsp/images/";
								%>
								<c:forEach var="assignmentDao" items="${listAssignment}">

									<tr>
										<td>${assignmentDao.getQuestion()}</td>
										<td>${assignmentDao.getDescription()}</td>
										<td>${assignmentDao.getType()}</td>
										<td><a
											href='SpecificAssignmentDetail?assignmentId=${assignmentDao.getAssignmentId()}&topicId=${assignmentDao.getTopicId()}'>View
												More Detail</a></td>
									</tr>

								</c:forEach>
							</tbody>
						</table>
					</div>
				</div>
			</div>
		</form>
		<%-- <nav aria-label="Page navigation example">
			<c:forEach var="listEnq" begin="1" end="${allrecordlist}" step="1">
				<!--  	<a href="view?pageid=${listEnq}">${listEnq}</a> &nbsp;&nbsp; -->
				<ul class="pagination justify-content-center">
					<li class="page-item"><a class="page-link"
						href="ViewEnquiry?pageid=${listEnq}">${listEnq}</a></li>
				</ul>
			</c:forEach>
		</nav> --%>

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