<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@page isELIgnored="false"%>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>View Assignment</title>

<link rel="stylesheet"
    href="https://maxcdn.bootstrapcdn.com/bootstrap/3.3.7/css/bootstrap.min.css">

<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.3.1/jquery.min.js"></script>
<script src="https://maxcdn.bootstrapcdn.com/bootstrap/3.3.7/js/bootstrap.min.js"></script>

</head>
<body>

<jsp:include page="UserMenuMaster.jsp"/>  <%-- ✅ fixed: was UserMaster.jsp --%>

    <div class="container" style="margin-top:20px;">

        <div class="panel panel-default">

            <div class="panel-heading">
                <strong>View Assignment</strong>
            </div>

            <div class="panel-body">

                <!-- BACK BUTTON -->
                <a href="javascript:history.back()"
                   class="btn btn-default btn-sm" style="margin-bottom:15px;">
                    ← Back
                </a>

                <!-- VIDEO SECTION -->
                <c:choose>
                    <c:when test="${not empty videoUrl}">

                        <h4>Assignment Video</h4>

                        <!-- ✅ Bootstrap responsive embed -->
                        <div class="embed-responsive embed-responsive-16by9">
                            <iframe class="embed-responsive-item"
                                src="https://www.youtube.com/embed/${videoUrl}?autoplay=1&rel=0&modestbranding=1"
                                allowfullscreen>
                            </iframe>
                        </div>

                    </c:when>
                    <c:otherwise>
                        <div class="alert alert-warning text-center">
                            No video available for this assignment.
                        </div>
                    </c:otherwise>
                </c:choose>

            </div>
        </div>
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