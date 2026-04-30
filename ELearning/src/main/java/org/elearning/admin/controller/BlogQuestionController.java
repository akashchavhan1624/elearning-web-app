package org.elearning.admin.controller;

import java.io.File;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpSession;

import org.elearning.admin.model.BlogQuestionUploadModel;
import org.elearning.admin.model.CourseModel;
import org.elearning.admin.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.multipart.MultipartFile;

@Controller
public class BlogQuestionController {

	@Autowired
	CourseService courseService;

	@RequestMapping("/NewBlogQuestion")
	public String AddInterviewQuestion(Map<String, List<CourseModel>> map) {
		List<CourseModel> list = courseService.getAllCourses();
		map.put("courseList", list);

		return "NewBlogQuestion";
	}

	@RequestMapping("/SaveBulkBlogQuestion")
	public String SaveBulkBlogQuestion(BlogQuestionUploadModel model, HttpSession session, Map<String, String> map) {

		ServletContext context = session.getServletContext();
		String path = context.getRealPath("/");

		MultipartFile multipartFile = model.getBlogQuestionFile();

		String filename = multipartFile.getOriginalFilename();

		String blogDirPath = path + "resources/data/blog/";

		new File(blogDirPath).mkdirs();

		String filePath = blogDirPath + filename;

		File interviewFile = new File(filePath);

		try {
			multipartFile.transferTo(interviewFile);
			map.put("msg", "Blog Question File Uploaded Successfully.................");
		} catch (Exception ex) {
			map.put("msg", ex.toString());
		}
		return "NewBlogQuestion";
	}
}