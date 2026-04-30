package org.elearning.admin.dao;

import java.util.List;

import org.elearning.admin.model.FacultyProfileModel;

public interface FacultyProfileDao {

	boolean isAddFacultyProfile(FacultyProfileModel facultyProfileModel);

	List<FacultyProfileModel> getAllFacultyProfiles();

	FacultyProfileModel getFacultyProfileById(int facultyProfileId);

	boolean isFinalUpdate(FacultyProfileModel facultyProfileModel);

	boolean isDeleteFacutlyProfile(int facultyId);

}