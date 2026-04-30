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
public class InterviewController {

	@Autowired
	CourseService courseService;

	@Autowired
	TopicService topicService;

	@Autowired
	InterviewService interviewService;

	@RequestMapping("/NewInterviewQuestion")
	public String AddInterviewQuestion(Map<String, List<CourseModel>> map) {
		List<CourseModel> list = courseService.getAllCourses();
		map.put("courseList", list);

		return "NewInterviewQuestion";
	}

	@RequestMapping("/FetchChapterWiseTopicListForInterview")
	@ResponseBody
	public String FetchChapterWiseTopicListForAssign(HttpServletRequest request) {

		String chapterName = request.getParameter("cname");
		List<TopicModel> list = topicService.getTopicListByChpaterName(chapterName);
		Iterator<TopicModel> iterator = list.iterator();
		String tabledata = "<table class='table table-bordered table-striped example1'><thead><tr><th>Topic Id</th><th>Topic Name</th>"
				+ "<th>Add Bulk Interview Question</th><th>Add Single Interview Question</th>" + "</tr></thead><tbody>";
		if (iterator.hasNext()) {
			while (iterator.hasNext()) {
				TopicModel model = (TopicModel) iterator.next();
				String topicName = model.getTopicName();
				model.getTitle();
				model.getDescription();
				model.getUrl();
				int topicId = model.getTopicId();
				tabledata = tabledata + "<tr><td>" + topicId + "</td><td>" + topicName
						+ "</td><td><a href='AddBulkInterviewQuestion?topicId=" + topicId
						+ "'>Add Bulk Interview Question</a><td><a href='AddSingleInterviewQuestion?topicId=" + topicId
						+ "'>Add Single Interview Question</td></tr>";
			}

		} else {
			tabledata = tabledata + " <tr><td colspan=4 align='center' class='color'>No Data Found</td></tr>"
					+ "</tbody></table>";
		}
		return tabledata;

	}

	@RequestMapping("/FetchChapterWiseTopicListForInterviewQuestionView")
	@ResponseBody
	public String FetchChapterWiseTopicListForInterviewQuestionView(HttpServletRequest request) {

		String chapterName = request.getParameter("cname");
		List<TopicModel> list = topicService.getTopicListByChpaterName(chapterName);
		Iterator<TopicModel> iterator = list.iterator();
		String tabledata = "<table class='table table-bordered table-striped example1'><thead><tr><th>Topic Id</th><th>Topic Name</th>"
				+ "<th>View All Interview Question</th></tr></thead><tbody>";
		if (iterator.hasNext()) {
			while (iterator.hasNext()) {
				TopicModel model = (TopicModel) iterator.next();
				String topicName = model.getTopicName();
				model.getTitle();
				model.getDescription();
				model.getUrl();
				int topicId = model.getTopicId();
				tabledata = tabledata + "<tr><td>" + topicId + "</td><td>" + topicName
						+ "</t><td><a href='ViewInterviewQuestionDetail?topicId=" + topicId
						+ "'>View All Interview Question</a></td></tr>";
			}

		} else {
			tabledata = tabledata + " <tr><td colspan=4 align='center' class='color'>No Data Found</td></tr>"
					+ "</tbody></table>";
		}
		return tabledata;

	}

	@RequestMapping("/AddSingleInterviewQuestion")
	public String AddSingleInterviewQuestion(HttpServletRequest request, Map<String, Integer> map) {
		int topicId = Integer.parseInt(request.getParameter("topicId"));
		map.put("topicId", topicId);
		return "AddSingleInterviewQuestion";
	}

	@RequestMapping("/SaveSingleInterviewQuestion")
	public String SaveSingleInterviewQuestion(SingleInterviewModel model, Map<String, Comparable<?>> map) {
		int topicId = model.getTopicId();
		map.put("topicId", topicId);

		boolean b = interviewService.isAddInterviewService(model);
		if (b) {
			map.put("msg", "New Interview Question Added Successfully..................");
		} else {
			map.put("msg", "Some problem in New Interview Question Adding");
		}
		return "AddSingleInterviewQuestion";

	}

	@RequestMapping("/AddBulkInterviewQuestion")
	public String AddBulkInterviewQuestion(HttpServletRequest request, Map<String, Integer> map) {
		int topicId = Integer.parseInt(request.getParameter("topicId"));
		map.put("topicId", topicId);
		return "AddBulkInterviewQuestion";
	}

