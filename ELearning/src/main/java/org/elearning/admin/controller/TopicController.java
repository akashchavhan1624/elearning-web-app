package org.elearning.admin.controller;

import org.elearning.admin.model.*;
import org.elearning.admin.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.*;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

@Controller
public class TopicController {

	@Autowired
	CourseService courseService;

	@Autowired
	TopicService topicService;

	@Autowired
	ChapterService chapterService;

	@RequestMapping("/NewTopic")
	public String NewTopic(Map<String, List<CourseModel>> m) {
		List<CourseModel> list = courseService.getAllCourses();
		m.put("courseList", list);
		return "NewTopic";
	}

	@RequestMapping("/FetchChapterCourseWise")
	@ResponseBody
	public String FetchChapterCourseWise(HttpServletRequest request) {

		String courseName = request.getParameter("cname");
		List<ChapterModel> list = topicService.getChapterByCourseName(courseName);
		Iterator<ChapterModel> iterator = list.iterator();
		String tabledata = "<table class='table table-bordered table-striped example1'><thead><tr><th>Chapter Id</th>"
				+ "<th>Chapter Name</th>" + "<th>Bulk Topic Add</th>" + "<th>Single Topic Add</th>"
				+ "</tr></thead><tbody>";
		int count = 0;
		if (iterator.hasNext()) {
			while (iterator.hasNext()) {
				ChapterModel model = (ChapterModel) iterator.next();
				int chapterId = model.getChapterId();
				tabledata = tabledata + "<tr><td>" + (++count) + "</td><td>" + model.getChapterName()
						+ "</td><td><a href='AddBulkTopic?chapterId=" + chapterId
						+ "'>Add Bulk Topic</td><td><a href='AddSingleTopic?chapterId=" + chapterId
						+ "'>Add Single Topic</a></td></tr>";
			}

		} else {
			tabledata = tabledata + " <tr><td colspan=7 align='center' class='color'>No Data Found</td></tr>"
					+ "</tbody></table>";
		}
		return tabledata;

	}

	@RequestMapping("/FetchChapterCourseWiseList")
	@ResponseBody
	public String FetchChapterCourseWiseList(HttpServletRequest request) {

		String courseName = request.getParameter("cname");
		List<ChapterModel> list = topicService.getChapterByCourseName(courseName);
		Iterator<ChapterModel> iterator = list.iterator();
		String tabledata = "<select class='form-control select2' placeholder='Select' name='chapterName' id='ChapterId' style='width:100%'><option value='' selected disabled>Select Chapter</option>";
		if (iterator.hasNext()) {
			while (iterator.hasNext()) {
				ChapterModel model = (ChapterModel) iterator.next();
				model.getChapterId();
				String chapterName = model.getChapterName();
				tabledata = tabledata + "<option value='" + chapterName + "'>" + chapterName + "</option>";
			}

		} else {
			tabledata = tabledata + "<option value='No Record Found'>No Record Found</option>";
		}
		return tabledata;

	}

	@RequestMapping("/AddBulkTopic")
	public String AddBulkTopic(HttpServletRequest request, Map<String, String> map) {
		map.put("chapterId", request.getParameter("chapterId"));
		return "AddBulkTopic";
	}

	@RequestMapping("/saveSingleTopic")
	public String saveSingleTopic(TopicModel model, Map<String, String> map) {
		boolean b = topicService.isAddTopic(model);

		if (b) {
			map.put("msg", "Topic Added Successfully................");
		} else {
			map.put("msg", "Some problem is there......................");
		}
		return "AddSingleTopic";

	}

	@RequestMapping("/AddSingleTopic")
	public String AddSingleTopic(HttpServletRequest request, Map<String, String> map) {
		map.put("chapterId", request.getParameter("chapterId"));
		return "AddSingleTopic";
	}

