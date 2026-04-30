package org.elearning.admin.dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.elearning.admin.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementSetter;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository("courseDao")
public class CourseDaoImpl implements CourseDao {

    @Autowired
    JdbcTemplate template;

    // ✅ Reusable RowMapper — no code duplication
    private RowMapper<CourseModel> courseRowMapper = new RowMapper<CourseModel>() {
        @Override
        public CourseModel mapRow(ResultSet rs, int rowNum) throws SQLException {
            CourseModel model = new CourseModel();
            model.setId(rs.getInt("courseId"));           // ✅ column name not position
            model.setName(rs.getString("courseName"));
            model.setFees(rs.getInt("fees"));
            model.setHour(rs.getInt("noOfHours"));
            model.setPath(rs.getString("banner"));        // ✅ DB=banner, Model=path
            model.setObjective(rs.getString("objectives"));
            model.setPreRequisite(rs.getString("prerequisites"));
            model.setType(rs.getString("type"));
            return model;
        }
    };

    @Override
    public boolean isAddCourse(CourseModel courseModel) {
        // ✅ Fixed: specify column names explicitly
        int value = template.update(
            "insert into course(courseName, fees, noOfHours, banner, objectives, prerequisites, type) values(?,?,?,?,?,?,?)",
            new PreparedStatementSetter() {
                @Override
                public void setValues(PreparedStatement ps) throws SQLException {
                    ps.setString(1, courseModel.getName());
                    ps.setInt(2, courseModel.getFees());
                    ps.setInt(3, courseModel.getHour());
                    ps.setString(4, courseModel.getPath());      // ✅ banner
                    ps.setString(5, courseModel.getObjective());  // ✅ objectives
                    ps.setString(6, courseModel.getPreRequisite()); // ✅ prerequisites
                    ps.setString(7, courseModel.getType());
                }
            });
        return value > 0;
    }

    @Override
    public List<CourseModel> getAllCourses() {
        // ✅ Using column names in mapper
        return template.query("SELECT * FROM course", courseRowMapper);
    }

    @Override
    public int getCourseId(String courseName) {
        try {
            return template.queryForObject(
                "SELECT courseId FROM course WHERE courseName=?",
                new Object[]{courseName}, Integer.class);  // ✅ parameterized query
        } catch (Exception e) {
            return 0;
        }
    }

    @Override
    public List<CourseModel> getCourseRecordById(int courseId) {
        return template.query(
            "SELECT * FROM course WHERE courseId=?",
            new Object[]{courseId}, courseRowMapper);  // ✅ reuse mapper
    }

    @Override
    public boolean isFinalUpdate(CourseModel model) {
        int value = template.update(
            "UPDATE course SET courseName=?, fees=?, noOfHours=?, banner=?, objectives=?, prerequisites=?, type=? WHERE courseId=?",
            new PreparedStatementSetter() {
                @Override
                public void setValues(PreparedStatement ps) throws SQLException {
                    ps.setString(1, model.getName());
                    ps.setInt(2, model.getFees());
                    ps.setInt(3, model.getHour());
                    ps.setString(4, model.getPath());
                    ps.setString(5, model.getObjective());
                    ps.setString(6, model.getPreRequisite());
                    ps.setString(7, model.getType());
                    ps.setInt(8, model.getId());
                }
            });
        return value > 0;
    }

    @Override
    public boolean isCourseDelete(int courseId) {
        int value = template.update(
            "DELETE FROM course WHERE courseId=?",
            new PreparedStatementSetter() {
                @Override
                public void setValues(PreparedStatement ps) throws SQLException {
                    ps.setInt(1, courseId);
                }
            });
        return value > 0;
    }

    @Override
    public String getCourseNameById(int courseId) {
        return template.queryForObject(
            "SELECT courseName FROM course WHERE courseId=?",
            new Object[]{courseId},
            new RowMapper<String>() {
                @Override
                public String mapRow(ResultSet rs, int rowNum) throws SQLException {
                    return rs.getString(1);
                }
            });
    }

    @Override
    public List<CourseModel> getAllCoursesExceptMyCourse(String userName) {

        List<CourseModel> allCourses = template.query(
            "SELECT * FROM course", courseRowMapper);  // ✅ reuse mapper

        List<CourseModel> myCourses = template.query(
            "SELECT c.* FROM course c " +
            "JOIN usercourse uc ON c.courseId = uc.courseId " +
            "JOIN userprofile up ON up.userId = uc.userId " +
            "WHERE up.emailId = ?",
            new Object[]{userName}, courseRowMapper);  // ✅ parameterized

        List<CourseModel> result = new ArrayList<>();
        for (CourseModel course : allCourses) {
            boolean found = false;
            for (CourseModel my : myCourses) {
                if (course.getId() == my.getId()) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                result.add(course);
            }
        }
        return result;
    }

    @Override
    public List<CourseModel> getMyCourses(String userName) {

        List<CourseModel> allCourses = template.query(
            "SELECT * FROM course", courseRowMapper);  // ✅ reuse mapper

        List<CourseModel> myCourses = template.query(
            "SELECT c.* FROM course c " +
            "JOIN usercourse uc ON c.courseId = uc.courseId " +
            "JOIN userprofile up ON up.userId = uc.userId " +
            "WHERE up.emailId = ?",
            new Object[]{userName}, courseRowMapper);  // ✅ parameterized

        List<CourseModel> result = new ArrayList<>();
        for (CourseModel course : allCourses) {
            boolean found = false;
            for (CourseModel my : myCourses) {
                if (course.getId() == my.getId()) {
                    found = true;
                    break;
                }
            }
            if (found) {
                result.add(course);
            }
        }
        return result;
    }
}