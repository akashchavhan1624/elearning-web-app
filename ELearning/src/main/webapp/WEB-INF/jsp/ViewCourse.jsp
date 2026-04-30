<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@page isELIgnored="false"%>

<!DOCTYPE html>
<html lang="en">
<head>
<title>View Course</title>

<link rel="stylesheet"
 href="https://maxcdn.bootstrapcdn.com/bootstrap/3.3.7/css/bootstrap.min.css">

</head>

<body>

<!-- ✅ FIXED -->
<jsp:include page="UserMenuMaster.jsp"/>

<div class="container">

<div class="panel panel-default">

<div class="panel-heading">
<strong>View Course Details</strong>
</div>

<div class="panel-body">

<table class="table table-bordered">

<tr>
<th>Name</th>
<th>Fees</th>
<th>Hour</th>
<th>Banner</th>
<th>Details</th>
</tr>

<!-- ✅ FIXED -->
<c:forEach var="course" items="${courseList}">

<tr>

<td>${course.name}</td>
<td>${course.fees}</td>
<td>${course.hour}</td>

<td>
<img style="height:90px;width:120px"
     src="images/course/banner/${course.path}"
     alt="course">
</td>

<td>
<a href="SpecificCourseDetail?courseId=${course.id}">
View Detail
</a>
</td>

</tr>

</c:forEach>

</table>

</div>
</div>
</div>

</body>
</html>