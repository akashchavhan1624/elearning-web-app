package org.elearning.admin.model;

import org.springframework.web.multipart.MultipartFile;

public class ChapterModel {

	private int courseId;
	private String courseName;
	private String chapterName;
	private int chapterId;
	private MultipartFile chapterFile;

	public ChapterModel() {
		super();
	}

	public ChapterModel(int courseId, String courseName, String chapterName, int chapterId, MultipartFile chapterFile) {
		super();
		this.courseId = courseId;
		this.courseName = courseName;
		this.chapterName = chapterName;
		this.chapterId = chapterId;
		this.chapterFile = chapterFile;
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

	public String getChapterName() {
		return chapterName;
	}

	public void setChapterName(String chapterName) {
		this.chapterName = chapterName;
	}

	public int getChapterId() {
		return chapterId;
	}

	public void setChapterId(int chapterId) {
		this.chapterId = chapterId;
	}

	public MultipartFile getChapterFile() {
		return chapterFile;
	}

	public void setChapterFile(MultipartFile chapterFile) {
		this.chapterFile = chapterFile;
	}

	@Override
	public String toString() {
		return "ChapterModel [courseId=" + courseId + ", courseName=" + courseName + ", chapterName=" + chapterName
				+ ", chapterId=" + chapterId + ", chapterFile=" + chapterFile + "]";
	}
}