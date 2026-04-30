package org.elearning.admin.service;

import java.util.List;

import org.elearning.admin.model.UserProfileModel;

public interface ReportService {

	List<UserProfileModel> getAllUserProfiles();

	List<UserProfileModel> getCourseWiseUserProfiles(int courseId);

}