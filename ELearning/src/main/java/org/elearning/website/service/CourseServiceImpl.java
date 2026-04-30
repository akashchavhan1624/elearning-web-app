package org.elearning.website.service;

import java.util.List;

import org.elearning.website.dao.CourseDao;
import org.elearning.website.model.Course;
import org.elearning.website.model.CourseDetail;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service("courseWebService")
public class CourseServiceImpl implements CourseService {

	@Autowired
	CourseDao courseDao;

	@Override
	public List<Course> getAllCourses() {
		return courseDao.getAllCourses();
	}

	@Override
	public CourseDetail getCourseDetailsById(int courseId) {
		return courseDao.getCourseDetailsById(courseId);
	}
}