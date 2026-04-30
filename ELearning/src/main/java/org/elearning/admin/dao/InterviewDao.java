package org.elearning.admin.dao;

import java.io.File;
import java.util.List;

import org.elearning.admin.model.*;

public interface InterviewDao {

	public boolean isAddSingleInterviewQuestion(SingleInterviewModel model);

	boolean isAddBulkInterview(BulkInterviewUploadModel model, File file);

	public List<InterviewModel> getAllInterviewByTopicId(int topicId);

	public InterviewModel getInterviewQuestionDetailById(int interviewId);

	public boolean isFinalUpadateInterviewQuestion(InterviewModel interviewModel);

	public boolean isDeleteInterviewQuestionById(int interviewId);
}