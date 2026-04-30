<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>User Registration</title>

<link rel="stylesheet"
    href="https://maxcdn.bootstrapcdn.com/bootstrap/3.3.7/css/bootstrap.min.css">
<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.3.1/jquery.min.js"></script>
<script src="https://maxcdn.bootstrapcdn.com/bootstrap/3.3.7/js/bootstrap.min.js"></script>

<style>
body {
    background: #f4f6f9;
    font-family: 'Poppins', sans-serif;
}
.register-box {
    max-width: 700px;
    margin: 30px auto;
}
</style>

</head>
<body>

<!-- ✅ Bootstrap 3 Navbar -->
<nav class="navbar navbar-inverse navbar-fixed-top">
    <div class="container">
        <div class="navbar-header">
            <button type="button" class="navbar-toggle collapsed"
                    data-toggle="collapse" data-target="#navbarNav">
                <span class="icon-bar"></span>
                <span class="icon-bar"></span>
                <span class="icon-bar"></span>
            </button>
            <a class="navbar-brand" href="HomePage">E Learning</a>
        </div>

        <div class="collapse navbar-collapse" id="navbarNav">
            <ul class="nav navbar-nav navbar-right">
                <li><a href="HomePage">Home</a></li>
                <li><a href="About">About Us</a></li>
                <li><a href="RequestDemo">Request Demo</a></li>
                <li><a href="${pageContext.request.contextPath}/login">Login</a></li>
            </ul>
        </div>
    </div>
</nav>

<br><br><br>

<div class="container register-box">

    <form method="POST"
          action="${pageContext.request.contextPath}/SaveUser"  <%-- ✅ fixed --%>
          onsubmit="return validateForm();">

        <div class="panel panel-default">

            <div class="panel-heading">
                <strong>🎓 User Registration</strong>
            </div>

            <div class="panel-body">

                <%-- ✅ Show msg only when not empty --%>
                <c:if test="${not empty msg}">
                    <div class="alert ${msg.contains('Successfully') ? 'alert-success' : 'alert-danger'} text-center">
                        ${msg}
                    </div>
                </c:if>

                <!-- ROW 1 -->
                <div class="row">
                    <div class="col-lg-6 col-sm-6">
                        <div class="form-group">
                            <label>Name</label>
                            <input type="text" id="name" name="name"
                                   class="form-control"
                                   placeholder="Enter Name">
                        </div>
                    </div>
                    <div class="col-lg-6 col-sm-6">
                        <div class="form-group">
                            <label>Mobile No</label>
                            <input type="text" id="mobile" name="mobileNo"
                                   class="form-control"
                                   placeholder="Enter 10 digit Mobile No">
                        </div>
                    </div>
                </div>

                <!-- ROW 2 -->
                <div class="row">
                    <div class="col-lg-6 col-sm-6">
                        <div class="form-group">
                            <label>Email Id</label>
                            <input type="text" id="email" name="emailId"
                                   class="form-control"
                                   placeholder="Enter Email Id">
                        </div>
                    </div>
                    <div class="col-lg-6 col-sm-6">
                        <div class="form-group">
                            <label>Password</label>
                            <input type="password" id="password" name="password"
                                   class="form-control"
                                   placeholder="Enter Password (min 5 chars)">
                        </div>
                    </div>
                </div>

                <!-- BUTTONS -->
                <div class="row" style="margin-top:10px;">
                    <div class="col-lg-12 text-center">
                        <button type="submit"
                                class="btn btn-primary"
                                style="margin-right:10px;">
                            Submit
                        </button>
                        <button type="reset"
                                class="btn btn-default">
                            Reset
                        </button>
                    </div>
                </div>

                <br>

                <!-- LOGIN LINK -->
                <div class="text-center">
                    <a href="${pageContext.request.contextPath}/login">
                        Already have an account? Login here
                    </a>
                </div>

            </div>
        </div>

    </form>
</div>

<!-- FOOTER -->
<jsp:include page="PageFooter.jsp"/>

<!-- VALIDATION -->
<script>
function validateForm() {

    var name = document.getElementById("name").value.trim();
    var mobile = document.getElementById("mobile").value.trim();
    var email = document.getElementById("email").value.trim();
    var password = document.getElementById("password").value.trim();

    if (name === "") {
        alert("Name is required");
        return false;
    }

    if (!/^[0-9]{10}$/.test(mobile)) {
        alert("Enter valid 10 digit mobile number");
        return false;
    }

    var emailPattern = /^[^ ]+@[^ ]+\.[a-z]{2,3}$/;
    if (!email.match(emailPattern)) {
        alert("Enter valid email");
        return false;
    }

    if (password.length < 5) {
        alert("Password must be at least 5 characters");
        return false;
    }

    return true;
}
</script>

</body>
</html>