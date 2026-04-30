package org.elearning.admin.controller;

import java.util.List;
import java.util.Map;

import org.elearning.admin.model.CourseModel;
import org.elearning.admin.model.UserProfileModel;
import org.elearning.admin.service.CourseService;
import org.elearning.admin.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ReportController {

    @Autowired
    private ReportService reportService;

    @Autowired
    private CourseService courseService;

    // 🔹 View all students (optional page)
    @RequestMapping("/ViewRegisteredStudents")
    public String viewAllStudents(Map<String, Object> map) {

        List<UserProfileModel> userProfiles =
                reportService.getAllUserProfiles();

        map.put("userProfiles", userProfiles);

        return "ViewRegisteredStudents";
    }

   @RequestMapping("/ViewCourseWiseStudents")
	public String viewCourseWiseStudents(
        @RequestParam(value = "courseId", required = false) Integer courseId,
        Map<String, Object> map) {

    // Load dropdown courses
    List<CourseModel> courses = courseService.getAllCourses();
    map.put("courseList", courses);

    // Load students if course selected
    if (courseId != null) {
        List<UserProfileModel> users =
                reportService.getCourseWiseUserProfiles(courseId);

        map.put("userProfiles", users);
    }

		return "ViewCourseWiseStudents";
	}
}