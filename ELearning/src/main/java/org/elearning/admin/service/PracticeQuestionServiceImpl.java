package org.elearning.admin.service;

import java.io.File;
import java.util.List;

import org.elearning.admin.dao.*;
import org.elearning.admin.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service("practiceQuestionService")
public class PracticeQuestionServiceImpl implements PracticeQuestionService {

	@Autowired
	PracticeQuestionDao practiceQuestionDao;

	@Override
	public boolean isAddPracticeQuestion(PracticeQuestionModel model) {
		return practiceQuestionDao.isAddPracticeQuestion(model);
	}

	@Override
	public boolean isAddBulkPracticeQuestion(BulkPracticeQuestionUploadModel model, File file) {
		return practiceQuestionDao.isAddBulkPracticeQuestion(model, file);
	}

	@Override
	public List<PracticeQuestionModel> getAllPracticeQuestionByTopicId(int topicId) {
		return practiceQuestionDao.getAllPracticeQuestionByTopicId(topicId);
	}

	@Override
	public PracticeQuestionModel getPracticeQuestionDetailById(int practiceId) {
		return practiceQuestionDao.getPracticeQuestionDetailById(practiceId);
	}

	@Override
	public boolean isFinalUpadatePracticeQuestion(PracticeQuestionModel practiceQuestionModel) {
		return practiceQuestionDao.isFinalUpadatePracticeQuestion(practiceQuestionModel);
	}

	@Override
	public boolean isDeletePracticeQuestionById(int practiceId) {
		return practiceQuestionDao.isDeletePracticeQuestionById(practiceId);
	}
}