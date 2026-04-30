package org.elearning.admin.dao;

import org.elearning.admin.model.UserProfileModel;

public interface UserDao {

	boolean isAddUser(UserProfileModel userProfileModel);

	boolean isBuyCourse(int id, String userName);

}