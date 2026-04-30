	package org.elearning.admin.dao;
	
	import java.io.BufferedReader;
	import java.io.File;
	import java.io.FileReader;
	import java.sql.PreparedStatement;
	import java.sql.ResultSet;
	import java.sql.SQLException;
	import java.util.List;
	
	import org.elearning.admin.model.AssignmentModel;
	import org.elearning.admin.model.BulkAssignmentUploadModel;
	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.jdbc.core.JdbcTemplate;
	import org.springframework.jdbc.core.PreparedStatementSetter;
	import org.springframework.jdbc.core.RowMapper;
	import org.springframework.stereotype.Repository;
	
	@Repository("assignmentDao")
	public class AssignmentDaoImpl implements AssignmentDao {
	
		@Autowired
		JdbcTemplate template;
	
		// table name
		private String ASSIGNMENT = "assignment";
	
		@Override
		public boolean isAddAssignment(AssignmentModel assignmentModel) {
			int value = template.update("insert into " + ASSIGNMENT + " values(0,?,?,?,?)", new PreparedStatementSetter() {
				@Override
				public void setValues(PreparedStatement preparedStatement) throws SQLException {
					preparedStatement.setString(1, assignmentModel.getQuestion());
					preparedStatement.setString(2, assignmentModel.getDescription());
					preparedStatement.setString(3, assignmentModel.getType());
					preparedStatement.setInt(4, assignmentModel.getTopicId());
				}
			});
	
			if (value > 0) {
				return true;
			} else {
				return false;
			}
		}
	
		@Override
		public boolean isAddBulkAssignment(BulkAssignmentUploadModel model, File file) {
			boolean b = false;
			int value = 0;
			try {
				int topicId = model.getTopicId();
				FileReader fr = new FileReader(file);
				BufferedReader br = new BufferedReader(fr);
				String line;
				while ((line = br.readLine()) != null) {
					String str[] = line.split(",");
					value = template.update("insert into " + ASSIGNMENT + " values('0',?,?,?,?)",
							new PreparedStatementSetter() {
								@Override
								public void setValues(PreparedStatement preparedStatement) throws SQLException {
									preparedStatement.setString(1, str[0]);
									preparedStatement.setString(2, str[1]);
									preparedStatement.setString(3, str[2]);
									preparedStatement.setInt(4, topicId);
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
	
		@Override
		public List<AssignmentModel> getAllAssignmentByTopicId(int topicId) {
			List<AssignmentModel> listAssignment = template.query("select * from " + ASSIGNMENT + " where topicId=?",
					new Object[] { topicId }, new RowMapper<AssignmentModel>() {
						@Override
						public AssignmentModel mapRow(ResultSet rs, int rowNum) throws SQLException {
							AssignmentModel model = new AssignmentModel();
							model.setAssignmentId(rs.getInt(1));
							model.setQuestion(rs.getString(2));
							model.setDescription(rs.getString(3));
							model.setType(rs.getString(4));
							model.setTopicId(rs.getInt(5));
	
							return model;
						}
					});
			return listAssignment;
		}
	
		@Override
		public AssignmentModel getAssignmentDetailById(int assignmentId) {
			AssignmentModel assigmentObject = (AssignmentModel) template.queryForObject(
					"select * from " + ASSIGNMENT + " where assignmentId=?", new Object[] { assignmentId },
					new RowMapper<AssignmentModel>() {
						@Override
						public AssignmentModel mapRow(ResultSet rs, int rowNum) throws SQLException {
							AssignmentModel model = new AssignmentModel();
							model.setAssignmentId(rs.getInt(1));
							model.setQuestion(rs.getString(2));
							model.setDescription(rs.getString(3));
							model.setType(rs.getString(4));
							model.setTopicId(rs.getInt(5));
							return model;
						}
					});
			return assigmentObject;
		}
	
		@Override
		public boolean isFinalAssignmentUpdate(AssignmentModel model) {
			int value = template.update(
					"update " + ASSIGNMENT + " set question=?, description=?, type=? where assignmentId=?",
					new PreparedStatementSetter() {
						@Override
						public void setValues(PreparedStatement preparedStatement) throws SQLException {
							preparedStatement.setString(1, model.getQuestion());
							preparedStatement.setString(2, model.getDescription());
							preparedStatement.setString(3, model.getType());
							preparedStatement.setInt(4, model.getAssignmentId());
						}
					});
	
			if (value > 0) {
				return true;
			} else {
				return false;
			}
		}
	
		@Override
		public boolean isDeleteAssigmentByUd(int assignmentId) {
			int value = template.update("delete from " + ASSIGNMENT + " where assignmentId=?",
					new PreparedStatementSetter() {
						@Override
						public void setValues(PreparedStatement preparedStatement) throws SQLException {
							preparedStatement.setInt(1, assignmentId);
						}
					});
	
			if (value > 0) {
				return true;
			} else {
				return false;
			}
		}
	
		@Override
		public String getVideoUrlByAssignmentId(int assignmentId) {
			AssignmentModel assigmentObject = (AssignmentModel) template.queryForObject(
					"select * from " + ASSIGNMENT + " where assignmentId=?", new Object[] { assignmentId },
					new RowMapper<AssignmentModel>() {
						@Override
						public AssignmentModel mapRow(ResultSet rs, int rowNum) throws SQLException {
							AssignmentModel model = new AssignmentModel();
							model.setAssignmentId(rs.getInt(1));
							model.setQuestion(rs.getString(2));
							model.setDescription(rs.getString(3));
							model.setType(rs.getString(4));
							model.setTopicId(rs.getInt(5));
							return model;
						}
					});
	
			return assigmentObject.getDescription();
		}
	}