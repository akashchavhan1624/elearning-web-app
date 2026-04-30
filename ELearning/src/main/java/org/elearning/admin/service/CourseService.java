package org.elearning.admin.service;

import java.util.List;

import org.elearning.admin.model.*;

public interface CourseService {

	public boolean isAddCourse(CourseModel courseModel);

	public List<CourseModel> getAllCourses();

	public int getCourseId(String courseName);

	public List<CourseModel> getCourseRecordById(int courseId);

	public boolean isFinalUpdate(CourseModel model);

	public boolean isDeleteCourse(int courseId);

	public String getCourseNameById(int courseId);

	public List<CourseModel> getAllCoursesExceptMyCourse(String userName);

	public List<CourseModel> getMyCourses(String userName);
}