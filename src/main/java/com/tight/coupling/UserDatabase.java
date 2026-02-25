package com.tight.coupling;

//A-MYSQL,PostgreSQL
//B-Web Service,MongoDB
//If there is change in the database
public class UserDatabase {
    public String getUserDetails(){
        //Directly access database here
        return "User Details from database.";
    }
}
