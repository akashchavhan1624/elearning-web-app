package org.elearning.admin.model;

import org.springframework.web.multipart.MultipartFile;

public class BulkInterviewUploadModel {

	private MultipartFile interviewFile;
	private int topicId;
	private int questionId;

	public BulkInterviewUploadModel() {
		super();
	}

	public BulkInterviewUploadModel(MultipartFile interviewFile, int topicId, int questionId) {
		super();
		this.interviewFile = interviewFile;
		this.topicId = topicId;
		this.questionId = questionId;
	}

	public MultipartFile getInterviewFile() {
		return interviewFile;
	}

	public void setInterviewFile(MultipartFile interviewFile) {
		this.interviewFile = interviewFile;
	}

	public int getTopicId() {
		return topicId;
	}

	public void setTopicId(int topicId) {
		this.topicId = topicId;
	}

	public int getQuestionId() {
		return questionId;
	}

	public void setQuestionId(int questionId) {
		this.questionId = questionId;
	}

	@Override
	public String toString() {
		return "BulkInterviewUploadModel [interviewFile=" + interviewFile + ", topicId=" + topicId + ", questionId="
				+ questionId + "]";
	}
}