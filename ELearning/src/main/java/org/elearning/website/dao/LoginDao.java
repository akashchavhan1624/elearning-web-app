package org.elearning.website.dao;



public interface LoginDao {

	boolean isValidUser(String userName, String password);
}