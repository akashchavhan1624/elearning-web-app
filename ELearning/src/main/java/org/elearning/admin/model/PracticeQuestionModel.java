package org.elearning.admin.model;

public class PracticeQuestionModel {

	private int practiceTestId;
	private String question;
	private String description;
	private String option1;
	private String option2;
	private String option3;
	private String option4;
	private int answer;
	private int topicId;

	public PracticeQuestionModel() {
		super();
	}

	public PracticeQuestionModel(int practiceTestId, String question, String description, String option1,
			String option2, String option3, String option4, int answer, int topicId) {
		super();
		this.practiceTestId = practiceTestId;
		this.question = question;
		this.description = description;
		this.option1 = option1;
		this.option2 = option2;
		this.option3 = option3;
		this.option4 = option4;
		this.answer = answer;
		this.topicId = topicId;
	}

	public int getPracticeTestId() {
		return practiceTestId;
	}

	public void setPracticeTestId(int practiceTestId) {
		this.practiceTestId = practiceTestId;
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

	public String getOption1() {
		return option1;
	}

	public void setOption1(String option1) {
		this.option1 = option1;
	}

	public String getOption2() {
		return option2;
	}

	public void setOption2(String option2) {
		this.option2 = option2;
	}

	public String getOption3() {
		return option3;
	}

	public void setOption3(String option3) {
		this.option3 = option3;
	}

	public String getOption4() {
		return option4;
	}

	public void setOption4(String option4) {
		this.option4 = option4;
	}

	public int getAnswer() {
		return answer;
	}

	public void setAnswer(int answer) {
		this.answer = answer;
	}

	public int getTopicId() {
		return topicId;
	}

	public void setTopicId(int topicId) {
		this.topicId = topicId;
	}

	@Override
	public String toString() {
		return "PracticeQuestionModel [practiceTestId=" + practiceTestId + ", question=" + question + ", description="
				+ description + ", option1=" + option1 + ", option2=" + option2 + ", option3=" + option3 + ", option4="
				+ option4 + ", answer=" + answer + ", topicId=" + topicId + "]";
	}
}