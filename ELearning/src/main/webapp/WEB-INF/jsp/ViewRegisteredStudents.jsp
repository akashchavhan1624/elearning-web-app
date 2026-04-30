<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@page isELIgnored="false"%>
<!DOCTYPE html>
<html lang="en">
<head>
<title>View Registered Students</title>

<link rel="icon" type="image/png" href="images/techhub.png" />
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1">

<link rel="stylesheet"
	href="https://maxcdn.bootstrapcdn.com/bootstrap/3.3.7/css/bootstrap.min.css">

<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.3.1/jquery.min.js"></script>
<script src="https://maxcdn.bootstrapcdn.com/bootstrap/3.3.7/js/bootstrap.min.js"></script>

</head>

<body>

<!-- Admin Header -->
<jsp:include page="AdminMaster.jsp"></jsp:include>

<div class="container">

<form method="get" action="ViewCourseWiseStudents">

<div class="panel panel-default">

<div class="panel-heading">
<strong>View Student Details</strong>
</div>

<div class="panel-body">

<!-- 🔥 STUDENT TABLE -->
<div class="table-responsive">

<table class="table table-bordered table-striped example1">

<thead>
<tr class="active">
    <th>Name</th>
    <th>Mobile No</th>
    <th>Email Id</th>
</tr>
</thead>

<tbody>

<!-- If no data -->
<c:if test="${empty userProfiles}">
    <tr>
        <td colspan="3" style="text-align:center;">No Students Found</td>
    </tr>
</c:if>

<!-- Data -->
<c:forEach var="userProfile" items="${userProfiles}">
    <tr>
        <td>${userProfile.name}</td>
        <td>${userProfile.mobileNo}</td>
        <td>${userProfile.emailId}</td>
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
});
</script>

</body>
</html>