package org.elearning.website.controller;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.elearning.website.model.Course;
import org.elearning.website.model.CourseDetail;
import org.elearning.website.service.CourseService;
import org.elearning.website.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomePageController {

	@Autowired
	CourseService courseService;

	@Autowired
	LoginService loginService;

	@RequestMapping("/")
	public String start(Map<String, List<Course>> map) {
		List<Course> courses = courseService.getAllCourses();
		map.put("courses", courses);

		return "HomePage";
	}

	@RequestMapping("/home")
	public String homePage(Map<String, List<Course>> map) {
		List<Course> courses = courseService.getAllCourses();
		map.put("courses", courses);

		return "HomePage";
	}

	@RequestMapping("/about_us")
	public String aboutUs(Map<String, List<Course>> map) {
		List<Course> courses = courseService.getAllCourses();
		map.put("courses", courses);

		return "AboutUs";
	}

	@RequestMapping("/userlogin")
	public String userLogin(HttpSession session) {
		session.invalidate();
		return "UserLogin";
	}

	@RequestMapping("/user_profile")
	public String userProfile(HttpServletRequest request, HttpServletResponse response, HttpSession session)
			throws IOException {

		String userName = "";
		String password = "";

		HttpSession httpSession = request.getSession(true);
		if (httpSession.getAttribute("u_username") != null && httpSession.getAttribute("u_password") != null) {
			// getting values from existing session
			userName = (String) httpSession.getAttribute("u_username");
			password = (String) httpSession.getAttribute("u_password");
		}
		if (request.getParameter("u_user") != null && request.getParameter("u_pass") != null) {
			// getting values from form
			userName = request.getParameter("u_user");
			password = request.getParameter("u_pass");

			// setting values to session
			session.setAttribute("u_username", userName);
			session.setAttribute("u_password", password);
		}

		if (loginService.isValidUser(userName, password)) {
			return "UserMaster";
		} else {
			return "UserLogin";
		}
	}

	@RequestMapping("/course_details")
	public String getCourseDetails(@RequestParam(required = false, value = "id") int courseId,
			Map<String, Object> map) {
		CourseDetail courseDetail = courseService.getCourseDetailsById(courseId);
		if (courseDetail.getCourse().getCourseId() == courseId) {
			List<Course> courses = courseService.getAllCourses();
			map.put("courses", courses);
			map.put("courseDetail", courseDetail);

			return "CourseDetails";
		} else {
			return "ErrorPage";
		}
	}

	@RequestMapping("/privacy_policy")
	public String privacyPolicy() {
		return "PrivacyPolicy";
	}

	@RequestMapping("/Blog")
	public String blog() {
		return "Blog";
	}

}