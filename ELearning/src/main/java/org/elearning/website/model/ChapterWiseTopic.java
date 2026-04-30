package org.elearning.website.model;

import java.util.List;

public class ChapterWiseTopic {

	private Chapter chapter;
	private List<Topic> topics;

	public ChapterWiseTopic() {
		super();
	}

	public ChapterWiseTopic(Chapter chapter, List<Topic> topics) {
		super();
		this.chapter = chapter;
		this.topics = topics;
	}

	public Chapter getChapter() {
		return chapter;
	}

	public void setChapter(Chapter chapter) {
		this.chapter = chapter;
	}

	public List<Topic> getTopics() {
		return topics;
	}

	public void setTopics(List<Topic> topics) {
		this.topics = topics;
	}

	@Override
	public String toString() {
		return "ChapterWiseTopics [chapter=" + chapter + ", topics=" + topics + "]";
	}
}