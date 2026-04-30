package org.elearning.admin.dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.elearning.admin.model.FacultyProfileModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementSetter;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository("facultyProfileDao")
public class FacultyProfileDaoImpl implements FacultyProfileDao {

	@Autowired
	JdbcTemplate template;

	@Override
	public boolean isAddFacultyProfile(FacultyProfileModel facultyProfileModel) {
		int value = template.update("insert into facultyprofile values(0,?,?,?,?,?,?,?)",
				new PreparedStatementSetter() {

					@Override
					public void setValues(PreparedStatement preparedStatement) throws SQLException {
						preparedStatement.setString(1, facultyProfileModel.getFacultyName());
						preparedStatement.setString(2, facultyProfileModel.getPhotoPath());
						preparedStatement.setString(3, facultyProfileModel.getDesignation());
						preparedStatement.setString(4, facultyProfileModel.getQualification());
						preparedStatement.setString(5, facultyProfileModel.getSkillset());
						preparedStatement.setString(6, facultyProfileModel.getExperience());
						preparedStatement.setInt(7, facultyProfileModel.getCourseId());
					}
				});

		if (value > 0) {
			return true;
		} else {
			return false;
		}
	}

	@Override
	public List<FacultyProfileModel> getAllFacultyProfiles() {
		List<FacultyProfileModel> facultyProfiles = template.query("select * from facultyprofile",
				new RowMapper<FacultyProfileModel>() {

					@Override
					public FacultyProfileModel mapRow(ResultSet resultSet, int rowNum) throws SQLException {
						FacultyProfileModel facultyProfileModel = new FacultyProfileModel();
						facultyProfileModel.setFacultyId(resultSet.getInt("facultyId"));
						facultyProfileModel.setFacultyName(resultSet.getString("facultyName"));
						facultyProfileModel.setDesignation(resultSet.getString("designation"));
						facultyProfileModel.setQualification(resultSet.getString("qualification"));
						facultyProfileModel.setPhotoPath(resultSet.getString("profilePhoto"));
						facultyProfileModel.setSkillset(resultSet.getString("skillset"));
						facultyProfileModel.setExperience(resultSet.getString("experience"));
						return facultyProfileModel;
					}
				});
		return facultyProfiles;
	}

	@Override
	public FacultyProfileModel getFacultyProfileById(int facultyId) {
		FacultyProfileModel facultyProfile = (FacultyProfileModel) template.queryForObject(
				"select * from facultyprofile where facultyId=?", new Object[] { facultyId },
				new RowMapper<FacultyProfileModel>() {

					@Override
					public FacultyProfileModel mapRow(ResultSet resultSet, int rowNum) throws SQLException {
						FacultyProfileModel facultyProfile = new FacultyProfileModel();
						facultyProfile.setFacultyId(resultSet.getInt("facultyId"));
						facultyProfile.setFacultyName(resultSet.getString("facultyName"));
						facultyProfile.setDesignation(resultSet.getString("designation"));
						facultyProfile.setQualification(resultSet.getString("qualification"));
						facultyProfile.setPhotoPath(resultSet.getString("profilePhoto"));
						facultyProfile.setSkillset(resultSet.getString("skillset"));
						facultyProfile.setExperience(resultSet.getString("experience"));

						return facultyProfile;
					}
				});
		return facultyProfile;
	}

	@Override
	public boolean isFinalUpdate(FacultyProfileModel facultyProfileModel) {
		int value = template.update("update facultyprofile "
				+ "set facultyName=?, profilePhoto=?, designation=?, qualification=?, skillset=?, experience=? "
				+ "where facultyId=?", new PreparedStatementSetter() {

					@Override
					public void setValues(PreparedStatement preparedStatement) throws SQLException {
						preparedStatement.setString(1, facultyProfileModel.getFacultyName());
						preparedStatement.setString(2, facultyProfileModel.getPhotoPath());
						preparedStatement.setString(3, facultyProfileModel.getDesignation());
						preparedStatement.setString(4, facultyProfileModel.getQualification());
						preparedStatement.setString(5, facultyProfileModel.getSkillset());
						preparedStatement.setString(6, facultyProfileModel.getExperience());
						preparedStatement.setInt(7, facultyProfileModel.getFacultyId());
					}
				});

		if (value > 0) {
			return true;
		} else {
			return false;
		}
	}

	@Override
	public boolean isDeleteFacutlyProfile(int facultyId) {
		int value = template.update("delete from facultyprofile where facultyId=?", new PreparedStatementSetter() {

			@Override
			public void setValues(PreparedStatement preparedStatement) throws SQLException {
				preparedStatement.setInt(1, facultyId);
			}
		});

		if (value > 0) {
			return true;
		} else {
			return false;
		}
	}
}