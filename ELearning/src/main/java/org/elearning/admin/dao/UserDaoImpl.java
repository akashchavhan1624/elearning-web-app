package org.elearning.admin.dao;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

import org.elearning.admin.model.UserProfileModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementSetter;
import org.springframework.stereotype.Repository;

@Repository("userDao")
public class UserDaoImpl implements UserDao {

	@Autowired
	JdbcTemplate template;

	private int userId;

	@Override
	public boolean isAddUser(UserProfileModel userProfileModel) {
		int value = template.update("insert into userprofile values ('0',?,?,?,?,?,'1','user')",
				new PreparedStatementSetter() {
					@Override
					public void setValues(PreparedStatement preparedStatement) throws SQLException {
						preparedStatement.setString(1, userProfileModel.getName());
						preparedStatement.setString(2, userProfileModel.getMobileNo());
						preparedStatement.setString(3, userProfileModel.getEmailId());
						preparedStatement.setString(4, userProfileModel.getPassword());
						preparedStatement.setString(5, getSystemDate());
					}
				});
		if (value > 0) {
			return true;
		} else {
			return false;
		}
	}

	protected String getSystemDate() {
		return DateTimeFormatter.ofPattern("dd-MM-yyyy").format(LocalDateTime.now(ZoneId.systemDefault()));
	}

	@Override
	public boolean isBuyCourse(int id, String userName) {
		userId = 0;
		int courseId = id;

		try {
			userId = template.queryForObject("select userId from userprofile where emailId='" + userName + "' limit 1",
					Integer.class);
		} catch (Exception exception) {
			userId = 0;
			System.out.println("Error " + exception.getMessage());
		}

		int value = template.update("insert into usercourse values ('0',?,?)", new PreparedStatementSetter() {

			@Override
			public void setValues(PreparedStatement preparedStatement) throws SQLException {
				preparedStatement.setInt(1, userId);
				preparedStatement.setInt(2, courseId);
			}
		});

		if (value > 0) {
			return true;
		} else {
			return false;
		}
	}
}