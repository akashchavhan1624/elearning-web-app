package org.elearning.admin.service;

import java.io.File;
import java.util.List;

import org.elearning.admin.dao.*;
import org.elearning.admin.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service("interviewService")
public class InterviewServiceImpl implements InterviewService {

	@Autowired
	InterviewDao interviewDao;

	@Override
	public boolean isAddInterviewService(SingleInterviewModel model) {
		return interviewDao.isAddSingleInterviewQuestion(model);
	}

	@Override
	public boolean isAddBulkInterview(BulkInterviewUploadModel model, File file) {
		return interviewDao.isAddBulkInterview(model, file);
	}

	@Override
	public List<InterviewModel> getAllInterviewByTopicId(int topicId) {
		return interviewDao.getAllInterviewByTopicId(topicId);
	}

	@Override
	public InterviewModel getInterviewQuestionDetailById(int interviewId) {
		return interviewDao.getInterviewQuestionDetailById(interviewId);
	}

	@Override
	public boolean isFinalUpadateInterviewQuestion(InterviewModel interviewModel) {
		return interviewDao.isFinalUpadateInterviewQuestion(interviewModel);
	}

	@Override
	public boolean isDeleteInterviewQuestionById(int interviewId) {
		return interviewDao.isDeleteInterviewQuestionById(interviewId);
	}
}