package org.elearning.admin.service;

import java.util.List;

import org.elearning.admin.dao.*;
import org.elearning.admin.model.UserProfileModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service("reportService")
public class ReportServiceImpl implements ReportService {

	@Autowired
	ReportDao reportDao;

	@Override
	public List<UserProfileModel> getAllUserProfiles() {
		return reportDao.getAllUserProfiles();
	}

	@Override
	public List<UserProfileModel> getCourseWiseUserProfiles(int courseId) {
		return reportDao.getCourseWiseUserProfiles(courseId);
	}
}