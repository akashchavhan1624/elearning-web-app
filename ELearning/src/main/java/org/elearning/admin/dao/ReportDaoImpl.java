package org.elearning.admin.dao;

import org.elearning.admin.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;

@Repository("reportDao")
public class ReportDaoImpl implements ReportDao {

	@Autowired
	JdbcTemplate template;

	@Override
	public List<UserProfileModel> getAllUserProfiles() {
		List<UserProfileModel> userProfiles = template.query("select * from userprofile",
				new RowMapper<UserProfileModel>() {
					@Override
					public UserProfileModel mapRow(ResultSet resultSet, int rowNum) throws SQLException {
						UserProfileModel userProfile = new UserProfileModel();
						userProfile.setUserId(resultSet.getInt("userId"));
						userProfile.setName(resultSet.getString("name"));
						userProfile.setMobileNo(resultSet.getString("mobileNo"));
						userProfile.setEmailId(resultSet.getString("emailId"));
						return userProfile;
					}
				});
		return userProfiles;
	}

	@Override
public List<UserProfileModel> getCourseWiseUserProfiles(int courseId) {

    String sql = "SELECT up.* FROM userprofile up " +
                 "JOIN usercourse uc ON up.userId = uc.userId " +
                 "WHERE uc.courseId = ?";

    return template.query(sql, new Object[]{courseId},
        new RowMapper<UserProfileModel>() {

            @Override
            public UserProfileModel mapRow(ResultSet rs, int rowNum) throws SQLException {

                UserProfileModel user = new UserProfileModel();
                user.setUserId(rs.getInt("userId"));
                user.setName(rs.getString("name"));
                user.setMobileNo(rs.getString("mobileNo"));
                user.setEmailId(rs.getString("emailId"));

                return user;
            }
        });
}
}