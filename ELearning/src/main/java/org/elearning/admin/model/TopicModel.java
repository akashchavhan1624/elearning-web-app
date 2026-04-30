package org.elearning.admin.model;

public class TopicModel {

	private int topicId;
	private String topicName;
	private int videoId;
	private String title;
	private String description;
	private String url;
	private int chapterId;

	public TopicModel() {
		super();
	}

	public TopicModel(int topicId, String topicName, int videoId, String title, String description, String url,
			int chapterId) {
		super();
		this.topicId = topicId;
		this.topicName = topicName;
		this.videoId = videoId;
		this.title = title;
		this.description = description;
		this.url = url;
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

	public int getVideoId() {
		return videoId;
	}

	public void setVideoId(int videoId) {
		this.videoId = videoId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public int getChapterId() {
		return chapterId;
	}

	public void setChapterId(int chapterId) {
		this.chapterId = chapterId;
	}

	@Override
	public String toString() {
		return "TopicModel [topicId=" + topicId + ", topicName=" + topicName + ", videoId=" + videoId + ", title="
				+ title + ", description=" + description + ", url=" + url + ", chapterId=" + chapterId + "]";
	}
}