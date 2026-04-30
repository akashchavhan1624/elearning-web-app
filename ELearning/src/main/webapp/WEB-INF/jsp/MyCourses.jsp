<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>
<title>My Courses</title>
<link rel="stylesheet"
 href="https://maxcdn.bootstrapcdn.com/bootstrap/3.3.7/css/bootstrap.min.css">
</head>

<body>

<jsp:include page="UserMenuMaster.jsp"/>

<h3>My Courses</h3>

<table class="table table-bordered">

<tr>
<th>Name</th>
<th>Fees</th>
<th>Hour</th>
<th>Action</th>
</tr>

<c:forEach var="course" items="${courseList}">
<tr>
<td>${course.name}</td>
<td>${course.fees}</td>
<td>${course.hour}</td>

<td>
<a href="ViewMyCourse?courseId=${course.id}">View</a>
</td>
</tr>
</c:forEach>

</table>

</div>
</div>

</body>
</html>