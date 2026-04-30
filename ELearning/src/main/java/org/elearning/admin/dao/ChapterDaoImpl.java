package org.elearning.admin.dao;

import java.io.File;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.io.*;

import org.elearning.admin.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementSetter;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository("chapterDao")
public class ChapterDaoImpl implements ChapterDao {

	@Autowired
	JdbcTemplate template;

	@Autowired
	CourseDao courseDao;

	private String chapterName = "";
	private int courseId = 0;

	// table name
	private String CHAPTER = "chapter";

	@Override
	public boolean isAddChapter(ChapterModel chapterModel, File chapterFile) {
		boolean isInserted = false;
		try {
			courseId = courseDao.getCourseId(chapterModel.getCourseName());
			if (courseId != 0) {
				FileReader fileReader = new FileReader(chapterFile);
				BufferedReader bufferedReader = new BufferedReader(fileReader);
				int value = 0;
				while ((chapterName = bufferedReader.readLine()) != null) {
					value = template.update("insert into " + CHAPTER + " values('0',?,?)",
							new PreparedStatementSetter() {
								@Override
								public void setValues(PreparedStatement preparedStatement) throws SQLException {
									preparedStatement.setString(1, chapterName);
									preparedStatement.setInt(2, courseId);
								}
							});
				}
				bufferedReader.close();
				if (value > 0) {
					isInserted = true;
				} else {
					isInserted = false;
				}
			}
		} catch (Exception exception) {
			isInserted = false;
		}
		return isInserted;
	}

	@Override
	public List<ChapterModel> getChapterListByCourseId(int courseId) {
		List<ChapterModel> chapterModels = new ArrayList<ChapterModel>();
		chapterModels = template.query("select * from " + CHAPTER + " where chapterId=?", new Object[] { courseId },
				new RowMapper<ChapterModel>() {
					@Override
					public ChapterModel mapRow(ResultSet resultSet, int rowNum) throws SQLException {
						ChapterModel chapterModel = new ChapterModel();
						chapterModel.setCourseName(resultSet.getString(2));
						chapterModel.setChapterId(resultSet.getInt(1));
						return chapterModel;
					}
				});
		return chapterModels;
	}

	@Override
	public List<ChapterModel> getChapterById(int chapterId) {
		List<ChapterModel> chapterModels = template.query("select * from " + CHAPTER + " where chapterId=?",
				new Object[] { chapterId }, new RowMapper<ChapterModel>() {
					@Override
					public ChapterModel mapRow(ResultSet resultSet, int rowNum) throws SQLException {
						ChapterModel chapterModel = new ChapterModel();
						chapterModel.setChapterId(resultSet.getInt(1));
						chapterModel.setChapterName(resultSet.getString(2));
						chapterModel.setCourseId(resultSet.getInt(3));

						return chapterModel;
					}
				});
		return chapterModels;
	}

	@Override
	public boolean isFinalUpdate(int chapterId, String chapterName) {
		int value = template.update("update " + CHAPTER + " set chapterName=? where chapterId=?",
				new PreparedStatementSetter() {
					@Override
					public void setValues(PreparedStatement preparedStatement) throws SQLException {
						preparedStatement.setString(1, chapterName);
						preparedStatement.setInt(2, chapterId);
					}
				});

		if (value > 0) {
			return true;
		} else {
			return false;
		}
	}

	@Override
	public boolean isDeleteChapterById(int chapterId) {
		int value = template.update("delete from " + CHAPTER + " where chapterId=?", new PreparedStatementSetter() {
			@Override
			public void setValues(PreparedStatement preparedStatement) throws SQLException {
				preparedStatement.setInt(1, chapterId);
			}
		});

		if (value > 0) {
			return true;
		} else {
			return false;
		}
	}

	@Override
	public String getChapterNameById(int chapterId) {
		String chapterName = (String) template.queryForObject("select chapterName from chapter where chapterId=?",
				new Object[] { chapterId }, new RowMapper<String>() {

					@Override
					public String mapRow(ResultSet rs, int rowNum) throws SQLException {
						return rs.getString(1);
					}
				});

		return chapterName;
	}

	@Override
	public List<ChapterModel> getChaptersByCourseId(int id) {
		List<ChapterModel> chapters = new ArrayList<ChapterModel>();

		chapters = template.query("select * from " + CHAPTER + " where courseId=?", new Object[] { id },
				new RowMapper<ChapterModel>() {
					@Override
					public ChapterModel mapRow(ResultSet resultSet, int rowNum) throws SQLException {
						ChapterModel chapter = new ChapterModel();

						chapter.setChapterName(resultSet.getString(2));
						chapter.setChapterId(resultSet.getInt(1));

						return chapter;
					}
				});

		return chapters;
	}
}