	@RequestMapping("/SaveBulkTopic")
	public String saveBulkTopic(BulkUploadModel topicModel, HttpSession session, Map<String, String> map) {
		ServletContext context = session.getServletContext();
		String path = context.getRealPath("/");
		MultipartFile multipartFile = topicModel.getTopicFile();
		String filename = multipartFile.getOriginalFilename();
		String cpath = path + "resources/data/topic/" + filename;
		File topicFile = new File(cpath);

		boolean b = false;
		try {
			multipartFile.transferTo(topicFile);
			b = topicService.isAddBulkTopic(topicModel, topicFile);
			if (b) {
				map.put("msg", "Topic Uploaded Successfully.................");

			} else {
				map.put("msg", "Some problem occur in topic adding");
			}
		} catch (Exception ex) {
			map.put("msg", ex.toString());
		}
		return "AddBulkTopic";
	}

	@RequestMapping("/ViewTopic")
	public String ViewTopic(Map<String, List<CourseModel>> m) {
		List<CourseModel> list = courseService.getAllCourses();
		m.put("courseList", list);

		return "ViewTopic";
	}

	@RequestMapping("/FetchChapterWiseTopicList")
	@ResponseBody
	public String FetchChapterWiseTopicList(HttpServletRequest request) {

		String chapterName = request.getParameter("cname");
		List<TopicModel> list = topicService.getTopicListByChpaterName(chapterName);
		Iterator<TopicModel> iterator = list.iterator();
		String tabledata = "<table class='table table-bordered table-striped example1'><thead><tr><th>Topic Name</th>"
				+ "<th>Topic Description</th><th>View Details</th>" + "</tr></thead><tbody>";
		if (iterator.hasNext()) {
			while (iterator.hasNext()) {
				TopicModel model = (TopicModel) iterator.next();
				String topicName = model.getTopicName();
				model.getTitle();
				String topicDesc = model.getDescription();
				model.getUrl();
				int topicId = model.getTopicId();
				tabledata = tabledata + "<tr><td>" + topicName + "</t><td>" + topicDesc
						+ "<td><a href='SpecificTopicDetail?topicId=" + topicId + "'>View Detail</a></td></tr>";
			}

		} else {
			tabledata = tabledata + " <tr><td colspan=4 align='center' class='color'>No Data Found</td></tr>"
					+ "</tbody></table>";
		}
		return tabledata;

	}

	@RequestMapping("/SpecificTopicDetail")
	public String SpecificTopicDetail(HttpServletRequest request, Map<String, List<TopicModel>> map) {
		int topicId = Integer.parseInt(request.getParameter("topicId"));
		List<TopicModel> singleTopic = topicService.getTopicByTopicId(topicId);
		map.put("singleTopic", singleTopic);

		return "SpecificTopicDetail";
	}

	@RequestMapping("/UpdateTopic")
	public String UpdateTopic(HttpServletRequest request, Map<String, List<TopicModel>> map) {
		int topicId = Integer.parseInt(request.getParameter("topicId"));
		List<TopicModel> singleTopic = topicService.getTopicByTopicId(topicId);
		map.put("singleTopic", singleTopic);
		return "UpdateTopic";
	}

	@RequestMapping("/FinalTopicUpdate")
	public String FinalUpdateTopic(TopicModel topicModel, Map<String, List<TopicModel>> map) {
		topicService.isFinalUpdate(topicModel);

		int topicId = topicModel.getTopicId();
		List<TopicModel> singleTopic = topicService.getTopicByTopicId(topicId);
		map.put("singleTopic", singleTopic);

		return "SpecificTopicDetail";
	}

	@RequestMapping("/DeleteTopic")
	public String DeleteTopic(HttpServletRequest request, Map<String, String> msg, Map<String, List<CourseModel>> map) {
		int topicId = Integer.parseInt(request.getParameter("topicId"));
		boolean b = topicService.isFinalDelete(topicId);
		if (b) {
			List<CourseModel> list = courseService.getAllCourses();
			map.put("courseList", list);
			msg.put("msg", "Topic Deleted Success.............");
		} else {
			List<CourseModel> list = courseService.getAllCourses();
			map.put("courseList", list);
			msg.put("msg", "Some Problem in Topic Deleted................");
		}
		return "ViewTopic";
	}
}