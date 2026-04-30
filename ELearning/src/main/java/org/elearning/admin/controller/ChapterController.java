package org.elearning.admin.controller;

import java.io.File;
import java.io.IOException;
import java.util.Map;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.elearning.admin.model.*;
import org.elearning.admin.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import java.util.Iterator;
import java.util.List;

@Controller
public class ChapterController {

	@Autowired
	CourseService courseService;

	@Autowired
	TopicService topicService;

	@Autowired
	ChapterService chapterService;

	@RequestMapping("/NewChapter")
	public String AddChapter(Map<String, List<CourseModel>> map) {
		List<CourseModel> courses = courseService.getAllCourses();
		map.put("courses", courses);
		return "NewChapter";
	}

	@RequestMapping("/FetchChapterCourseWise1")
	@ResponseBody
	public String ViewPendingFeesCourseWise(HttpServletRequest request) {

		String courseName = request.getParameter("cname");
		List<ChapterModel> list = topicService.getChapterByCourseName(courseName);
		Iterator<ChapterModel> iterator = list.iterator();
		String tabledata = "<table class='table table-bordered table-striped example1'><thead><tr><th>Chapter Id</th>"
				+ "<th>Chapter Name</th>" + "<th>View More Detail</th>" + "</tr></thead><tbody>";
		int count = 0;
		if (iterator.hasNext()) {
			while (iterator.hasNext()) {
				ChapterModel model = (ChapterModel) iterator.next();
				int chapterId = model.getChapterId();

				tabledata = tabledata + "<tr><td>" + (++count) + "</td><td>" + model.getChapterName()
						+ "</td><td><a href='SpecificChapterDetail?chapterId=" + chapterId
						+ "'>View More Detail</a></td></tr>";
			}

		} else {
			tabledata = tabledata + " <tr><td colspan=7 align='center' class='color'>No Data Found</td></tr>"
					+ "</tbody></table>";
		}
		return tabledata;

	}

	@RequestMapping("/SaveChapter")
	public String saveChapter(ChapterModel chapterModel, Map<String, String> map, HttpSession session) {
		ServletContext context = session.getServletContext();
		String path = context.getRealPath("/");
		MultipartFile multipartFile = chapterModel.getChapterFile();
		String filename = multipartFile.getOriginalFilename();
		String cpath = path + "resources/data/chapter/" + filename;
		File chapterFile = new File(cpath);

		boolean b = false;
		try {
			multipartFile.transferTo(chapterFile);
			b = chapterService.isAddChapter(chapterModel, chapterFile);
			if (b) {
				map.put("msg", "Chapter Added Successfully.................");
			} else {
				map.put("msg", "Some problem is there....................");
			}

		} catch (IOException e) {
			e.printStackTrace();
		}
		return "NewChapter";
	}

	@RequestMapping("/ViewChapter")
	public String viewChapter(Map<String, List<CourseModel>> map) {
		List<CourseModel> list = courseService.getAllCourses();
		map.put("courseList", list);
		return "ViewChapter";
	}

	@RequestMapping("/SpecificChapterDetail")
	public String SpecificChapterDetail(HttpServletRequest request, Map<String, List<ChapterModel>> map) {
		int chapterId = Integer.parseInt(request.getParameter("chapterId"));
		List<ChapterModel> list = chapterService.getChapterById(chapterId);
		map.put("singleChapter", list);
		return "SpecificChapterDetail";
	}

	@RequestMapping("/UpdateChapter")
	public String UpdateChapter(HttpServletRequest request, Map<String, List<ChapterModel>> map) {
		int chapterId = Integer.parseInt(request.getParameter("chapterId"));
		List<ChapterModel> list = chapterService.getChapterById(chapterId);
		map.put("singleChapter", list);

		return "UpdateChapter";
	}

	@RequestMapping("/FinalUpdateChapter")
	public String FinalUpdateChapter(HttpServletRequest request, Map<String, List<ChapterModel>> map,
			Map<String, String> simpleMsg) {
		int chapterId = Integer.parseInt(request.getParameter("id"));
		String chapterName = request.getParameter("name");
		boolean b = chapterService.isFinalUpdate(chapterId, chapterName);
		if (b) {
			List<ChapterModel> list = chapterService.getChapterById(chapterId);
			map.put("singleChapter", list);

			simpleMsg.put("msg", "Record Update Success............");
		} else {
			List<ChapterModel> list = chapterService.getChapterById(chapterId);
			map.put("singleChapter", list);
			simpleMsg.put("msg", "Some problem in Record Updation...........");
		}
		return "SpecificChapterDetail";

	}

	@RequestMapping("/DeleteChapter")
	public String DeleteChapter(HttpServletRequest request, Map<String, List<CourseModel>> map,
			Map<String, String> msg) {
		int chapterId = Integer.parseInt(request.getParameter("chapterId"));
		boolean b = chapterService.isDeleteChapterById(chapterId);
		if (b) {
			List<CourseModel> list = courseService.getAllCourses();
			map.put("courseList", list);
			msg.put("msg", "Chapter Deleted Success...............");
		} else {
			List<CourseModel> list = courseService.getAllCourses();
			map.put("courseList", list);
			msg.put("msg", "Some Problem In Chapter Deletion...............");
		}
		return "ViewChapter";
	}
}