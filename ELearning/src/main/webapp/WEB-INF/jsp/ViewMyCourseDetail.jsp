<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@page isELIgnored="false"%>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>View Assignment Details</title>

<link rel="stylesheet"
    href="https://maxcdn.bootstrapcdn.com/bootstrap/3.3.7/css/bootstrap.min.css">
<link rel="stylesheet"
    href="https://cdn.datatables.net/1.10.16/css/dataTables.bootstrap.min.css">

<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.3.1/jquery.min.js"></script>
<script src="https://maxcdn.bootstrapcdn.com/bootstrap/3.3.7/js/bootstrap.min.js"></script>
<script src="https://cdn.datatables.net/1.10.16/js/jquery.dataTables.min.js"></script>
<script src="https://cdn.datatables.net/1.10.16/js/dataTables.bootstrap.min.js"></script>

</head>
<body>

<jsp:include page="UserMenuMaster.jsp"/>

    <div class="container" style="margin-top:20px;">

        <div class="panel panel-default">

            <div class="panel-heading">
                <strong>View Assignment Details</strong>
            </div>

            <div class="panel-body">

                <div class="table-responsive">

                    <table class="table table-bordered table-striped example1" id="Grid">

                        <thead>
                            <tr class="active">
                                <th>#</th>
                                <th>Question</th>
                            </tr>
                        </thead>

                        <tbody>
                        <c:choose>
                            <c:when test="${not empty listAssignment}">
                                <c:forEach var="assignmentDao" items="${listAssignment}" varStatus="status">
                                    <tr>
                                        <td>${status.count}</td>
                                        <td>
                                            <a href="ViewMyAssignment?id=${assignmentDao.assignmentId}"  <%-- ✅ fixed --%>
                                               style="color:blue; text-decoration:underline;">
                                                ${assignmentDao.question}  <%-- ✅ fixed --%>
                                            </a>
                                        </td>
                                    </tr>
                                </c:forEach>
                            </c:when>
                            <c:otherwise>
                                <tr>
                                    <td colspan="2" class="text-center">
                                        No Assignments Found.
                                    </td>
                                </tr>
                            </c:otherwise>
                        </c:choose>
                        </tbody>

                    </table>

                </div>

            </div>
        </div>
    </div>

    </div> <!-- closes #content -->
</div>     <!-- closes .wrapper -->

<script>
$(document).ready(function() {
    // DataTable init
    $(".example1").DataTable();

    // Sidebar toggle
    $('#sidebarCollapse').on('click', function() {
        $('#sidebar').toggleClass('active');
    });
});
</script>

</body>
</html>