	@RequestMapping("/SaveBulkInterviewQuestion")
	public String SaveBulkInterviewQuestion(BulkInterviewUploadModel model, HttpSession session,
			Map<String, String> map) {
		ServletContext context = session.getServletContext();
		String path = context.getRealPath("/");
		MultipartFile multipartFile = model.getInterviewFile();
		String filename = multipartFile.getOriginalFilename();
		String cpath = path + "resources/data/interview/" + filename;
		File interviewFile = new File(cpath);

		boolean b = false;
		try {
			multipartFile.transferTo(interviewFile);
			b = interviewService.isAddBulkInterview(model, interviewFile);
			if (b) {
				map.put("msg", "Interview Question Uploaded Successfully.................");
			} else {
				map.put("msg", "Some problem in Interview Question Adding");
			}
		} catch (Exception ex) {
			map.put("msg", ex.toString());
		}
		return "SaveBulkInterviewQuestion";
	}

	@RequestMapping("/ViewInterviewQuestion")
	public String ViewInterviewQuestion(Map<String, List<CourseModel>> map) {
		List<CourseModel> list = courseService.getAllCourses();
		map.put("courseList", list);

		return "ViewInterviewQuestion";
	}

	@RequestMapping("/ViewInterviewQuestionDetail")
	public String ViewInterviewQuestionDetail(HttpServletRequest request, Map<String, List<InterviewModel>> map) {
		int topicId = Integer.parseInt(request.getParameter("topicId"));
		List<InterviewModel> listInterview = interviewService.getAllInterviewByTopicId(topicId);
		map.put("listInterview", listInterview);
		return "ViewInterviewQuestionDetail";
	}

	@RequestMapping("/SpecificInterviewQuestionDetail")
	public String SpecificInterviewQuestionDetail(HttpServletRequest request, Map<String, Object> map) {
		int topicId = Integer.parseInt(request.getParameter("topicId"));
		int interviewId = Integer.parseInt(request.getParameter("interviewId"));

		InterviewModel model = interviewService.getInterviewQuestionDetailById(interviewId);
		String topicName = topicService.getTopicNameById(topicId);
		map.put("interviewDetail", model);
		map.put("topicName", topicName);
		return "SpecificInterviewQuestionDetail";
	}

	@RequestMapping("/UpdateInterviewQuestion")
	public String UpdateInterviewQuestion(HttpServletRequest request, Map<String, Object> map) {
		int interviewId = Integer.parseInt(request.getParameter("interviewId").trim());
		int topicId = Integer.parseInt(request.getParameter("topicId").trim());
		InterviewModel model = interviewService.getInterviewQuestionDetailById(interviewId);
		String topicName = topicService.getTopicNameById(topicId);
		map.put("topicName", topicName);
		map.put("interviewDetail", model);

		return "UpdateInterviewQuestion";
	}

	@RequestMapping("/FinalUpadateInterviewQuestion")
	public String FinalUpadateInterviewQuestion(InterviewModel interviewModel, Map<String, Object> map) {
		int topicId = interviewModel.getTopicId();
		int interviewId = interviewModel.getInterviewQuestionId();
		boolean b = interviewService.isFinalUpadateInterviewQuestion(interviewModel);
		if (b) {
			InterviewModel model = interviewService.getInterviewQuestionDetailById(interviewId);
			String topicName = topicService.getTopicNameById(topicId);
			map.put("interviewDetail", model);
			map.put("topicName", topicName);
			map.put("msg", "Interview Question Updated Successfully..................");
		} else {
			map.put("msg", "Some problem in Interview Quetion Update");
		}
		return "SpecificInterviewQuestionDetail";

	}

	@RequestMapping("/DeleteInterviewQuestion")
	public String DeleteInterviewQuestion(HttpServletRequest request, Map<String, String> map) {
		int interviewId = Integer.parseInt(request.getParameter("interviewId").trim());
		boolean b = interviewService.isDeleteInterviewQuestionById(interviewId);
		if (b) {
			map.put("msg", "Interview Question Deleted Successfully..............");
		} else {
			map.put("msg", "Interview Question Deletion Failed.....................");
		}
		return "DeleteInterviewQuestion";
	}
}