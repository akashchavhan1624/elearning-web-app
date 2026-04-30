package org.elearning.admin.model;

public class SingleInterviewModel {

	private int questionId;
	private String question;
	private String description;
	private int topicId;

	public SingleInterviewModel() {
		super();
	}

	public SingleInterviewModel(int questionId, String question, String description, int topicId) {
		super();
		this.questionId = questionId;
		this.question = question;
		this.description = description;
		this.topicId = topicId;
	}

	public int getQuestionId() {
		return questionId;
	}

	public void setQuestionId(int questionId) {
		this.questionId = questionId;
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
		return "SingleInterviewModel [questionId=" + questionId + ", question=" + question + ", description="
				+ description + ", topicId=" + topicId + "]";
	}
}