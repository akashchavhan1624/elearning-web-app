package org.elearning.admin.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

import org.elearning.admin.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.core.PreparedStatementSetter;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;
import java.io.*;

@Repository("topicDao")
public class TopicDaoImpl implements TopicDao {

	@Autowired
	JdbcTemplate template;

	@Autowired
	CourseDao courseDao;

	List<ChapterModel> list;

	List<TopicModel> topicList;

	List<TopicModel> singleTopic;

	@Override
	public List<ChapterModel> getChapterByCourseName(String courseName) {
		int courseId = courseDao.getCourseId(courseName);

		list = template.query("select * from chapter where courseId=?", new Object[] { courseId },
				new RowMapper<ChapterModel>() {

					@Override
					public ChapterModel mapRow(ResultSet rs, int rowNum) throws SQLException {
						ChapterModel model = new ChapterModel();
						model.setChapterId(rs.getInt(1));
						model.setChapterName(rs.getString(2));
						return model;
					}
				});
		return list;
	}

	@Override
	public boolean isAddTopic(TopicModel topicModel) {
//		int topicId = this.getTopicIdAuto();
		int chapterId = topicModel.getChapterId();
		int value = 0;
		KeyHolder holder = new GeneratedKeyHolder();

		value = template.update(new PreparedStatementCreator() {

			/*
			 * Statement.RETURN_GENERATED_KEYS returns auto generated id for inserted query
			 */

			@Override
			public PreparedStatement createPreparedStatement(Connection connection) throws SQLException {
				PreparedStatement preparedStatement = connection.prepareStatement("insert into topic values(0,?,?)",
						Statement.RETURN_GENERATED_KEYS);

				// ps.setInt(1, topicId);
				preparedStatement.setString(1, topicModel.getTopicName());
				preparedStatement.setInt(2, chapterId);
				return preparedStatement;
			}
		}, holder);

		int topicId = (int) holder.getKey().longValue();

		value = template.update("insert into video values('0',?,?,?,?)", new PreparedStatementSetter() {

			@Override
			public void setValues(PreparedStatement ps) throws SQLException {
				ps.setString(1, topicModel.getTitle());
				ps.setString(2, topicModel.getDescription());
				ps.setString(3, topicModel.getUrl());
				ps.setInt(4, topicId);
			}
		});

		if (value > 0) {
			return true;
		} else {
			return false;
		}
	}

//	@Override
//	public int getTopicIdAuto() {
//		int topicId = template.queryForObject("select max(topicId) from topic", Integer.class);
//		return ++topicId;
//	}

	@Override
	public boolean isAddBulkTopic(BulkUploadModel model, File file) {
		boolean b = false;
		int value = 0;
		KeyHolder holder = new GeneratedKeyHolder();
		try {
			int chapterId = model.getChapterId();
			FileReader fr = new FileReader(file);
			BufferedReader br = new BufferedReader(fr);
			String line;
			while ((line = br.readLine()) != null) {
				// int topicId = this.getTopicIdAuto();

				String str[] = line.split(",");
				value = template.update(new PreparedStatementCreator() {

					/*
					 * Statement.RETURN_GENERATED_KEYS returns auto generated id for inserted query
					 */
					@Override
					public PreparedStatement createPreparedStatement(Connection connection) throws SQLException {
						PreparedStatement preparedStatement = connection
								.prepareStatement("insert into topic values(0,?,?)", Statement.RETURN_GENERATED_KEYS);
//						ps.setInt(1, topicId);
						preparedStatement.setString(1, str[0]);
						preparedStatement.setInt(2, chapterId);

						return preparedStatement;
					}
				}, holder);

				int topicId = (int) holder.getKey().longValue();

				value = template.update("insert into video values('0',?,?,?,?)", new PreparedStatementSetter() {

					@Override
					public void setValues(PreparedStatement ps) throws SQLException {
						ps.setString(1, str[1]);
						ps.setString(2, str[2]);
						ps.setString(3, str[3]);
						ps.setInt(4, topicId);
					}
				});

				if (value > 0) {
					b = true;
				} else {
					b = false;
				}
			}
			br.close();
		} catch (Exception ex) {
			System.out.println("Error is  " + ex);
		}

		return b;
	}

	public int getChapterIdByName(String chapterName) {
		int value = 0;
		try {
			value = template.queryForObject("select chapterId from chapter where chapterName='" + chapterName + "'",
					Integer.class);
		} catch (Exception exception) {
			value = 0;
		}
		return value;
	}

	@Override
	public List<TopicModel> getTopicListByChpaterName(String chapterName) {
		int chapterId = this.getChapterIdByName(chapterName);

		topicList = template.query(
				"SELECT t.topicName,v.title,v.description,v.url,t.topicId from topic t,video v WHERE t.topicId=v.topicId and t.chapterId=?",
				new Object[] { chapterId }, new RowMapper<TopicModel>() {

					@Override
					public TopicModel mapRow(ResultSet rs, int rowNum) throws SQLException {
						TopicModel tmodel = new TopicModel();
						tmodel.setTopicName(rs.getString(1));
						tmodel.setTitle(rs.getString(2));
						tmodel.setDescription(rs.getString(3));
						tmodel.setUrl(rs.getString(4));
						tmodel.setTopicId(rs.getInt(5));
						return tmodel;
					}
				});
		return topicList;
	}

	@Override
	public List<TopicModel> getTopicByTopicId(int topicId) {
		singleTopic = template.query(
				"SELECT t.topicName,v.title,v.description,v.url,t.topicId from topic t,video v WHERE t.topicId=v.topicId and t.topicId=?",
				new Object[] { topicId }, new RowMapper<TopicModel>() {

					@Override
					public TopicModel mapRow(ResultSet rs, int rowNum) throws SQLException {
						TopicModel model = new TopicModel();
						model.setTopicName(rs.getString(1));
						model.setTitle(rs.getString(2));
						model.setDescription(rs.getString(3));
						model.setUrl(rs.getString(4));
						model.setTopicId(rs.getInt(5));

						return model;
					}
				});

		return singleTopic;
	}

	@Override
	public boolean isFinalUpdate(TopicModel model) {
		int topicId = model.getTopicId();
		int value = template.update("update topic set topicName=? where topicId=?", new PreparedStatementSetter() {

			@Override
			public void setValues(PreparedStatement ps) throws SQLException {
				ps.setString(1, model.getTopicName());
				ps.setInt(2, model.getTopicId());
			}
		});

		value = template.update("update video set title=?,description=?,url=? where topicId=?",
				new PreparedStatementSetter() {

					@Override
					public void setValues(PreparedStatement ps) throws SQLException {
						ps.setString(1, model.getTitle());
						ps.setString(2, model.getDescription());
						ps.setString(3, model.getUrl());
						ps.setInt(4, topicId);
					}
				});

		if (value > 0) {
			return true;
		} else {
			return false;
		}
	}

	@Override
	public boolean isFinalDelete(int topicId) {
		int value = template.update("delete from topic where topicId=?", new PreparedStatementSetter() {

			@Override
			public void setValues(PreparedStatement ps) throws SQLException {
				ps.setInt(1, topicId);
			}
		});

		if (value > 0) {
			return true;
		} else {
			return false;
		}
	}

	@Override
	public String getTopicNameById(int topicId) {
		String topicName = (String) template.queryForObject("select topicName from topic where topicId=?",
				new Object[] { topicId }, new RowMapper<String>() {

					@Override
					public String mapRow(ResultSet rs, int rowNum) throws SQLException {
						return rs.getString(1);
					}
				});

		return topicName;
	}
}