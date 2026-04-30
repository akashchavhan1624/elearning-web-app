package org.elearning.website.service;

import java.util.List;

import org.elearning.website.model.Course;
import org.elearning.website.model.CourseDetail;

public interface CourseService {

	public List<Course> getAllCourses();

	public CourseDetail getCourseDetailsById(int courseId);
}