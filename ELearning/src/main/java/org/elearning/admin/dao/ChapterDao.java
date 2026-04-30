package org.elearning.admin.dao;

import java.io.File;
import java.util.List;

import org.elearning.admin.model.*;

public interface ChapterDao {

	public boolean isAddChapter(ChapterModel chapterModel, File chapterFilex);

	public List<ChapterModel> getChapterListByCourseId(int courseId);

	public List<ChapterModel> getChapterById(int chapterId);

	public boolean isFinalUpdate(int chapterId, String chapterName);

	public boolean isDeleteChapterById(int chapterId);

	public String getChapterNameById(int chapterId);

	public List<ChapterModel> getChaptersByCourseId(int id);
}