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
public class AssignmentController {

	@Autowired
	CourseService courseService;

	@Autowired
	TopicService topicService;

	@Autowired
	AssignmentService assignmentService;

	@RequestMapping("/NewAssignment")
	public String NewAssignment(Map<String, List<CourseModel>> map) {
		List<CourseModel> list = courseService.getAllCourses();
		map.put("courseList", list);

		return "NewAssignment";
	}

	@RequestMapping("/FetchChapterWiseTopicListForAssign")
	@ResponseBody
	public String FetchChapterWiseTopicListForAssign(HttpServletRequest request) {

		String chapterName = request.getParameter("cname");
		List<TopicModel> list = topicService.getTopicListByChpaterName(chapterName);
		Iterator<TopicModel> iterator = list.iterator();
		String tabledata = "<table class='table table-bordered table-striped example1'><thead><tr><th>Topic Id</th><th>Topic Name</th>"
				+ "<th>Add Bulk Assignment</th><th>Add Single Assignment</th>" + "</tr></thead><tbody>";

		if (iterator.hasNext()) {
			while (iterator.hasNext()) {
				TopicModel model = (TopicModel) iterator.next();
				String topicName = model.getTopicName();
				model.getTitle();
				model.getDescription();
				model.getUrl();
				int topicId = model.getTopicId();
				tabledata = tabledata + "<tr><td>" + topicId + "</td><td>" + topicName
						+ "</td><td><a href='AddBulkAssignment?topicId=" + topicId
						+ "'>Add Bulk Assignment</a><td><a href='AddSingleAssignment?topicId=" + topicId
						+ "'>Add Single Assignment</td></tr>";
			}
		} else {
			tabledata = tabledata + " <tr><td colspan=4 align='center' class='color'>No Data Found</td></tr>"
					+ "</tbody></table>";
		}
		return tabledata;
	}

	@RequestMapping("/FetchChapterWiseTopicListForAssignView")
	@ResponseBody
	public String FetchChapterWiseTopicListForAssignView(HttpServletRequest request) {

		String chapterName = request.getParameter("cname");
		List<TopicModel> list = topicService.getTopicListByChpaterName(chapterName);
		Iterator<TopicModel> iterator = list.iterator();
		String tabledata = "<table class='table table-bordered table-striped example1'><thead><tr><th>Topic Id</th><th>Topic Name</th>"
				+ "<th>View All Assignment</th></tr></thead><tbody>";
		if (iterator.hasNext()) {
			while (iterator.hasNext()) {
				TopicModel model = (TopicModel) iterator.next();
				String topicName = model.getTopicName();
				model.getTitle();
				model.getDescription();
				model.getUrl();
				int topicId = model.getTopicId();
				tabledata = tabledata + "<tr><td>" + topicId + "</td><td>" + topicName
						+ "</t><td><a href='ViewAssignmentDetail?topicId=" + topicId
						+ "'>View All Assignment</a></td></tr>";
			}

		} else {
			tabledata = tabledata + " <tr><td colspan=4 align='center' class='color'>No Data Found</td></tr>"
					+ "</tbody></table>";
		}
		return tabledata;

	}

	@RequestMapping("/AddSingleAssignment")
	public String AddSingleAssignment(HttpServletRequest request, Map<String, Integer> map) {
		int topicId = Integer.parseInt(request.getParameter("topicId"));

		map.put("topicId", topicId);
		return "AddSingleAssignment";
	}

	@RequestMapping("/SaveAssignment")
	public String SaveAssignemnt(AssignmentModel model, Map<String, Comparable<?>> map) {
		boolean b = assignmentService.isAddAssignment(model);
		int topicId = model.getTopicId();
		map.put("topicId", topicId);

		if (b) {
			map.put("msg", "Assignment Added Successfully...............");
		} else {
			map.put("msg", "Assignment Not Added .......................");
		}
		return "AddSingleAssignment";
	}

	@RequestMapping("/AddBulkAssignment")
	public String AddBulkAssignment(HttpServletRequest request, Map<String, Integer> map) {
		int topicId = Integer.parseInt(request.getParameter("topicId"));

		map.put("topicId", topicId);
		return "AddBulkAssignment";
	}

