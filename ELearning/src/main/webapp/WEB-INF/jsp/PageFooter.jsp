<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<%-- ✅ NO <html><head><body> tags — this is an included fragment --%>

<link rel="stylesheet"
    href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">

<footer style="background:#0a1a2f; color:white; padding:40px 0; margin-top:40px;">

    <div class="container">
        <div class="row">

            <!-- LOGO -->
            <div class="col-md-3">
                <h4 style="color:#ffc107;">🎓 E Learning</h4>
                <p style="color:#ccc;">
                    Learn anytime, anywhere with our expert-led courses.
                </p>
            </div>

            <!-- COURSES -->
            <div class="col-md-3">
                <h5>Featured Courses</h5>
                <ul style="list-style:none; padding:0;">
                    <%-- ✅ Static links — footer doesn't get ${courses} from controller --%>
                    <li><a href="${pageContext.request.contextPath}/AllCourses"
                           style="color:#ccc;">All Courses</a></li>
                    <li><a href="${pageContext.request.contextPath}/#courses"
                           style="color:#ccc;">My Courses</a></li>
                </ul>
            </div>

            <!-- USEFUL LINKS -->
            <div class="col-md-3">
                <h5>Useful Links</h5>
                <ul style="list-style:none; padding:0;">
                    <li>
                        <a href="${pageContext.request.contextPath}/HomePage"
                           style="color:#ccc;">Home</a>
                    </li>
                    <li>
                        <a href="${pageContext.request.contextPath}/About"
                           style="color:#ccc;">About</a>
                    </li>
                    <li>
                        <a href="${pageContext.request.contextPath}/#courses"
                           style="color:#ccc;">Courses</a>  <%-- ✅ fixed double slash --%>
                    </li>
                    <li>
                        <a href="${pageContext.request.contextPath}/RequestDemo"
                           style="color:#ccc;">Demo</a>
                    </li>
                    <li>
                        <a href="${pageContext.request.contextPath}/Contact"
                           style="color:#ccc;">Contact</a>
                    </li>
                </ul>
            </div>

            <!-- CONTACT -->
            <div class="col-md-3">
                <h5>Contact Us</h5>
                <p>
                    <i class="fa fa-map-marker"></i> Pune, India
                </p>
                <p>
                    <i class="fa fa-phone"></i>
                    <a href="tel:+917038061299" style="color:white;">
                        +91 7038061299
                    </a>
                </p>
                <p>
                    <i class="fa fa-envelope"></i>
                    <a href="mailto:achavhan944@gmail.com" style="color:white;">
                        achavhan944@gmail.com
                    </a>
                </p>
                <p>
                    <i class="fa fa-globe"></i> www.elearning.com
                </p>
            </div>

        </div>

        <hr style="border-color:#ffffff30;">

        <%-- ✅ Copyright line --%>
        <div class="row">
            <div class="col-md-12 text-center">
                <p style="color:#aaa; margin:0;">
                    &copy; 2025 E Learning. All Rights Reserved.
                </p>
            </div>
        </div>

    </div>

</footer>