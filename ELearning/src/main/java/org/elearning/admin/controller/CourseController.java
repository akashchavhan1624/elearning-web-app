	package org.elearning.admin.controller;
	
	import java.io.File;
	import java.util.List;
	import java.util.Map;
	
	import javax.servlet.ServletContext;
	import javax.servlet.http.HttpServletRequest;
	import javax.servlet.http.HttpSession;
	
	import org.elearning.admin.model.*;
	import org.elearning.admin.service.*;
	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.stereotype.Controller;
	import org.springframework.web.bind.annotation.RequestMapping;
	import org.springframework.web.multipart.MultipartFile;
	
	@Controller
	public class CourseController {
	
		@Autowired
		CourseService courseService;
	
		@Autowired
		ChapterService chapterService;
	
		private String courseImagePath = "resources/images/course/banner/";
	
		@RequestMapping("/NewCourse")
		public String NewCourse() {
			return "NewCourse";
		}
	
		@RequestMapping("/SaveCourse")
		public String SaveCourse(CourseModel courseModel, Map<String, String> map, HttpSession session) {
			ServletContext context = session.getServletContext();
			String path = context.getRealPath("/");
			MultipartFile multipartFile = courseModel.getBanner();
			String filename = multipartFile.getOriginalFilename();
			String cpath = path + courseImagePath + filename;
			File chapterFile = new File(cpath);
			courseModel.setPath(filename);
			boolean isInserted = false;
			try {
				multipartFile.transferTo(chapterFile);
				isInserted = courseService.isAddCourse(courseModel);
				if (isInserted) {
					map.put("msg", "New Course Added Successfully.............");
				} else {
					map.put("msg", "Some problem in Course Added.............");
				}
			} catch (Exception ex) {
				System.out.println("Error : " + ex.getMessage());
			}
			return "NewCourse";
		}
	
		@RequestMapping("/ViewCourse")
		public String ViewCourse(Map<String, List<CourseModel>> map) {
			List<CourseModel> list = courseService.getAllCourses();
			map.put("courseList", list);
			return "ViewCourse";
		}
	
		@RequestMapping("/ViewCourseDetail")
		public String ViewCourseDetail(HttpServletRequest request, Map<String, List<ChapterModel>> map) {
			int courseId = Integer.parseInt(request.getParameter("courseId"));
			List<ChapterModel> list = chapterService.getChapterListByCourseId(courseId);
			map.put("chapterList", list);
			return "ViewCourseDetail";
		}
	
		@RequestMapping("/SpecificCourseDetail")
		public String SpecificCourseDetail(HttpServletRequest request, Map<String, List<CourseModel>> map) {
			int courseId = Integer.parseInt(request.getParameter("courseId"));
			List<CourseModel> list = courseService.getCourseRecordById(courseId);
			map.put("courseList", list);
			return "SpecificCourseDetail";
		}
	
		@RequestMapping("/UpdateCourse")
		public String UpdateCourse(HttpServletRequest request, Map<String, List<CourseModel>> map) {
			int courseId = Integer.parseInt(request.getParameter("courseId"));
			List<CourseModel> list = courseService.getCourseRecordById(courseId);
			map.put("courseList", list);
			return "UpdateCourse";
		}
	
		@RequestMapping("/FinalUpdateCourse")
		public String FinalUpdateCourse(CourseModel courseModel, HttpSession session, Map<String, List<CourseModel>> map,
				Map<String, String> simpleMsg) {
			ServletContext context = session.getServletContext();
			String path = context.getRealPath("/");
			MultipartFile multipartFile = courseModel.getBanner();
			boolean isMultipartEmpty = false;
			String filename = multipartFile.getOriginalFilename();
			if (filename.length() == 0) {
				filename = session.getAttribute("filename").toString();
				isMultipartEmpty = true;
			}
			courseModel.getName();
			String cpath = path + courseImagePath + filename;
			File chapterFile = new File(cpath);
			courseModel.setPath(filename);
			boolean isUpdated = false;
			try {
				if (!isMultipartEmpty) {
					multipartFile.transferTo(chapterFile);
				}
				isUpdated = courseService.isFinalUpdate(courseModel);
			} catch (Exception ex) {
				System.out.println("Error is " + ex.getMessage());
			}
			if (isUpdated) {
				List<CourseModel> list = courseService.getCourseRecordById(courseModel.getId());
				map.put("courseList", list);
				simpleMsg.put("msg", "Record Update Success............");
			} else {
				simpleMsg.put("msg", "Some problem in Record Updation...........");
			}
			return "SpecificCourseDetail";
		}
	
		@RequestMapping("/DeleteCourse")
		public String DeleteCourse(HttpServletRequest request, Map<String, String> map) {
			int courseId = Integer.parseInt(request.getParameter("courseId"));
			boolean b = courseService.isDeleteCourse(courseId);
			if (b) {
				map.put("msg", "Course Deleted Success.............");
			} else {
				map.put("msg", "Some Problem in Course Deleted................");
			}
			return "DeleteCourse";
		}
	}