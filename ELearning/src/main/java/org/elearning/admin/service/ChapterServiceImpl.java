package org.elearning.admin.service;

import org.elearning.admin.dao.*;
import org.elearning.admin.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.io.*;
import java.util.List;

@Service("chapterService")
public class ChapterServiceImpl implements ChapterService {

	@Autowired
	ChapterDao chapterDao;

	@Override
	public boolean isAddChapter(ChapterModel chapterModel, File chapterFilex) {
		return chapterDao.isAddChapter(chapterModel, chapterFilex);
	}

	@Override
	public List<ChapterModel> getChapterListByCourseId(int courseId) {
		return chapterDao.getChapterListByCourseId(courseId);
	}

	@Override
	public List<ChapterModel> getChapterById(int chapterId) {
		return chapterDao.getChapterById(chapterId);
	}

	@Override
	public boolean isFinalUpdate(int chapterId, String chapterName) {
		return chapterDao.isFinalUpdate(chapterId, chapterName);
	}

	@Override
	public boolean isDeleteChapterById(int chapterId) {
		return chapterDao.isDeleteChapterById(chapterId);
	}

	@Override
	public String getChapterNameById(int chapterId) {
		return chapterDao.getChapterNameById(chapterId);
	}

	@Override
	public List<ChapterModel> getChaptersByCourseId(int id) {
		return chapterDao.getChaptersByCourseId(id);
	}
}