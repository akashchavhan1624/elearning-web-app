package org.elearning.admin.model;

import org.springframework.web.multipart.MultipartFile;

public class BulkUploadModel {

	private MultipartFile topicFile;
	private int chapterId;

	public BulkUploadModel() {
		super();
	}

	public BulkUploadModel(MultipartFile topicFile, int chapterId) {
		super();
		this.topicFile = topicFile;
		this.chapterId = chapterId;
	}

	public MultipartFile getTopicFile() {
		return topicFile;
	}

	public void setTopicFile(MultipartFile topicFile) {
		this.topicFile = topicFile;
	}

	public int getChapterId() {
		return chapterId;
	}

	public void setChapterId(int chapterId) {
		this.chapterId = chapterId;
	}

	@Override
	public String toString() {
		return "BulkUploadModel [topicFile=" + topicFile + ", chapterId=" + chapterId + "]";
	}
}