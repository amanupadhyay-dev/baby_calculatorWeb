package com.integreated.beans;

public class ContactBean {

	private String userName;
	private String userEmail;
	private String userMobileNo;
	private String querySubject;
	private String queryDescription;
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getUserEmail() {
		return userEmail;
	}
	public void setUserEmail(String userEmail) {
		this.userEmail = userEmail;
	}
	public String getUserMobileNo() {
		return userMobileNo;
	}
	public void setUserMobileNo(String userMobileNo) {
		this.userMobileNo = userMobileNo;
	}
	public String getQuerySubject() {
		return querySubject;
	}
	public void setQuerySubject(String querySubject) {
		this.querySubject = querySubject;
	}
	public String getQueryDescription() {
		return queryDescription;
	}
	public void setQueryDescription(String queryDescription) {
		this.queryDescription = queryDescription;
	}
	@Override
	public String toString() {
		return "ContactBean [userName=" + userName + ", userEmail=" + userEmail + ", userMobileNo=" + userMobileNo
				+ ", querySubject=" + querySubject + ", queryDescription=" + queryDescription + "]";
	}
	
	
}
