package org.elearning.admin.model;

public class InterviewModel {

	private int interviewQuestionId;
	private String question;
	private String description;
	private int topicId;

	public InterviewModel() {
		super();
	}

	public InterviewModel(int interviewQuestionId, String question, String description, int topicId) {
		super();
		this.interviewQuestionId = interviewQuestionId;
		this.question = question;
		this.description = description;
		this.topicId = topicId;
	}

	public int getInterviewQuestionId() {
		return interviewQuestionId;
	}

	public void setInterviewQuestionId(int interviewQuestionId) {
		this.interviewQuestionId = interviewQuestionId;
	}

	public String getQuestion() {
		return question;
	}

	public void setQuestion(String question) {
		this.question = question;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public int getTopicId() {
		return topicId;
	}

	public void setTopicId(int topicId) {
		this.topicId = topicId;
	}

	@Override
	public String toString() {
		return "InterviewModel [interviewQuestionId=" + interviewQuestionId + ", question=" + question
				+ ", description=" + description + ", topicId=" + topicId + "]";
	}
}