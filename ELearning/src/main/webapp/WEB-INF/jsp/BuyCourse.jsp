<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@page isELIgnored="false"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Buy Course</title>

<link rel="stylesheet"
    href="https://maxcdn.bootstrapcdn.com/bootstrap/3.3.7/css/bootstrap.min.css">
<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.3.1/jquery.min.js"></script>
<script src="https://maxcdn.bootstrapcdn.com/bootstrap/3.3.7/js/bootstrap.min.js"></script>
</head>
<body>

<jsp:include page="UserMenuMaster.jsp"/>  <%-- ✅ fixed: was UserMaster.jsp --%>

    <div class="container" style="margin-top:20px;">

        <c:choose>
            <c:when test="${not empty courseList}">

                <form name="buyCourse" method="POST"
                      action="${pageContext.request.contextPath}/AddMyCourse">

                    <c:forEach var="courseDao" items="${courseList}">

                        <div class="panel panel-default">

                            <div class="panel-heading">
                                <strong>Course Detail</strong>
                            </div>

                            <div class="panel-body">

                                <!-- Hidden courseId for form submit -->
                                <input type="hidden"
                                       value="${courseDao.id}"   <%-- ✅ EL style --%>
                                       name="courseId">

                                <div class="row">
                                    <div class="col-lg-6 col-sm-6">
                                        <div class="form-group">
                                            <label>Course Id</label>
                                            <input type="text" class="form-control"
                                                   value="${courseDao.id}" disabled>  <%-- ✅ fixed --%>
                                        </div>
                                    </div>
                                    <div class="col-lg-6 col-sm-6">
                                        <div class="form-group">
                                            <label>Course Name</label>
                                            <input type="text" class="form-control"
                                                   value="${courseDao.name}" disabled>  <%-- ✅ fixed --%>
                                        </div>
                                    </div>
                                </div>

                                <div class="row">
                                    <div class="col-lg-6 col-sm-6">
                                        <div class="form-group">
                                            <label>Course Fees</label>
                                            <input type="text" class="form-control"
                                                   value="${courseDao.fees}" disabled>
                                        </div>
                                    </div>
                                    <div class="col-lg-6 col-sm-6">
                                        <div class="form-group">
                                            <label>Number of Hours</label>
                                            <input type="text" class="form-control"
                                                   value="${courseDao.hour}" disabled>  <%-- ✅ fixed --%>
                                        </div>
                                    </div>
                                </div>

                                <div class="row">
                                    <div class="col-lg-6 col-sm-6">
                                        <div class="form-group">
                                            <label>Pre Requisite</label>
                                            <input type="text" class="form-control"
                                                   value="${courseDao.preRequisite}" disabled>  <%-- ✅ fixed --%>
                                        </div>
                                    </div>
                                    <div class="col-lg-6 col-sm-6">
                                        <div class="form-group">
                                            <label>Course Type</label>
                                            <select class="form-control" disabled>
                                                <option>Select Course Type</option>
                                                <option ${courseDao.type == 'Paid' ? 'selected' : ''}>Paid</option>   <%-- ✅ fixed --%>
                                                <option ${courseDao.type == 'Free' ? 'selected' : ''}>Free</option>
                                            </select>
                                        </div>
                                    </div>
                                </div>

                                <div class="row">
                                    <div class="col-lg-6 col-sm-6">
                                        <div class="form-group">
                                            <label>Course Banner</label><br>
                                            <img class="img-responsive"
                                                 style="height:90px;width:120px;object-fit:cover;"
                                                 src="images/course/banner/${courseDao.path}"  <%-- ✅ fixed --%>
                                                 alt="Course Banner">
                                        </div>
                                    </div>
                                    <div class="col-lg-6 col-sm-6">
                                        <div class="form-group">
                                            <label>Course Objective</label>
                                            <textarea class="form-control"
                                                      rows="4" disabled>${courseDao.objective}</textarea>  <%-- ✅ fixed --%>
                                        </div>
                                    </div>
                                </div>

                                <!-- BUY BUTTON -->
                                <div class="row">
                                    <div class="col-lg-12 text-center">
                                        <button type="submit"
                                                class="btn btn-primary btn-lg">
                                            🛒 Buy Now
                                        </button>
                                        <a href="${pageContext.request.contextPath}/AllCourses"
                                           class="btn btn-default btn-lg" style="margin-left:10px;">
                                            ← Back to Courses
                                        </a>
                                    </div>
                                </div>

                            </div>
                        </div>

                    </c:forEach>

                </form>

            </c:when>
            <c:otherwise>
                <div class="alert alert-warning text-center">
                    Course not found.
                    <a href="${pageContext.request.contextPath}/AllCourses">
                        Browse Courses
                    </a>
                </div>
            </c:otherwise>
        </c:choose>

    </div>

    </div> <!-- closes #content -->
</div>     <!-- closes .wrapper -->

<script>
$(document).ready(function() {
    $('#sidebarCollapse').on('click', function() {
        $('#sidebar').toggleClass('active');
    });
});
</script>

</body>
</html>