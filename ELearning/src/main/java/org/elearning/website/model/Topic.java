package org.elearning.website.model;

public class Topic {

	private int topicId;
	private String topicName;
	private int chapterId;

	public Topic() {
		super();
	}

	public Topic(int topicId, String topicName, int chapterId) {
		super();
		this.topicId = topicId;
		this.topicName = topicName;
		this.chapterId = chapterId;
	}

	public int getTopicId() {
		return topicId;
	}

	public void setTopicId(int topicId) {
		this.topicId = topicId;
	}

	public String getTopicName() {
		return topicName;
	}

	public void setTopicName(String topicName) {
		this.topicName = topicName;
	}

	public int getChapterId() {
		return chapterId;
	}

	public void setChapterId(int chapterId) {
		this.chapterId = chapterId;
	}
}