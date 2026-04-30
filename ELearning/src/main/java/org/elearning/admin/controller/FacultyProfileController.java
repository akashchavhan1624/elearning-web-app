package org.elearning.admin.controller;

import java.io.File;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.elearning.admin.model.CourseModel;
import org.elearning.admin.model.FacultyProfileModel;
import org.elearning.admin.service.CourseService;
import org.elearning.admin.service.FacultyProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.multipart.MultipartFile;

@Controller
public class FacultyProfileController {

	@Autowired
	CourseService courseService;

	@Autowired
	FacultyProfileService facultyProfileService;

	private String facultyProfilePhotoPath = "resources/images/faculty/profile/";

	@RequestMapping("/NewFacultyProfile")
	public String NewFacultyProfile(Map<String, List<CourseModel>> map) {
		List<CourseModel> courses = courseService.getAllCourses();
		map.put("courses", courses);
		return "NewFacultyProfile";
	}

	@RequestMapping("/SaveFacultyProfile")
	public String FacultyProfile(FacultyProfileModel facultyProfileModel, Map<String, String> map,
			HttpSession session) {
		ServletContext context = session.getServletContext();
		String path = context.getRealPath("/");
		MultipartFile multipartFile = facultyProfileModel.getProfilePhoto();
		String filename = multipartFile.getOriginalFilename();
		String cpath = path + facultyProfilePhotoPath + filename;
		File chapterFile = new File(cpath);
		facultyProfileModel.setPhotoPath(filename);
		boolean isInserted = false;
		try {
			multipartFile.transferTo(chapterFile);
			isInserted = facultyProfileService.isAddFacultyProfile(facultyProfileModel);
			if (isInserted) {
				map.put("msg", "New Faculty Profile Added Successfully.............");
			} else {
				map.put("msg", "Some problem.............");
			}
		} catch (Exception ex) {
			System.out.println("Error : " + ex.getMessage());
		}
		return "NewFacultyProfile";
	}

	@RequestMapping("/ViewFacultyProfile")
	public String ViewCourse(Map<String, List<FacultyProfileModel>> map) {
		List<FacultyProfileModel> facultyProfiles = facultyProfileService.getAllFacultyProfiles();
		map.put("facultyProfiles", facultyProfiles);
		return "ViewFacultyProfile";
	}

	@RequestMapping("/SpecificFacultyProfileDetail")
	public String SpecificFacultyProfileDetail(HttpServletRequest request, Map<String, FacultyProfileModel> map) {
		int facultyId = Integer.parseInt(request.getParameter("facultyId"));
		FacultyProfileModel facultyProfile = facultyProfileService.getFacultyProfileById(facultyId);
		map.put("facultyProfile", facultyProfile);
		return "SpecificFacultyProfileDetail";
	}

	@RequestMapping("/UpdateFacultyProfile")
	public String UpdateCourse(HttpServletRequest request, Map<String, FacultyProfileModel> map) {
		int facultyId = Integer.parseInt(request.getParameter("facultyId"));
		FacultyProfileModel facultyProfile = facultyProfileService.getFacultyProfileById(facultyId);
		map.put("facultyProfile", facultyProfile);
		return "UpdateFacultyProfile";
	}

	@RequestMapping("/FinalUpdateFacultyProfile")
	public String FinalUpdateCourse(FacultyProfileModel facultyProfileModel, HttpSession session,
			Map<String, FacultyProfileModel> map, Map<String, String> simpleMsg) {
		ServletContext context = session.getServletContext();
		String path = context.getRealPath("/");
		MultipartFile multipartFile = facultyProfileModel.getProfilePhoto();
		boolean isMultipartEmpty = false;
		String filename = multipartFile.getOriginalFilename();
		if (filename.length() == 0) {
			filename = session.getAttribute("filename").toString();
			isMultipartEmpty = true;
		}
		String cpath = path + facultyProfilePhotoPath + filename;
		File profilePhotoFile = new File(cpath);
		facultyProfileModel.setPhotoPath(filename);
		boolean isUpdated = false;
		try {
			if (!isMultipartEmpty) {
				multipartFile.transferTo(profilePhotoFile);
			}
			isUpdated = facultyProfileService.isFinalUpdate(facultyProfileModel);
		} catch (Exception ex) {
			System.out.println("Error is " + ex.getMessage());
		}
		if (isUpdated) {
			FacultyProfileModel facultyProfile = facultyProfileService
					.getFacultyProfileById(facultyProfileModel.getFacultyId());
			map.put("facultyProfile", facultyProfile);
			simpleMsg.put("msg", "Record Update Success............");
		} else {
			simpleMsg.put("msg", "Some problem in Record Updation...........");
		}
		return "SpecificFacultyProfileDetail";
	}

	@RequestMapping("/DeleteFacultyProfile")
	public String DeleteFacultyProfile(HttpServletRequest request, Map<String, String> map) {
		int facultyId = Integer.parseInt(request.getParameter("facultyId"));
		boolean b = facultyProfileService.isDeleteFacutlyProfile(facultyId);
		if (b) {
			map.put("msg", "Faculty Profile Deleted Success.............");
		} else {
			map.put("msg", "Some Problem................");
		}
		return "DeleteFacultyProfile";
	}
}