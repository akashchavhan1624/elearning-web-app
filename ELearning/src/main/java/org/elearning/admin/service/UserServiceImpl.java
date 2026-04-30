package org.elearning.admin.service;

import org.elearning.admin.dao.UserDao;
import org.elearning.admin.model.UserProfileModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service("userService")
public class UserServiceImpl implements UserService {

    @Autowired
    private UserDao userDao;

    @Override
    public boolean isAddUser(UserProfileModel userProfileModel) {
        return userDao.isAddUser(userProfileModel);
    }

    @Override
    public boolean isBuyCourse(int id, String userName) {
        return userDao.isBuyCourse(id, userName);
    }
}