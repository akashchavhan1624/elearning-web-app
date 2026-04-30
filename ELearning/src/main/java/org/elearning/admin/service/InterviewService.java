package org.elearning.admin.service;

import java.io.File;
import java.util.List;

import org.elearning.admin.model.*;

public interface InterviewService {

	boolean isAddInterviewService(SingleInterviewModel model);

	boolean isAddBulkInterview(BulkInterviewUploadModel model, File file);

	List<InterviewModel> getAllInterviewByTopicId(int topicId);

	InterviewModel getInterviewQuestionDetailById(int interviewId);

	boolean isFinalUpadateInterviewQuestion(InterviewModel interviewModel);

	boolean isDeleteInterviewQuestionById(int interviewId);
}