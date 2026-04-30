package org.elearning.admin.model;

import org.springframework.web.multipart.MultipartFile;

public class BulkPracticeQuestionUploadModel {

	private MultipartFile practiceFile;
	private int topicId;

	public BulkPracticeQuestionUploadModel() {
		super();
	}

	public BulkPracticeQuestionUploadModel(MultipartFile practiceFile, int topicId) {
		super();
		this.practiceFile = practiceFile;
		this.topicId = topicId;
	}

	public MultipartFile getPracticeFile() {
		return practiceFile;
	}

	public void setPracticeFile(MultipartFile practiceFile) {
		this.practiceFile = practiceFile;
	}

	public int getTopicId() {
		return topicId;
	}

	public void setTopicId(int topicId) {
		this.topicId = topicId;
	}

	@Override
	public String toString() {
		return "BulkPracticeQuestionUploadModel [practiceFile=" + practiceFile + ", topicId=" + topicId + "]";
	}
}