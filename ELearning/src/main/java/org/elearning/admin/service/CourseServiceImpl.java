package org.elearning.admin.service;

import java.util.List;

import org.elearning.admin.dao.*;
import org.elearning.admin.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service("courseService")
public class CourseServiceImpl implements CourseService {

	@Autowired
	CourseDao courseDao;

	@Override
	public boolean isAddCourse(CourseModel courseModel) {
		return courseDao.isAddCourse(courseModel);
	}

	@Override
	public List<CourseModel> getAllCourses() {
		return courseDao.getAllCourses();
	}

	@Override
	public int getCourseId(String courseName) {
		return courseDao.getCourseId(courseName);
	}

	@Override
	public List<CourseModel> getCourseRecordById(int courseId) {
		return courseDao.getCourseRecordById(courseId);
	}

	@Override
	public boolean isFinalUpdate(CourseModel model) {
		return courseDao.isFinalUpdate(model);
	}

	@Override
	public boolean isDeleteCourse(int courseId) {
		return courseDao.isCourseDelete(courseId);
	}

	@Override
	public String getCourseNameById(int courseId) {
		return courseDao.getCourseNameById(courseId);
	}

	@Override
	public List<CourseModel> getAllCoursesExceptMyCourse(String userName) {
		return courseDao.getAllCoursesExceptMyCourse(userName);
	}

	@Override
	public List<CourseModel> getMyCourses(String userName) {
		return courseDao.getMyCourses(userName);
	}
}