	@RequestMapping("/SaveBulkAssignment")
	public String SaveBulkAssignment(HttpServletRequest request, Map<String, Comparable<?>> map,
			BulkAssignmentUploadModel model, HttpSession session) {
		int topicId = Integer.parseInt(request.getParameter("topicId"));
		model.getTopicId();
		ServletContext context = session.getServletContext();
		String path = context.getRealPath("/");
		MultipartFile multipartFile = model.getAssignmentFile();
		String filename = multipartFile.getOriginalFilename();
		String cpath = path + "resources/data/assignment/" + filename;
		File assignmentFile = new File(cpath);

		boolean b = false;
		try {
			multipartFile.transferTo(assignmentFile);
			b = assignmentService.isAddBulkAssignment(model, assignmentFile);
			if (b) {
				map.put("msg", "Assignment Uploaded Successfully.................");

			} else {
				map.put("msg", "Some problem occur in Assignment Adding");
			}
		} catch (Exception ex) {
			map.put("msg", ex.toString());
		}
		map.put("assignmentId", topicId);
		return "AddBulkAssignment";
	}

	@RequestMapping("/ViewAssignment")
	public String ViewAssignment(Map<String, List<CourseModel>> map) {
		List<CourseModel> list = courseService.getAllCourses();
		map.put("courseList", list);

		return "ViewAssignment";
	}

	@RequestMapping("/ViewAssignmentDetail")
	public String ViewAssignmentDetail(HttpServletRequest request, Map<String, List<AssignmentModel>> map) {
		int topicId = Integer.parseInt(request.getParameter("topicId"));
		List<AssignmentModel> listAssignment = assignmentService.getAllAssignmentByTopicId(topicId);
		map.put("listAssignment", listAssignment);
		return "ViewAssignmentDetail";
	}

	@RequestMapping("/SpecificAssignmentDetail")
	public String SpecificAssignmentDetail(HttpServletRequest request, Map<String, Object> map) {
		int topicId = Integer.parseInt(request.getParameter("topicId"));
		int assignmentId = Integer.parseInt(request.getParameter("assignmentId"));

		AssignmentModel model = assignmentService.getAssignmentDetailById(assignmentId);
		String topicName = topicService.getTopicNameById(topicId);
		map.put("assignmentDetail", model);
		map.put("topicName", topicName);
		return "SpecificAssignmentDetail";
	}

	@RequestMapping("/UpdateAssignment")
	public String UpdateAssignment(HttpServletRequest request, Map<String, Object> map) {
		int assignmentId = Integer.parseInt(request.getParameter("assignmentId").trim());
		int topicId = Integer.parseInt(request.getParameter("topicId").trim());
		AssignmentModel model = assignmentService.getAssignmentDetailById(assignmentId);
		String topicName = topicService.getTopicNameById(topicId);
		map.put("topicName", topicName);
		map.put("assignmentDetail", model);

		return "UpdateAssignment";
	}

	@RequestMapping("/FinalUpadateAssignment")
	public String FinalUpdateAssignment(AssignmentModel assignmentModel, Map<String, Object> map) {
		int topicId = assignmentModel.getTopicId();
		int assignmentId = assignmentModel.getAssignmentId();
		boolean b = assignmentService.isFinalAssignmentUpdate(assignmentModel);
		if (b) {
			AssignmentModel model = assignmentService.getAssignmentDetailById(assignmentId);
			String topicName = topicService.getTopicNameById(topicId);
			map.put("assignmentDetail", model);
			map.put("topicName", topicName);
			map.put("msg", "Assignment Updated Successfully..................");
		} else {
			map.put("msg", "Some problem in Assignment Update");
		}
		return "SpecificAssignmentDetail";

	}

	@RequestMapping("/DeleteAssignment")
	public String DeleteAssignment(HttpServletRequest request, Map<String, String> map) {
		int assignmentId = Integer.parseInt(request.getParameter("assignmentId").trim());
		boolean b = assignmentService.isDeleteAssigmentByUd(assignmentId);
		if (b) {
			map.put("msg", "Assignment Deleted Successfully..............");
		} else {
			map.put("msg", "Assignment Deletion Failed.....................");
		}
		return "DeleteAssignment";
	}
}
