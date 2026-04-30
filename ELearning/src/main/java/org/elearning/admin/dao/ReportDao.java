package org.elearning.admin.dao;

import java.util.List;

import org.elearning.admin.model.UserProfileModel;

public interface ReportDao {

	List<UserProfileModel> getAllUserProfiles();

	List<UserProfileModel> getCourseWiseUserProfiles(int courseId);

}