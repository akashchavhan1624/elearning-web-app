package org.elearning.website.model;

public class Video {

	private int videoId;
	private String title;
	private String description;
	private String url;
	private int topicId;

	public Video() {
		super();
	}

	public Video(int videoId, String title, String description, String url, int topicId) {
		super();
		this.videoId = videoId;
		this.title = title;
		this.description = description;
		this.url = url;
		this.topicId = topicId;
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

	public int getTopicId() {
		return topicId;
	}

	public void setTopicId(int topicId) {
		this.topicId = topicId;
	}

	@Override
	public String toString() {
		return "Video [videoId=" + videoId + ", title=" + title + ", description=" + description + ", url=" + url
				+ ", topicId=" + topicId + "]";
	}
}