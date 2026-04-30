<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="f" uri="http://java.sun.com/jsp/jstl/fmt"%>
<%@page isELIgnored="false"%>
<!DOCTYPE html>
<html lang="en">
<head>
<title>View Interview Question</title>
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
	$(document)
			.ready(
					function() {
						$("#CourseId")
								.change(
										function() {
											var CourseName = $("#CourseId")
													.val();

											$
													.ajax({

														type : 'GET',
														url : '/ELearning/FetchChapterCourseWiseList?cname='
																+ CourseName,
														success : function(
																result) {
															$("#ChapterId")
																	.html(
																			result);

														}
													});
										});

						$("#ChapterId")
								.change(
										function() {
											var ChapterName = $("#ChapterId")
													.val();
											//alert(ChapterName);
											$
													.ajax({

														type : 'GET',
														url : '/ELearning/FetchChapterWiseTopicListForInterviewQuestionView?cname='
																+ ChapterName,
														success : function(
																result) {
															$("#Grid").html(
																	result);

															$(".example1")
																	.DataTable();
															$('#example2')
																	.DataTable(
																			{
																				"paging" : true,
																				"lengthChange" : false,
																				"searching" : false,
																				"ordering" : true,
																				"info" : true,
																				"autoWidth" : false
																			});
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
					<strong>View Interview Question Details</strong>
				</div>
				<div class="panel-body">
					<div class="row">
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<label for="Gym">Course</label> <select
									class="form-control select2" name="chapterName" id="CourseId"
									style="width: 100%;">
									<option value="" selected disabled>Select Course</option>
									<c:forEach var="courseName" items="${courseList}">
										<option value="${courseName.getName()}">${courseName.getName()}</option>
									</c:forEach>
								</select>
							</div>
						</div>
						<div class="col-lg-6 col-sm-6 col-sx-6">
							<div class="form-group">
								<label for="Gym">Chapter</label> <select
									class="form-control select2" name="chapterName" id="ChapterId"
									style="width: 100%;">
									<option value="abc" selected disabled>Select Chapter</option>

								</select>
							</div>
						</div>
					</div>

					<div class="table-responsive" id="Grid"></div>
				</div>
			</div>
		</form>
	</div>
	<script src="plugins/datatables/jquery.dataTables.min.js"></script>
	<script src="plugins/datatables/dataTables.bootstrap.min.js"></script>
</body>
</html>