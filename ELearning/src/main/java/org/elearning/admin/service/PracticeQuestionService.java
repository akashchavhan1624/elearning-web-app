package org.elearning.admin.service;

import java.io.File;
import java.util.List;

import org.elearning.admin.model.*;

public interface PracticeQuestionService {

	public boolean isAddPracticeQuestion(PracticeQuestionModel model);

	public boolean isAddBulkPracticeQuestion(BulkPracticeQuestionUploadModel model, File file);

	public List<PracticeQuestionModel> getAllPracticeQuestionByTopicId(int topicId);

	public PracticeQuestionModel getPracticeQuestionDetailById(int practiceId);

	public boolean isFinalUpadatePracticeQuestion(PracticeQuestionModel practiceQuestionModel);

	public boolean isDeletePracticeQuestionById(int practiceId);
}