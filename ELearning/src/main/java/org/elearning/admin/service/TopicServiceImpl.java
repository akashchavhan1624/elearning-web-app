package org.elearning.admin.service;

import java.io.File;
import java.util.List;

import org.elearning.admin.dao.*;
import org.elearning.admin.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service("topicService")
public class TopicServiceImpl implements TopicService {

	@Autowired
	TopicDao topicDao;

	@Override
	public List<ChapterModel> getChapterByCourseName(String courseName) {
		return topicDao.getChapterByCourseName(courseName);
	}

	@Override
	public boolean isAddTopic(TopicModel topicModel) {
		return topicDao.isAddTopic(topicModel);
	}

	@Override
	public boolean isAddBulkTopic(BulkUploadModel model, File file) {
		return topicDao.isAddBulkTopic(model, file);
	}

	@Override
	public List<TopicModel> getTopicListByChpaterName(String chapterName) {
		return topicDao.getTopicListByChpaterName(chapterName);
	}

	@Override
	public List<TopicModel> getTopicByTopicId(int topicId) {
		return topicDao.getTopicByTopicId(topicId);
	}

	@Override
	public boolean isFinalUpdate(TopicModel model) {
		return topicDao.isFinalUpdate(model);
	}

	@Override
	public boolean isFinalDelete(int topicId) {
		return topicDao.isFinalDelete(topicId);
	}

	@Override
	public String getTopicNameById(int topicId) {
		return topicDao.getTopicNameById(topicId);
	}
}