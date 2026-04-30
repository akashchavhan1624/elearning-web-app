<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@page isELIgnored="false"%>

<!DOCTYPE html>
<html lang="en">
<head>

<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>E Learning</title>

<!-- Bootstrap -->
<link rel="stylesheet"
href="https://maxcdn.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">

<!-- Google Font -->
<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;700&display=swap"
rel="stylesheet">

<style>

body {
    font-family: 'Poppins', sans-serif;
}

/* NAVBAR */
.navbar {
    background: #000 !important;
}
.navbar .nav-link {
    color: #fff !important;
}
.navbar .nav-link:hover {
    color: #ffc107 !important;
}

/* HERO SECTION */
.hero {
    height: 100vh;
    background: linear-gradient(rgba(0,0,0,0.6), rgba(0,0,0,0.6)),
                url('https://images.unsplash.com/photo-1522202176988-66273c2fd55f')
                no-repeat center center/cover;

    display: flex;
    align-items: center;
    justify-content: center;
    text-align: center;
    color: white;
}

.hero h1 {
    font-size: 55px;
    font-weight: bold;
}

.hero span {
    color: #ffc107;
}

.hero .btn {
    margin: 10px;
    padding: 10px 25px;
    font-size: 18px;
}

/* COURSE CARDS */
.home_course_card {
    background: #fff;
    border-radius: 10px;
    overflow: hidden;
    box-shadow: 0 4px 15px rgba(0,0,0,0.1);
    transition: 0.3s;
    margin-bottom: 25px;
}

.home_course_card:hover {
    transform: translateY(-5px);
}

.home_course_card img {
    width: 100%;
    height: 180px;
    object-fit: cover;
}

.card_course_heading {
    padding: 10px;
    font-weight: bold;
}

.card_course_desc {
    padding: 0 10px;
    color: #555;
}

.card_course_footer {
    padding: 10px;
}

.card_course_footer a {
    color: #007bff;
    font-weight: 500;
}

</style>

</head>

<body>

<!-- ================= NAVBAR ================= -->
<nav class="navbar navbar-expand-lg navbar-dark fixed-top shadow">

    <div class="container">

        <a class="navbar-brand text-warning font-weight-bold"
           href="${pageContext.request.contextPath}/">
            E Learning
        </a>

        <button class="navbar-toggler" type="button"
                data-toggle="collapse"
                data-target="#navbarNav">
            <span class="navbar-toggler-icon"></span>
        </button>

        <div class="collapse navbar-collapse" id="navbarNav">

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
                        About Us
                    </a>
                </li>

                <li class="nav-item">
                    <a class="nav-link"
                       href="${pageContext.request.contextPath}/Contact">
                        Contact
                    </a>
                </li>

            <li class="nav-item ml-2">
    		<a class="btn btn-warning text-dark px-3"
       			href="${pageContext.request.contextPath}/newUser">
        		Register
    		</a>
			</li>

			<li class="nav-item ml-2">
    		<a class="btn btn-outline-light px-3"
      			 href="${pageContext.request.contextPath}/login">
       			 Login
    		</a>
</li>	

            </ul>

        </div>
    </div>
</nav>


<!-- ================= HERO ================= -->
<div class="hero">

    <div class="container">

        <h1>
            Learn Today <br>
            <span>Lead Tomorrow</span>
        </h1>

        <br>

        <a href="${pageContext.request.contextPath}/newUser"
           class="btn btn-warning">
            Get Started
        </a>

        <a href="${pageContext.request.contextPath}/#courses"
           class="btn btn-primary">
            Explore Courses
        </a>

    </div>

</div>


<!-- ================= COURSES ================= -->
<section class="py-5" id="courses">

    <div class="container">

        <h2 class="text-center mb-4">
            Our Featured Courses
        </h2>

        <div class="row">

            <c:forEach var="course" items="${courses}">

                <div class="col-md-4">

                    <div class="home_course_card">

                        <!-- ONLINE IMAGE -->
                        <img src="https://source.unsplash.com/400x250/?${course.courseName}"
     						class="img-fluid"
     						style="height:200px; width:100%; object-fit:cover;"
     						alt="course">

                        <div class="card_course_heading">
                            ${course.courseName}
                        </div>

                        <div class="card_course_desc">
                            ${course.objectives}
                        </div>

                        <div class="card_course_footer">
                            <a href="${pageContext.request.contextPath}/course_details?id=${course.courseId}">
                                Know More →
                            </a>
                        </div>

                    </div>

                </div>

            </c:forEach>

        </div>

    </div>

</section>


<!-- ================= FOOTER ================= -->
<jsp:include page="PageFooter.jsp"></jsp:include>


<!-- JS -->
<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.5.1/jquery.min.js"></script>
<script src="https://maxcdn.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.min.js"></script>

</body>
</html>