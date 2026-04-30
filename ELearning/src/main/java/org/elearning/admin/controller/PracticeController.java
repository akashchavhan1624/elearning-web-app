package org.elearning.admin.controller;

import java.io.File;
import java.util.Iterator;
import java.util.List;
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

@Controller
public class PracticeController {

	@Autowired
	CourseService courseService;

	@Autowired
	TopicService topicService;

	@Autowired
	PracticeQuestionService practiceQuestionService;

	@RequestMapping("/NewPracticeQuestion")
	public String AddPracticeQuestion(Map<String, List<CourseModel>> map) {
		List<CourseModel> list = courseService.getAllCourses();
		map.put("courseList", list);

		return "NewPracticeQuestion";
	}

	@RequestMapping("/FetchChapterWiseTopicListForPracticeQuestion")
	@ResponseBody
	public String FetchChapterWiseTopicListForPracticeQuestion(HttpServletRequest request) {

		String chapterName = request.getParameter("cname");
		List<TopicModel> list = topicService.getTopicListByChpaterName(chapterName);
		Iterator<TopicModel> iterator = list.iterator();
		String tabledata = "<table class='table table-bordered table-striped example1'><thead><tr><th>Topic Id</th><th>Topic Name</th>"
				+ "<th>Add Bulk Practice Question</th><th>Add Single Practice Question</th>" + "</tr></thead><tbody>";
		if (iterator.hasNext()) {
			while (iterator.hasNext()) {
				TopicModel model = (TopicModel) iterator.next();
				String topicName = model.getTopicName();
				model.getTitle();
				model.getDescription();
				model.getUrl();
				int topicId = model.getTopicId();
				tabledata = tabledata + "<tr><td>" + topicId + "</td><td>" + topicName
						+ "</td><td><a href='AddBulkPracticeQuestion?topicId=" + topicId
						+ "'>Add Bulk Practice Question</a><td><a href='AddSinglePracticeQuestion?topicId=" + topicId
						+ "'>Add Single Practice Question</td></tr>";
			}

		} else {
			tabledata = tabledata + " <tr><td colspan=4 align='center' class='color'>No Data Found</td></tr>"
					+ "</tbody></table>";
		}
		return tabledata;
	}

	@RequestMapping("/FetchChapterWiseTopicListForPracticeQuestionView")
	@ResponseBody
	public String FetchChapterWiseTopicListForPracticeQuestionView(HttpServletRequest request) {

		String chapterName = request.getParameter("cname");
		List<TopicModel> list = topicService.getTopicListByChpaterName(chapterName);
		Iterator<TopicModel> iterator = list.iterator();
		String tabledata = "<table class='table table-bordered table-striped example1'><thead><tr><th>Topic Id</th><th>Topic Name</th>"
				+ "<th>View All Practice Question</th></tr></thead><tbody>";
		if (iterator.hasNext()) {
			while (iterator.hasNext()) {
				TopicModel model = (TopicModel) iterator.next();
				String topicName = model.getTopicName();
				model.getTitle();
				model.getDescription();
				model.getUrl();
				int topicId = model.getTopicId();
				tabledata = tabledata + "<tr><td>" + topicId + "</td><td>" + topicName
						+ "</td><td><a href='ViewPracticeQuestionDetail?topicId=" + topicId
						+ "'>View All Practice Question</a></td></tr>";
			}

		} else {
			tabledata = tabledata + " <tr><td colspan=4 align='center' class='color'>No Data Found</td></tr>"
					+ "</tbody></table>";
		}
		return tabledata;

	}

	@RequestMapping("/AddSinglePracticeQuestion")
	public String AddSinglePracticeQuestion(HttpServletRequest request, Map<String, Integer> map) {
		int topicId = Integer.parseInt(request.getParameter("topicId"));
		map.put("topicId", topicId);
		return "AddSinglePracticeQuestion";
	}

	@RequestMapping("/SaveSinglePracticeQuestion")
	public String SaveSinglePracticeQuestion(PracticeQuestionModel model, Map<String, Comparable<?>> map) {
		int topicId = model.getTopicId();

		boolean b = practiceQuestionService.isAddPracticeQuestion(model);
		if (b) {
			map.put("msg", "Practice Test Question Added Successfully.................");
		} else {
			map.put("msg", "Some problem in Practice Test Adding.......................");
		}
		map.put("topicId", topicId);
		return "AddSinglePracticeQuestion";
	}

