package com.loose.coupling;

//UserDtabase is tightly coupled with this class as we are creating the instance and use.
public class UserManager {
    private UserDataProvider userDataProvider;
    public UserManager(UserDataProvider userDataProvider) {
        this.userDataProvider = userDataProvider;
    }
    public String getUserInfo(){
        return userDataProvider.getUserDetails();
    }

}
