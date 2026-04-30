package org.elearning.admin.model;

import org.springframework.web.multipart.MultipartFile;

public class BlogQuestionUploadModel {

	private MultipartFile blogQuestionFile;

	public BlogQuestionUploadModel() {
		super();
	}

	public BlogQuestionUploadModel(MultipartFile blogQuestionFile) {
		super();
		this.blogQuestionFile = blogQuestionFile;
	}

	public MultipartFile getBlogQuestionFile() {
		return blogQuestionFile;
	}

	public void setBlogQuestionFile(MultipartFile blogQuestionFile) {
		this.blogQuestionFile = blogQuestionFile;
	}

	@Override
	public String toString() {
		return "BlogQuestionUploadModel [blogQuestionFile=" + blogQuestionFile + "]";
	}
}