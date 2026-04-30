<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@page isELIgnored="false"%>

<!DOCTYPE html>
<html lang="en">
<head>

<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>Course Details</title>

<link rel="stylesheet" href="css/bootstrap.min.css">
<link rel="stylesheet" href="css/git_main_style.css">

<script src="js/jquery.min.js"></script>
<script src="js/popper.min.js"></script>
<script src="js/bootstrap.min.js"></script>

<style>
body {
	font-family: 'Poppins', sans-serif;
}

/* HERO IMAGE */
.course-banner img {
	width: 100%;
	height: 300px;
	object-fit: cover;
	border-radius: 8px;
}

/* CARD */
.home_course_card {
	box-shadow: 0 4px 15px rgba(0,0,0,0.1);
	border-radius: 10px;
	padding: 15px;
	margin-bottom: 20px;
}

/* BUTTON */
.btn-blue {
	background-color: #007bff;
	color: white;
}

.btn-blue:hover {
	background-color: #0056b3;
}
</style>

</head>

<body>

<!-- NAVBAR -->
<nav class="navbar navbar-expand-lg navbar-dark bg-dark fixed-top">
	<div class="container">

		<a class="navbar-brand text-warning" href="home">E Learning</a>

		<button class="navbar-toggler" type="button" data-toggle="collapse"
			data-target="#navbarNav">
			<span class="navbar-toggler-icon"></span>
		</button>

		<div class="collapse navbar-collapse" id="navbarNav">

			<ul class="navbar-nav ml-auto">

				<li class="nav-item">
					<a class="nav-link" href="home">Home</a>
				</li>

				<li class="nav-item">
					<a class="nav-link" href="home#courses">Courses</a>
				</li>

				<li class="nav-item">
					<a class="nav-link" href="about_us">About</a>
				</li>

				<li class="nav-item">
					<a class="nav-link btn btn-warning text-dark ml-2" href="newUser">
						Register
					</a>
				</li>

			</ul>

		</div>
	</div>
</nav>

<br><br><br>

<!-- COURSE BANNER (ONLINE IMAGE) -->
<div class="container course-banner">
	<img src="https://source.unsplash.com/1200x300/?${courseDetail.course.courseName},coding"
		alt="Course Image">
</div>

<!-- COURSE DETAILS -->
<section class="container mt-4">

	<h2>${courseDetail.course.courseName}</h2>

	<div class="row mt-4">

		<!-- LEFT SIDE -->
		<div class="col-lg-8">

			<h4>Course Overview</h4>

			<p>${courseDetail.course.objectives}</p>

			<p><b>Prerequisite:</b> ${courseDetail.course.prerequisites}</p>

			<p><b>Duration:</b> ${courseDetail.course.noOfHours} Hours</p>

			<a href="userlogin" class="btn btn-blue mt-2">Buy Now</a>

			<!-- VIDEO -->
			<div class="mt-5">
				<h4>Demo Video</h4>

				<c:if test="${not empty courseDetail.videos}">
					<c:set var="video" value="${courseDetail.videos[0]}" />

					<iframe width="100%" height="400"
						src="https://www.youtube.com/embed/${video.url}"
						frameborder="0" allowfullscreen>
					</iframe>
				</c:if>
			</div>

			<!-- SYLLABUS -->
			<div class="mt-5">
				<h4>Syllabus</h4>

				<div id="accordion">

					<c:forEach var="chapter"
						items="${courseDetail.chapterWiseTopics}">

						<div class="card">

							<div class="card-header">
								<a data-toggle="collapse"
									href="#ch${chapter.chapter.chapterId}">
									${chapter.chapter.chapterName}
								</a>
							</div>

							<div id="ch${chapter.chapter.chapterId}"
								class="collapse" data-parent="#accordion">

								<c:forEach var="topic" items="${chapter.topics}">
									<div class="card-body">
										• ${topic.topicName}
									</div>
								</c:forEach>

							</div>

						</div>

					</c:forEach>

				</div>

			</div>

		</div>

		<!-- RIGHT SIDE -->
		<div class="col-lg-4">

			<h4>Popular Courses</h4>

			<div class="home_course_card">
				<img class="img-fluid"
					src="https://source.unsplash.com/300x200/?web,design">
				<h5 class="mt-2">Web Development</h5>
				<a href="home#courses">Explore</a>
			</div>

			<div class="home_course_card">
				<img class="img-fluid"
					src="https://source.unsplash.com/300x200/?spring,boot">
				<h5 class="mt-2">Spring Boot</h5>
				<a href="home#courses">Explore</a>
			</div>

		</div>

	</div>

</section>

<jsp:include page="PageFooter.jsp"></jsp:include>

</body>
</html>