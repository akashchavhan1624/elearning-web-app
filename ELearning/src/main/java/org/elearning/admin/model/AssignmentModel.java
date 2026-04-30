package org.elearning.admin.model;

public class AssignmentModel {

	private int assignmentId;
	private String question;
	private String type;
	private String description;
	private int topicId;

	public AssignmentModel() {
		super();
	}

	public AssignmentModel(int assignmentId, String question, String type, String description, int topicId) {
		super();
		this.assignmentId = assignmentId;
		this.question = question;
		this.type = type;
		this.description = description;
		this.topicId = topicId;
	}

	public int getAssignmentId() {
		return assignmentId;
	}

	public void setAssignmentId(int assignmentId) {
		this.assignmentId = assignmentId;
	}

	public String getQuestion() {
		return question;
	}

	public void setQuestion(String question) {
		this.question = question;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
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
		return "AssignmentModel [assignmentId=" + assignmentId + ", question=" + question + ", type=" + type
				+ ", description=" + description + ", topicId=" + topicId + "]";
	}
}