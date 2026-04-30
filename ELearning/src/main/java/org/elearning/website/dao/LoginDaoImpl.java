package org.elearning.website.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository("loginDao")
public class LoginDaoImpl implements LoginDao {

    @Autowired
    private JdbcTemplate template;

    private static final String USER_PROFILE = "userprofile";

    @Override
    public boolean isValidUser(String userName, String password) {

        try {
            String sql = "SELECT COUNT(*) FROM " + USER_PROFILE + " WHERE TRIM(emailId)=? AND TRIM(password)=?";

            Integer count = template.queryForObject(
                    sql,
                    new Object[]{userName.trim(), password.trim()},
                    Integer.class
            );

            return count != null && count > 0;

        } catch (Exception e) {
            System.out.println("Login Error: " + e.getMessage());
            return false;
        }
    }
}