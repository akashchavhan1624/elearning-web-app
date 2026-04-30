package org.elearning.admin.service;

import java.io.File;
import java.util.List;
import org.elearning.admin.dao.*;
import org.elearning.admin.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service("assignmentService")
public class AssignmentServiceImpl implements AssignmentService {

	@Autowired
	AssignmentDao assignmentDao;

	@Override
	public boolean isAddAssignment(AssignmentModel assignmentModel) {
		return assignmentDao.isAddAssignment(assignmentModel);
	}

	@Override
	public boolean isAddBulkAssignment(BulkAssignmentUploadModel model, File file) {
		return assignmentDao.isAddBulkAssignment(model, file);
	}

	@Override
	public List<AssignmentModel> getAllAssignmentByTopicId(int topicId) {
		return assignmentDao.getAllAssignmentByTopicId(topicId);
	}

	@Override
	public AssignmentModel getAssignmentDetailById(int assignmentId) {
		return assignmentDao.getAssignmentDetailById(assignmentId);
	}

	@Override
	public boolean isFinalAssignmentUpdate(AssignmentModel model) {
		return assignmentDao.isFinalAssignmentUpdate(model);
	}

	@Override
	public boolean isDeleteAssigmentByUd(int assignmentId) {
		return assignmentDao.isDeleteAssigmentByUd(assignmentId);
	}

	@Override
	public String getVideoUrlByAssignmentId(int assignmentId) {
		return assignmentDao.getVideoUrlByAssignmentId(assignmentId);
	}
}