<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>E Learning Admin Panel</title>
</head>
<body>
	<div class="wrapper">

		<!-- Logout Button  -->
		<div class="button">
			<button class="btn btn-info active" type="submit"
				style="float: right;">Log Out</button>
		</div>

		<!-- Side Bar Holder -->
		<nav id="sidebar">
			<div class="sidebar-header">
				<h3>
					<a href="dashboard">E Learning</a>
				</h3>
				<strong> <a href="dashboard">EL</a>
				</strong>
			</div>

			<!--  Start of Menus -->
			<ul class="list-unstyled components">

				<!-- Course -->
				<li class="active"><a href="#courseMenu" data-toggle="collapse"
					aria-expanded="false"> <i class="glyphicon glyphicon-briefcase">
					</i>Course
				</a> <!-- Sub Menus for Course -->
					<ul class="collapse list-unstyled" id="courseMenu">
						<li><ul>
								<li><a href="NewCourse">New Course</a></li>
							</ul></li>

						<li><ul>
								<li><a href="ViewCourse">View Course</a></li>
							</ul></li>
					</ul></li>
				<!--  End of Course  -->

				<!-- Chapter -->
				<li><a href="#chapterMenu" data-toggle="collapse"
					aria-expanded="false"> <i class="glyphicon glyphicon-briefcase"></i>
						Chapter
				</a> <!-- Sub Menus for Chapter -->
					<ul class="collapse list-unstyled" id="chapterMenu">

						<li><ul>
								<li><a href="NewChapter">New Chapter</a></li>
							</ul></li>
						<li><ul>
								<li><a href="ViewChapter">View Chapter</a></li>
							</ul></li>
						<li>
					</ul></li>
				<!-- End of Chapter -->

				<!-- Topic -->
				<li><a href="#topicMenu" data-toggle="collapse"
					aria-expanded="false"> <i class="glyphicon glyphicon-briefcase"></i>
						Topic
				</a> <!-- Sub Menus for Topic -->
					<ul class="collapse list-unstyled" id="topicMenu">

						<li><ul>
								<li><a href="NewTopic">New Topic</a></li>
							</ul></li>
						<li><ul>
								<li><a href="ViewTopic">View Topic</a></li>
							</ul></li>
					</ul></li>
				<!--  End of Topic  -->

				<!-- Assignment -->
				<li><a href="#assignmentMenu" data-toggle="collapse"
					aria-expanded="false"> <i class="glyphicon glyphicon-briefcase"></i>
						Assignment
				</a> <!-- Sub Menus for Assignment -->
					<ul class="collapse list-unstyled" id="assignmentMenu">

						<li><ul>
								<li><a href="NewAssignment">New Assignment</a></li>
							</ul></li>
						<li><ul>
								<li><a href="ViewAssignment">View Assignment</a></li>
							</ul></li>
					</ul></li>
				<!-- End of Assignment -->

				<!-- Interview Question -->
				<li><a href="#interviewQuestionMenu" data-toggle="collapse"
					aria-expanded="false"> <i class="glyphicon glyphicon-briefcase"></i>
						Interview Question
				</a> <!-- Sub Menus for Interview Question -->
					<ul class="collapse list-unstyled" id="interviewQuestionMenu">

						<li><ul>
								<li><a href="NewInterviewQuestion">New Interview
										Question</a></li>
							</ul></li>
						<li><ul>
								<li><a href="ViewInterviewQuestion">View Interview
										Question</a></li>
							</ul></li>
					</ul></li>
				<!-- End of Interview Question -->

				<!-- Practice Question -->
				<li><a href="#practiceQuestionMenu" data-toggle="collapse"
					aria-expanded="false"> <i class="glyphicon glyphicon-briefcase"></i>
						Practice Question
				</a> <!-- Sub Menus for Practice Question -->
					<ul class="collapse list-unstyled" id="practiceQuestionMenu">

						<li><ul>
								<li><a href="NewPracticeQuestion">New Practice Question</a></li>
							</ul></li>
						<li><ul>
								<li><a href="ViewPracticeQuestion">View Practice
										Question</a></li>
							</ul></li>
					</ul></li>
				<!-- End of Practice Question -->

				<!-- Faculty Profile -->
				<li><a href="#facultyProfileMenu" data-toggle="collapse"
					aria-expanded="false"> <i class="glyphicon glyphicon-briefcase"></i>
						Faculty Profile
				</a> <!-- Sub Menus for Practice Question -->
					<ul class="collapse list-unstyled" id="facultyProfileMenu">

						<li><ul>
								<li><a href="NewFacultyProfile">New Faculty Profile</a></li>
							</ul></li>
						<li><ul>
								<li><a href="ViewFacultyProfile">View Faculty Profile</a></li>
							</ul></li>
					</ul></li>
				<!-- End of Faculty Profile -->

				<!-- Blog -->
				<li><a href="#blogMenu" data-toggle="collapse"
					aria-expanded="false"> <i class="glyphicon glyphicon-briefcase"></i>
						Blog Questions
				</a> <!-- Sub Menus for Practice Question -->
					<ul class="collapse list-unstyled" id="blogMenu">

						<li><ul>
								<li><a href="NewBlogQuestion">New Blog Questions</a></li>
							</ul></li>
					</ul></li>
				<!-- End of Blog -->

				<!-- Reports -->
				<li><a href="#reportMenu" data-toggle="collapse"
					aria-expanded="false"> <i class="glyphicon glyphicon-briefcase"></i>
						Reports
				</a> <!-- Sub Menus for Practice Question -->
					<ul class="collapse list-unstyled" id="reportMenu">
						<li><ul>
								<li><a href="ViewRegisteredStudents">View Registered
										Students</a></li>
							</ul></li>

						<li><ul>
								<li><a href="ViewCourseWiseStudents">View Course Wise
										Students</a></li>
							</ul></li>
					</ul></li>
				<!-- End of Blog -->

			</ul>
		</nav>

		<!-- Page Content Holder -->
		<div id="content">
			<nav class="navbar navbar-default">
				<div class="navbar-header">
					<button type="button" id="sidebarCollapse"
						class="btn btn-info navbar-btn">
						<i class="glyphicon glyphicon-align-left"></i>
					</button>
				</div>
			</nav>
		</div>
</body>
</html>