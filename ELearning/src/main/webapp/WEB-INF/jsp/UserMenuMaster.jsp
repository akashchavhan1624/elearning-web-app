<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<c:if test="${empty sessionScope.u_username}">
    <c:redirect url="/login"/>
</c:if>

<div class="wrapper" style="display:flex;">

    <!-- SIDEBAR -->
    <div style="width:220px;background:#2c3e50;color:white;height:100vh;">
        <h3 style="text-align:center;">
            <a href="${pageContext.request.contextPath}/UserDashboard"
               style="color:white;text-decoration:none;">E Learning</a>
        </h3>

        <a href="${pageContext.request.contextPath}/AllCourses"
           style="display:block;padding:10px;color:white;">All Courses</a>

        <a href="${pageContext.request.contextPath}/UserCourses"
           style="display:block;padding:10px;color:white;">My Courses</a>
    </div>

    <!-- CONTENT START -->
    <div style="flex:1;padding:20px;">

        <div style="display:flex;justify-content:space-between;">
            <span>Welcome, ${sessionScope.u_username}</span>

            <a href="${pageContext.request.contextPath}/logout"
               style="background:red;color:white;padding:5px 10px;text-decoration:none;">
               Logout
            </a>
        </div>

        <hr>