	@RequestMapping("/AddBulkPracticeQuestion")
	public String AddBulkPracticeQuestion(HttpServletRequest request, Map<String, Integer> map) {
		int topicId = Integer.parseInt(request.getParameter("topicId"));
		map.put("topicId", topicId);
		return "AddBulkPracticeQuestion";
	}

	@RequestMapping("/SaveBulkPracticeQuestion")
	public String SaveBulkPracticeQuestion(BulkPracticeQuestionUploadModel model, HttpSession session,
			Map<String, String> map) {
		ServletContext context = session.getServletContext();
		String path = context.getRealPath("/");
		MultipartFile multipartFile = model.getPracticeFile();
		String filename = multipartFile.getOriginalFilename();
		String cpath = path + "resources/data/practice/" + filename;
		File practiceFile = new File(cpath);

		boolean b = false;
		try {
			multipartFile.transferTo(practiceFile);
			b = practiceQuestionService.isAddBulkPracticeQuestion(model, practiceFile);
			if (b) {
				map.put("msg", "Practice Question Uploaded Successfully.................");
			} else {
				map.put("msg", "Some problem in Practice Question Uploading");
			}
		} catch (Exception ex) {
			map.put("msg", ex.toString());
		}

		return "SaveBulkPracticeQuestion";
	}

	@RequestMapping("/ViewPracticeQuestion")
	public String ViewPracticeQuestion(Map<String, List<CourseModel>> map) {
		List<CourseModel> list = courseService.getAllCourses();
		map.put("courseList", list);

		return "ViewPracticeQuestion";
	}

	@RequestMapping("/ViewPracticeQuestionDetail")
	public String ViewPracticeQuestionDetail(HttpServletRequest request, Map<String, List<PracticeQuestionModel>> map) {
		int topicId = Integer.parseInt(request.getParameter("topicId"));
		List<PracticeQuestionModel> listPractice = practiceQuestionService.getAllPracticeQuestionByTopicId(topicId);
		map.put("listPractice", listPractice);
		return "ViewPracticeQuestionDetail";
	}

	@RequestMapping("/SpecificPracticeQuestionDetail")
	public String SpecificPracticeQuestionDetail(HttpServletRequest request, Map<String, Object> map) {
		int topicId = Integer.parseInt(request.getParameter("topicId"));
		int practiceId = Integer.parseInt(request.getParameter("practiceId"));

		PracticeQuestionModel model = practiceQuestionService.getPracticeQuestionDetailById(practiceId);
		String topicName = topicService.getTopicNameById(topicId);
		map.put("practiceDetail", model);
		map.put("topicName", topicName);
		return "SpecificPracticeQuestionDetail";
	}

	@RequestMapping("/UpdatePracticeQuestion")
	public String UpdatePracticeQuestion(HttpServletRequest request, Map<String, Object> map) {
		int practiceId = Integer.parseInt(request.getParameter("practiceId").trim());
		int topicId = Integer.parseInt(request.getParameter("topicId").trim());
		PracticeQuestionModel model = practiceQuestionService.getPracticeQuestionDetailById(practiceId);
		String topicName = topicService.getTopicNameById(topicId);
		map.put("topicName", topicName);
		map.put("practiceDetail", model);

		return "UpdatePracticeQuestion";
	}

	@RequestMapping("/FinalUpadatePracticeQuestion")
	public String FinalUpadatePracticeQuestion(PracticeQuestionModel practiceQuestionModel, Map<String, Object> map) {
		int topicId = practiceQuestionModel.getTopicId();
		int practiceId = practiceQuestionModel.getPracticeTestId();
		boolean b = practiceQuestionService.isFinalUpadatePracticeQuestion(practiceQuestionModel);
		if (b) {
			PracticeQuestionModel model = practiceQuestionService.getPracticeQuestionDetailById(practiceId);
			String topicName = topicService.getTopicNameById(topicId);
			map.put("practiceDetail", model);
			map.put("topicName", topicName);
			map.put("msg", "Practice Question Updated Successfully..................");
		} else {
			map.put("msg", "Some problem in Practice Quetion Update");
		}
		return "SpecificPracticeQuestionDetail";

	}

	@RequestMapping("/DeletePracticeQuestion")
	public String DeletePracticeQuestion(HttpServletRequest request, Map<String, String> map) {
		int practiceId = Integer.parseInt(request.getParameter("practiceId").trim());
		boolean b = practiceQuestionService.isDeletePracticeQuestionById(practiceId);
		if (b) {
			map.put("msg", "Practice Question Deleted Successfully..............");
		} else {
			map.put("msg", "Practice Question Deletion Failed.....................");
		}
		return "DeletePracticeQuestion";
	}
}