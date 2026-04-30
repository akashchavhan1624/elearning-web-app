package org.elearning.admin.dao;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.elearning.admin.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementSetter;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository("interviewDao")
public class InterviewDaoImpl implements InterviewDao {

	@Autowired
	JdbcTemplate template;

	List<InterviewModel> listInterview;

	@Override
	public boolean isAddSingleInterviewQuestion(SingleInterviewModel model) {
		int value = template.update("insert into interviewquestion values('0',?,?,?)", new PreparedStatementSetter() {

			@Override
			public void setValues(PreparedStatement ps) throws SQLException {
				ps.setString(1, model.getQuestion());
				ps.setString(2, model.getDescription());
				ps.setInt(3, model.getTopicId());
			}
		});

		if (value > 0) {
			return true;
		} else {
			return false;
		}
	}

	@Override
	public boolean isAddBulkInterview(BulkInterviewUploadModel model, File file) {
		int topicId = model.getTopicId();
		boolean b = false;
		try {
			FileReader fr = new FileReader(file);
			BufferedReader br = new BufferedReader(fr);
			String line;

			while ((line = br.readLine()) != null) {
				String data[] = line.split(",");
				int value = template.update("insert into interviewquestion values('0',?,?,?)",
						new PreparedStatementSetter() {

							@Override
							public void setValues(PreparedStatement ps) throws SQLException {
								ps.setString(1, data[0]);
								ps.setString(2, data[1]);
								ps.setInt(3, topicId);
							}
						});

				if (value > 0) {
					b = true;
				}
			}
			br.close();
		} catch (Exception e) {
			System.out.println("Error is  " + e);
		}
		return b;
	}

	@Override
	public List<InterviewModel> getAllInterviewByTopicId(int topicId) {
		listInterview = template.query("select * from interviewquestion where topicId=?", new Object[] { topicId },
				new RowMapper<InterviewModel>() {

					@Override
					public InterviewModel mapRow(ResultSet rs, int rowNum) throws SQLException {
						InterviewModel model = new InterviewModel();
						model.setInterviewQuestionId(rs.getInt(1));
						model.setQuestion(rs.getString(2));
						model.setDescription(rs.getString(3));
						model.setTopicId(rs.getInt(4));
						return model;
					}
				});
		return listInterview;
	}

	@Override
	public InterviewModel getInterviewQuestionDetailById(int interviewId) {
		InterviewModel interviewObject = (InterviewModel) template.queryForObject(
				"select * from interviewquestion where interviewQuestionId=?", new Object[] { interviewId },
				new RowMapper<InterviewModel>() {

					@Override
					public InterviewModel mapRow(ResultSet rs, int rowNum) throws SQLException {
						InterviewModel model = new InterviewModel();
						model.setInterviewQuestionId(rs.getInt(1));
						model.setQuestion(rs.getString(2));
						model.setDescription(rs.getString(3));
						model.setTopicId(rs.getInt(4));
						return model;
					}
				});
		return interviewObject;
	}

	@Override
	public boolean isFinalUpadateInterviewQuestion(InterviewModel model) {
		String qry = "update interviewquestion set question=?,description=? where interviewQuestionId=?";
		int value = template.update(qry, new PreparedStatementSetter() {

			@Override
			public void setValues(PreparedStatement ps) throws SQLException {
				ps.setString(1, model.getQuestion());
				ps.setString(2, model.getDescription());
				ps.setInt(3, model.getInterviewQuestionId());
			}
		});

		if (value > 0) {
			return true;
		} else {
			return false;
		}
	}

	@Override
	public boolean isDeleteInterviewQuestionById(int interviewId) {
		int value = template.update("delete from interviewQuestion where interviewQuestionId=?",
				new PreparedStatementSetter() {

					@Override
					public void setValues(PreparedStatement ps) throws SQLException {
						ps.setInt(1, interviewId);

					}
				});
		if (value > 0) {
			return true;
		} else {
			return false;
		}
	}
}