<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@page isELIgnored="false"%>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>View My Course</title>

<link rel="stylesheet"
    href="https://maxcdn.bootstrapcdn.com/bootstrap/3.3.7/css/bootstrap.min.css">
<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.3.1/jquery.min.js"></script>
<script src="https://maxcdn.bootstrapcdn.com/bootstrap/3.3.7/js/bootstrap.min.js"></script>
</head>

<body>

<jsp:include page="UserMenuMaster.jsp"/>

    <div class="container" style="margin-top:20px;">

        <div class="panel panel-default">
            <div class="panel-heading">
                <strong>Course Chapters</strong>
            </div>
            <div class="panel-body">

                <!-- CHAPTERS TABLE -->
                <table class="table table-bordered table-striped table-hover">
                    <thead>
                        <tr class="active">
                            <th>#</th>
                            <th>Chapter Name</th>
                            <th>View Topics</th>
                        </tr>
                    </thead>
                    <tbody>
                    <c:choose>
                        <c:when test="${not empty chapters}">
                            <c:forEach var="chapter" items="${chapters}" varStatus="status">
                                <tr>
                                    <td>${status.count}</td>
                                    <td>${chapter.chapterName}</td>   <%-- ✅ correct --%>
                                    <td>
                                        <%-- ✅ AJAX call on button click --%>
                                        <button class="btn btn-primary btn-xs load-topics"
                                                data-cname="${chapter.chapterName}">
                                            View Topics
                                        </button>
                                    </td>
                                </tr>
                            </c:forEach>
                        </c:when>
                        <c:otherwise>
                            <tr>
                                <td colspan="3" class="text-center">
                                    No Chapters Found.
                                </td>
                            </tr>
                        </c:otherwise>
                    </c:choose>
                    </tbody>
                </table>

                <!-- TOPICS LOAD HERE VIA AJAX -->
                <div id="topicResult" style="margin-top:20px;"></div>

            </div>
        </div>
    </div>

    </div> <!-- closes #content -->
</div>     <!-- closes .wrapper -->

<script>
$(document).ready(function() {

    // Sidebar toggle
    $('#sidebarCollapse').on('click', function() {
        $('#sidebar').toggleClass('active');
    });

    // ✅ AJAX — load topics when button clicked
    $('.load-topics').on('click', function() {
        var chapterName = $(this).data('cname');

        $.ajax({
            type: 'GET',
            url: '${pageContext.request.contextPath}/getChapterWiseTopicListForAssignView',
            data: { cname: chapterName },
            success: function(result) {
                $('#topicResult').html(result);
            },
            error: function() {
                $('#topicResult').html(
                    '<div class="alert alert-danger">Failed to load topics.</div>'
                );
            }
        });
    });

});
</script>

</body>
</html>