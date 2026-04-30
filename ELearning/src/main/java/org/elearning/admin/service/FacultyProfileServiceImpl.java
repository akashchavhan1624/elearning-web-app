package org.elearning.admin.service;

import java.util.List;

import org.elearning.admin.dao.*;
import org.elearning.admin.model.FacultyProfileModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service("facultyProfileService")
public class FacultyProfileServiceImpl implements FacultyProfileService {

	@Autowired
	FacultyProfileDao facultyProfileDao;

	@Override
	public boolean isAddFacultyProfile(FacultyProfileModel facultyProfileModel) {
		return facultyProfileDao.isAddFacultyProfile(facultyProfileModel);
	}

	@Override
	public List<FacultyProfileModel> getAllFacultyProfiles() {
		return facultyProfileDao.getAllFacultyProfiles();
	}

	@Override
	public FacultyProfileModel getFacultyProfileById(int facultyProfileId) {
		return facultyProfileDao.getFacultyProfileById(facultyProfileId);
	}

	@Override
	public boolean isFinalUpdate(FacultyProfileModel facultyProfileModel) {
		return facultyProfileDao.isFinalUpdate(facultyProfileModel);
	}

	@Override
	public boolean isDeleteFacutlyProfile(int facultyId) {
		return facultyProfileDao.isDeleteFacutlyProfile(facultyId);
	}
}