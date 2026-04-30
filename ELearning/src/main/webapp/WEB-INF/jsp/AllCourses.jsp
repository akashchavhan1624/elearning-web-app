<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<title>All Courses</title>
<link rel="stylesheet"
 href="https://maxcdn.bootstrapcdn.com/bootstrap/3.3.7/css/bootstrap.min.css">
</head>

<body>

<jsp:include page="UserMenuMaster.jsp"/>

<h3>All Courses</h3>

<table class="table table-bordered">

<tr>
<th>Name</th>
<th>Fees</th>
<th>Hour</th>
<th>Buy</th>
</tr>

<c:forEach var="course" items="${courseList}">
<tr>
<td>${course.name}</td>
<td>${course.fees}</td>
<td>${course.hour}</td>

<td>
<a href="BuyCourse?courseId=${course.id}">Buy</a>
</td>
</tr>
</c:forEach>

</table>

</div> <!-- close content -->
</div> <!-- close wrapper -->

</body>
</html>