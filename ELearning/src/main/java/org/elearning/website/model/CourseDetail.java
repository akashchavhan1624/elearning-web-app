package org.elearning.website.model;

import java.util.List;

public class CourseDetail {

	private Course course;
	private int noOfLectures;
	private int noOfInterviewQuestions;
	private int noOfAssignments;
	private int noOfPracticeTests;
	private List<ChapterWiseTopic> chapterWiseTopics;
	private List<Video> videos;

	public CourseDetail() {
		super();
	}

	public CourseDetail(Course course, int noOfLectures, int noOfInterviewQuestions, int noOfAssignments,
			int noOfPracticeTests, List<ChapterWiseTopic> chapterWiseTopics, List<Video> videos) {
		super();
		this.course = course;
		this.noOfLectures = noOfLectures;
		this.noOfInterviewQuestions = noOfInterviewQuestions;
		this.noOfAssignments = noOfAssignments;
		this.noOfPracticeTests = noOfPracticeTests;
		this.chapterWiseTopics = chapterWiseTopics;
		this.videos = videos;
	}

	public Course getCourse() {
		return course;
	}

	public void setCourse(Course course) {
		this.course = course;
	}

	public int getNoOfLectures() {
		return noOfLectures;
	}

	public void setNoOfLectures(int noOfLectures) {
		this.noOfLectures = noOfLectures;
	}

	public int getNoOfInterviewQuestions() {
		return noOfInterviewQuestions;
	}

	public void setNoOfInterviewQuestions(int noOfInterviewQuestions) {
		this.noOfInterviewQuestions = noOfInterviewQuestions;
	}

	public int getNoOfAssignments() {
		return noOfAssignments;
	}

	public void setNoOfAssignments(int noOfAssignments) {
		this.noOfAssignments = noOfAssignments;
	}

	public int getNoOfPracticeTests() {
		return noOfPracticeTests;
	}

	public void setNoOfPracticeTests(int noOfPracticeTests) {
		this.noOfPracticeTests = noOfPracticeTests;
	}

	public List<ChapterWiseTopic> getChapterWiseTopics() {
		return chapterWiseTopics;
	}

	public void setChapterWiseTopics(List<ChapterWiseTopic> chapterWiseTopics) {
		this.chapterWiseTopics = chapterWiseTopics;
	}

	public List<Video> getVideos() {
		return videos;
	}

	public void setVideos(List<Video> videos) {
		this.videos = videos;
	}

	@Override
	public String toString() {
		return "CourseDetail [course=" + course + ", noOfLectures=" + noOfLectures + ", noOfInterviewQuestions="
				+ noOfInterviewQuestions + ", noOfAssignments=" + noOfAssignments + ", noOfPracticeTests="
				+ noOfPracticeTests + ", chapterWiseTopics=" + chapterWiseTopics + ", videos=" + videos + "]";
	}
}