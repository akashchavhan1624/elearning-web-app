package org.elearning.admin.service;

import java.io.File;
import java.util.List;

import org.elearning.admin.model.*;

public interface AssignmentService {

	public boolean isAddAssignment(AssignmentModel assignmentModel);

	public boolean isAddBulkAssignment(BulkAssignmentUploadModel model, File file);

	public List<AssignmentModel> getAllAssignmentByTopicId(int topicId);

	public AssignmentModel getAssignmentDetailById(int assignmentId);

	public boolean isFinalAssignmentUpdate(AssignmentModel model);

	public boolean isDeleteAssigmentByUd(int assignmentId);

	public String getVideoUrlByAssignmentId(int assignmentId);
}