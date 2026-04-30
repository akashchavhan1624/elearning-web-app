package org.elearning.website.dao;

import java.util.List;

import org.elearning.website.model.Course;
import org.elearning.website.model.CourseDetail;

public interface CourseDao {

	List<Course> getAllCourses();

	CourseDetail getCourseDetailsById(int courseId);
}