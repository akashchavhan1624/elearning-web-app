package org.elearning.admin.model;

public class UserProfileModel {

	private int userId;
	private String name;
	private String mobileNo;
	private String emailId;
	private String password;

	public UserProfileModel() {
		super();
	}

	public UserProfileModel(int userId, String name, String mobileNo, String emailId, String password) {
		super();
		this.userId = userId;
		this.name = name;
		this.mobileNo = mobileNo;
		this.emailId = emailId;
		this.password = password;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	@Override
	public String toString() {
		return "UserProfileModel [userId=" + userId + ", name=" + name + ", mobileNo=" + mobileNo + ", emailId="
				+ emailId + ", password=" + password + "]";
	}
}