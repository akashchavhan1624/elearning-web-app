package org.elearning.admin.model;

import org.springframework.web.multipart.MultipartFile;

public class BulkAssignmentUploadModel {

	private MultipartFile assignmentFile;
	private int topicId;

	public BulkAssignmentUploadModel() {
		super();
	}

	public BulkAssignmentUploadModel(MultipartFile assignmentFile, int topicId) {
		super();
		this.assignmentFile = assignmentFile;
		this.topicId = topicId;
	}

	public MultipartFile getAssignmentFile() {
		return assignmentFile;
	}

	public void setAssignmentFile(MultipartFile assignmentFile) {
		this.assignmentFile = assignmentFile;
	}

	public int getTopicId() {
		return topicId;
	}

	public void setTopicId(int topicId) {
		this.topicId = topicId;
	}

	@Override
	public String toString() {
		return "BulkAssignmentUploadModel [assignmentFile=" + assignmentFile + ", topicId=" + topicId + "]";
	}
}