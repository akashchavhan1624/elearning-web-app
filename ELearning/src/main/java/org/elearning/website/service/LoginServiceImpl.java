package org.elearning.website.service;

import org.elearning.website.dao.LoginDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service("loginService")
public class LoginServiceImpl implements LoginService {

	@Autowired
	LoginDao loginDao;

	@Override
	public boolean isValidUser(String userName, String password) {
		return loginDao.isValidUser(userName, password);
	}
}