package org.elearning.admin.model;

import org.springframework.web.multipart.MultipartFile;

public class FacultyProfileModel {

	private int facultyId;
	private String facultyName;
	private MultipartFile profilePhoto;
	private String photoPath;
	private String designation;
	private String qualification;
	private String skillset;
	private String experience;
	private int courseId;

	public FacultyProfileModel() {
		super();
	}

	public FacultyProfileModel(int facultyId, String facultyName, MultipartFile profilePhoto, String photoPath,
			String designation, String qualification, String skillset, String experience, int courseId) {
		super();
		this.facultyId = facultyId;
		this.facultyName = facultyName;
		this.profilePhoto = profilePhoto;
		this.photoPath = photoPath;
		this.designation = designation;
		this.qualification = qualification;
		this.skillset = skillset;
		this.experience = experience;
		this.courseId = courseId;
	}

	public int getFacultyId() {
		return facultyId;
	}

	public void setFacultyId(int facultyId) {
		this.facultyId = facultyId;
	}

	public String getFacultyName() {
		return facultyName;
	}

	public void setFacultyName(String facultyName) {
		this.facultyName = facultyName;
	}

	public MultipartFile getProfilePhoto() {
		return profilePhoto;
	}

	public void setProfilePhoto(MultipartFile profilePhoto) {
		this.profilePhoto = profilePhoto;
	}

	public String getPhotoPath() {
		return photoPath;
	}

	public void setPhotoPath(String photoPath) {
		this.photoPath = photoPath;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public String getQualification() {
		return qualification;
	}

	public void setQualification(String qualification) {
		this.qualification = qualification;
	}

	public String getSkillset() {
		return skillset;
	}

	public void setSkillset(String skillset) {
		this.skillset = skillset;
	}

	public String getExperience() {
		return experience;
	}

	public void setExperience(String experience) {
		this.experience = experience;
	}

	public int getCourseId() {
		return courseId;
	}

	public void setCourseId(int courseId) {
		this.courseId = courseId;
	}
}