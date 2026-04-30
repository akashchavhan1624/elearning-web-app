<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">
<title>User Dashboard</title>

<link rel="stylesheet"
    href="https://maxcdn.bootstrapcdn.com/bootstrap/3.3.7/css/bootstrap.min.css">

</head>

<body>

<!-- NAVBAR / SIDEBAR -->
<jsp:include page="UserMenuMaster.jsp" />

    <!-- PAGE CONTENT -->
    <div class="container" style="margin-top:30px;">

        <!-- WELCOME -->
        <div class="jumbotron text-center">
            <h2>Welcome to E-Learning Dashboard</h2>
            <h4>Hello, ${sessionScope.u_username} 👋</h4>
        </div>

        <!-- ACTION CARDS -->
        <div class="row text-center">

            <div class="col-md-4">
                <div class="panel panel-primary">
                    <div class="panel-heading">All Courses</div>
                    <div class="panel-body">
                        <p>Browse all available courses</p>
                        <a href="${pageContext.request.contextPath}/AllCourses"
                           class="btn btn-primary">View Courses</a>
                    </div>
                </div>
            </div>

            <div class="col-md-4">
                <div class="panel panel-success">
                    <div class="panel-heading">My Courses</div>
                    <div class="panel-body">
                        <p>View your purchased courses</p>
                        <a href="${pageContext.request.contextPath}/UserCourses"
                           class="btn btn-success">My Courses</a>
                    </div>
                </div>
            </div>

            <div class="col-md-4">
                <div class="panel panel-danger">
                    <div class="panel-heading">Logout</div>
                    <div class="panel-body">
                        <p>Logout from system</p>
                        <a href="${pageContext.request.contextPath}/logout"
                           class="btn btn-danger">Logout</a>
                    </div>
                </div>
            </div>

        </div>

    </div>

    </div> <!-- closes #content -->
</div>     <!-- closes .wrapper -->

<script src="https://code.jquery.com/jquery-1.12.0.min.js"></script>
<script src="https://maxcdn.bootstrapcdn.com/bootstrap/3.3.7/js/bootstrap.min.js"></script>
<script>
$(document).ready(function() {
    $('#sidebarCollapse').on('click', function() {
        $('#sidebar').toggleClass('active');
    });
});
</script>

</body>
</html>