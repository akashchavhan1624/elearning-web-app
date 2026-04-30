<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">
<title>User Login</title>

<link rel="stylesheet"
    href="https://maxcdn.bootstrapcdn.com/bootstrap/3.3.7/css/bootstrap.min.css">
<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.3.1/jquery.min.js"></script>
<script src="https://maxcdn.bootstrapcdn.com/bootstrap/3.3.7/js/bootstrap.min.js"></script>

<style>
body {
    background: linear-gradient(to right, #0d6efd, #0a58ca);
    height: 100vh;
    display: flex;
    justify-content: center;
    align-items: center;
    font-family: 'Poppins', sans-serif;
}

.login-box {
    width: 400px;
    background: white;
    padding: 30px;
    border-radius: 10px;
    box-shadow: 0px 5px 20px rgba(0,0,0,0.3);
}
</style>

</head>

<body>

<%-- ✅ If already logged in, go straight to dashboard --%>
<c:if test="${not empty sessionScope.u_username}">
    <c:redirect url="/UserDashboard"/>
</c:if>

<div class="login-box">

    <h3 class="text-center" style="margin-bottom:20px;">
        🎓 E-Learning Login
    </h3>

    <%-- ✅ Error or success message --%>
    <c:if test="${not empty msg}">
        <div class="alert alert-danger text-center">
            ${msg}
        </div>
    </c:if>

    <form action="${pageContext.request.contextPath}/user_profile"
          method="post">

        <div class="form-group">
            <label>Email</label>
            <input type="text"
                   class="form-control"
                   name="u_user"
                   placeholder="Enter Email"
                   required>
        </div>

        <div class="form-group">
            <label>Password</label>
            <input type="password"
                   class="form-control"
                   name="u_pass"
                   placeholder="Enter Password"
                   required>
        </div>

        <button type="submit" class="btn btn-primary btn-block">
            Login
        </button>

        <br>

        <div class="text-center">
            <a href="${pageContext.request.contextPath}/newUser">
                New User? Register here
            </a>
        </div>

    </form>

</div>

</body>
</html>