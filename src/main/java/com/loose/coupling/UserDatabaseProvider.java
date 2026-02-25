package com.loose.coupling;

//A-MYSQL,PostgreSQL
//B-Web Service,MongoDB
//If there is change in the database

public class UserDatabaseProvider implements UserDataProvider {
    @Override //bydefault already overwrittting
    public String getUserDetails(){
        //Directly access database here
        return "User Details from database.";
    }
}
