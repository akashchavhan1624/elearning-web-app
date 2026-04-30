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

@Repository("practiceQuestionDao")
public class PracticeQuestionDaoImpl implements PracticeQuestionDao {

	@Autowired
	JdbcTemplate template;

	List<PracticeQuestionModel> listPractice;

	@Override
	public boolean isAddPracticeQuestion(PracticeQuestionModel model) {
		int value = template.update("insert into practicetest values('0',?,?,?,?,?,?,?,?)",
				new PreparedStatementSetter() {

					@Override
					public void setValues(PreparedStatement ps) throws SQLException {
						ps.setString(1, model.getQuestion());
						ps.setString(2, model.getDescription());
						ps.setString(3, model.getOption1());
						ps.setString(4, model.getOption2());
						ps.setString(5, model.getOption3());
						ps.setString(6, model.getOption4());
						ps.setInt(7, model.getAnswer());
						ps.setInt(8, model.getTopicId());
					}
				});

		if (value > 0) {
			return true;
		} else {
			return false;
		}
	}

	@Override
	public boolean isAddBulkPracticeQuestion(BulkPracticeQuestionUploadModel model, File file) {
		int topicId = model.getTopicId();
		boolean b = false;
		try {
			FileReader fr = new FileReader(file);
			BufferedReader br = new BufferedReader(fr);
			String line;
			while ((line = br.readLine()) != null) {
				String str[] = line.split(",");
				int value = template.update("insert into practicetest values('0',?,?,?,?,?,?,?,?)",
						new PreparedStatementSetter() {

							@Override
							public void setValues(PreparedStatement ps) throws SQLException {
								ps.setString(1, str[0]);
								ps.setString(2, str[1]);
								ps.setString(3, str[2]);
								ps.setString(4, str[3]);
								ps.setString(5, str[4]);
								ps.setString(6, str[5]);
								ps.setInt(7, Integer.parseInt(str[6]));
								ps.setInt(8, topicId);
							}
						});

				if (value > 0) {
					b = true;
				}
			}
			br.close();
		} catch (Exception ex) {
			System.out.println("error is " + ex);
		}
		return b;
	}

	@Override
	public List<PracticeQuestionModel> getAllPracticeQuestionByTopicId(int topicId) {
		listPractice = template.query("select * from practicetest where topicId=?", new Object[] { topicId },
				new RowMapper<PracticeQuestionModel>() {

					@Override
					public PracticeQuestionModel mapRow(ResultSet rs, int rowNum) throws SQLException {
						PracticeQuestionModel model = new PracticeQuestionModel();
						model.setPracticeTestId(rs.getInt(1));
						model.setQuestion(rs.getString(2));
						model.setDescription(rs.getString(3));
						model.setOption1(rs.getString(4));
						model.setOption2(rs.getString(5));
						model.setOption3(rs.getString(6));
						model.setOption4(rs.getString(7));
						model.setAnswer(rs.getInt(8));
						model.setTopicId(rs.getInt(9));
						return model;
					}
				});
		return listPractice;
	}

	@Override
	public PracticeQuestionModel getPracticeQuestionDetailById(int practiceId) {
		PracticeQuestionModel practiceObject = (PracticeQuestionModel) template.queryForObject(
				"select * from practicetest where practiceTestId=?", new Object[] { practiceId },
				new RowMapper<PracticeQuestionModel>() {

					@Override
					public PracticeQuestionModel mapRow(ResultSet rs, int rowNum) throws SQLException {
						PracticeQuestionModel model = new PracticeQuestionModel();
						model.setPracticeTestId(rs.getInt(1));
						model.setQuestion(rs.getString(2));
						model.setDescription(rs.getString(3));
						model.setOption1(rs.getString(4));
						model.setOption2(rs.getString(5));
						model.setOption3(rs.getString(6));
						model.setOption4(rs.getString(7));
						model.setAnswer(rs.getInt(8));
						model.setTopicId(rs.getInt(9));
						return model;
					}
				});
		return practiceObject;
	}

	@Override
	public boolean isFinalUpadatePracticeQuestion(PracticeQuestionModel model) {
		String qry = "update practicetest set question=?,description=?,option1=?,option2=?,option3=?,option4=?,answer=? where practiceTestId=?";
		int value = template.update(qry, new PreparedStatementSetter() {

			@Override
			public void setValues(PreparedStatement ps) throws SQLException {
				ps.setString(1, model.getQuestion());
				ps.setString(2, model.getDescription());
				ps.setString(3, model.getOption1());
				ps.setString(4, model.getOption2());
				ps.setString(5, model.getOption3());
				ps.setString(6, model.getOption4());
				ps.setInt(7, model.getAnswer());
				ps.setInt(8, model.getPracticeTestId());
			}
		});

		if (value > 0) {
			return true;
		} else {
			return false;
		}
	}

	@Override
	public boolean isDeletePracticeQuestionById(int practiceId) {
		int value = template.update("delete from practicetest where practiceTestId=?", new PreparedStatementSetter() {

			@Override
			public void setValues(PreparedStatement ps) throws SQLException {
				ps.setInt(1, practiceId);

			}
		});
		if (value > 0) {
			return true;
		} else {
			return false;
		}
	}
}