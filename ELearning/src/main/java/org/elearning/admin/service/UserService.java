package org.elearning.admin.service;

import org.elearning.admin.model.UserProfileModel;

public interface UserService {

    boolean isAddUser(UserProfileModel userProfileModel);

    boolean isBuyCourse(int id, String userName);

}