package org.elearning.admin.service;

import java.io.File;
import java.util.*;

import org.elearning.admin.model.*;

public interface ChapterService {

	public boolean isAddChapter(ChapterModel chapterModel, File chapterFilex);

	public List<ChapterModel> getChapterListByCourseId(int courseId);

	public List<ChapterModel> getChapterById(int chapterId);

	public boolean isFinalUpdate(int chapterId, String chapterName);

	public boolean isDeleteChapterById(int chapterId);

	public String getChapterNameById(int chapterId);

	public List<ChapterModel> getChaptersByCourseId(int id);

}