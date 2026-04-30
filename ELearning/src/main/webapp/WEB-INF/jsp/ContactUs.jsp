<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>
    <title>Contact Us - E Learning</title>

    <!-- Bootstrap 4 (upgrade from 3) -->
    <link rel="stylesheet"
        href="https://maxcdn.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">

    <style>
        body {
            background: #f5f6fa;
            font-family: 'Poppins', sans-serif;
        }

        .contact-container {
            margin-top: 100px;
        }

        .contact-box {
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

<!-- ✅ PUBLIC NAVBAR (NO ADMIN MENU) -->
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
                <a class="nav-link active"
                   href="${pageContext.request.contextPath}/contact">
                    Contact
                </a>
            </li>

        </ul>

    </div>

</nav>


<!-- MAIN CONTENT -->
<div class="container contact-container">

    <div class="row">

        <!-- LEFT SIDE -->
        <div class="col-md-6">
            <h2>Contact Us</h2>
            <p>We would love to hear from you!</p>

            <p><strong>📧 Email:</strong> elearning@gmail.com</p>
            <p><strong>📞 Phone:</strong> +91 9876543210</p>
            <p><strong>📍 Address:</strong> Mumbai, India</p>
        </div>

        <!-- FORM -->
        <div class="col-md-6">
            <div class="contact-box">

                <form action="sendContact" method="post">

                    <div class="form-group">
                        <label>Name</label>
                        <input type="text" name="name"
                               class="form-control" required>
                    </div>

                    <div class="form-group">
                        <label>Email</label>
                        <input type="email" name="email"
                               class="form-control" required>
                    </div>

                    <div class="form-group">
                        <label>Message</label>
                        <textarea name="message"
                                  class="form-control"
                                  rows="5" required></textarea>
                    </div>

                    <button type="submit"
                            class="btn btn-primary btn-block">
                        Send Message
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