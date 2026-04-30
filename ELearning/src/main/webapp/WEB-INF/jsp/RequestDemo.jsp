<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>
    <title>Request Demo - E Learning</title>

    <!-- Bootstrap -->
    <link rel="stylesheet"
        href="https://maxcdn.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">

    <style>
        body {
            background: #f5f6fa;
        }

        .demo-container {
            margin-top: 100px;
        }

        .demo-box {
            padding: 30px;
            background: #fff;
            border-radius: 10px;
            box-shadow: 0 4px 15px rgba(0,0,0,0.1);
        }

        .navbar {
            background: #000;
        }

        .navbar a {
            color: #fff !important;
        }

        .navbar a:hover {
            color: #ffc107 !important;
        }
    </style>
</head>

<body>

<!-- ✅ PUBLIC NAVBAR (NOT ADMIN) -->
<nav class="navbar navbar-expand-lg fixed-top">

    <div class="container">

        <a class="navbar-brand text-warning"
           href="${pageContext.request.contextPath}/">
            E Learning
        </a>

        <ul class="navbar-nav ml-auto">

            <li class="nav-item">
                <a class="nav-link"
                   href="${pageContext.request.contextPath}/">
                    Home
                </a>
            </li>

            <li class="nav-item">
                <a class="nav-link"
                   href="${pageContext.request.contextPath}/about_us">
                    About
                </a>
            </li>

            <li class="nav-item">
                <a class="nav-link"
                   href="${pageContext.request.contextPath}/contact">
                    Contact
                </a>
            </li>

        </ul>

    </div>

</nav>


<!-- MAIN CONTENT -->
<div class="container demo-container">

    <div class="row">

        <!-- LEFT SIDE -->
        <div class="col-md-6">
            <h2>Request a Demo</h2>
            <p>Fill the form and we will schedule a demo session for you.</p>

            <ul>
                <li>✔ Live session with expert</li>
                <li>✔ Course overview</li>
                <li>✔ Doubt clearing</li>
            </ul>
        </div>

        <!-- FORM -->
        <div class="col-md-6">
            <div class="demo-box">

                <form action="submitDemo" method="post">

                    <div class="form-group">
                        <label>Name</label>
                        <input type="text" name="name" class="form-control" required>
                    </div>

                    <div class="form-group">
                        <label>Email</label>
                        <input type="email" name="email" class="form-control" required>
                    </div>

                    <div class="form-group">
                        <label>Mobile</label>
                        <input type="text" name="mobile" class="form-control" required>
                    </div>

                    <div class="form-group">
                        <label>Select Course</label>
                        <select name="course" class="form-control">
                            <option>Java</option>
                            <option>Spring Boot</option>
                            <option>Frontend</option>
                        </select>
                    </div>

                    <button type="submit" class="btn btn-success btn-block">
                        Request Demo
                    </button>

                </form>

            </div>
        </div>

    </div>

</div>

<!-- FOOTER -->
<jsp:include page="PageFooter.jsp"/>

<!-- JS -->
<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.5.1/jquery.min.js"></script>
<script src="https://maxcdn.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.min.js"></script>

</body>
</html>