package org.elearning.website.model;

public class Course {

	private int courseId;
	private String courseName;
	private int fees;
	private int noOfHours;
	private String banner;
	private String objectives;
	private String prerequisites;

	public Course() {
		super();
	}

	public Course(int courseId, String courseName, int fees, int noOfHours, String banner, String objectives,
			String prerequisites) {
		super();
		this.courseId = courseId;
		this.courseName = courseName;
		this.fees = fees;
		this.noOfHours = noOfHours;
		this.banner = banner;
		this.objectives = objectives;
		this.prerequisites = prerequisites;
	}

	public int getCourseId() {
		return courseId;
	}

	public void setCourseId(int courseId) {
		this.courseId = courseId;
	}

	public String getCourseName() {
		return courseName;
	}

	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}

	public int getFees() {
		return fees;
	}

	public void setFees(int fees) {
		this.fees = fees;
	}

	public int getNoOfHours() {
		return noOfHours;
	}

	public void setNoOfHours(int noOfHours) {
		this.noOfHours = noOfHours;
	}

	public String getBanner() {
		return banner;
	}

	public void setBanner(String banner) {
		this.banner = banner;
	}

	public String getObjectives() {
		return objectives;
	}

	public void setObjectives(String objectives) {
		this.objectives = objectives;
	}

	public String getPrerequisites() {
		return prerequisites;
	}

	public void setPrerequisites(String prerequisites) {
		this.prerequisites = prerequisites;
	}

	@Override
	public String toString() {
		return "Course [courseId=" + courseId + ", courseName=" + courseName + ", fees=" + fees + ", noOfHours="
				+ noOfHours + ", banner=" + banner + ", objectives=" + objectives + ", prerequisites=" + prerequisites
				+ "]";
	}
}