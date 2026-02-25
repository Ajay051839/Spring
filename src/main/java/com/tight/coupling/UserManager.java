package com.tight.coupling;

//UserDtabase is tightly coupled with this class as we are creating the instance and use.
public class UserManager {
    private UserDatabase userDatabase=new UserDatabase();
    public String getUserInfo(){
        return userDatabase.getUserDetails();
    }
}
