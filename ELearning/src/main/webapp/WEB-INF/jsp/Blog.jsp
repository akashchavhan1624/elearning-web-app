<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@page import="java.io.FileInputStream"%>
<%@page import="java.io.File"%>
<%@page import="java.io.InputStreamReader"%>
<%@page import="java.net.URL"%>
<%@page import="java.io.FileReader"%>
<%@page import="java.io.BufferedReader"%>
<!DOCTYPE html>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>Blog Questions</title>
</head>
<body>
	<%
		ServletContext context = session.getServletContext();
	String path = context.getRealPath("/");
	String cpath = path + "resources/data/blog/";
	BufferedReader reader = null;
	try {
		File l_Directory = new File(cpath);
		File[] l_files = l_Directory.listFiles();
		for (File l_file : l_files) {
			String txtFilePath = l_file.getAbsolutePath();
			reader = new BufferedReader(new FileReader(txtFilePath));
			StringBuilder sb = new StringBuilder();
			String line;
			while ((line = reader.readLine()) != null) {
		sb.append(line + "\n");
			}
			out.println(sb.toString());
		}
		reader.close();
	} catch (Exception exception) {
		out.print("No Data Found");
	}
	%>

</body>
</html>