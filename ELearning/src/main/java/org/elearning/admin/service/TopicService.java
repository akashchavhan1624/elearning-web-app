package org.elearning.admin.service;

import java.io.File;
import java.util.List;

import org.elearning.admin.model.*;

public interface TopicService {

	public List<ChapterModel> getChapterByCourseName(String courseName);

	public boolean isAddTopic(TopicModel topicModel);

	public boolean isAddBulkTopic(BulkUploadModel model, File file);

	public List<TopicModel> getTopicListByChpaterName(String chapterName);

	public List<TopicModel> getTopicByTopicId(int topicId);

	public boolean isFinalUpdate(TopicModel model);

	public boolean isFinalDelete(int topicId);

	public String getTopicNameById(int topicId);

}