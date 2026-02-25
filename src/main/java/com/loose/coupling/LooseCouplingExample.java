package com.loose.coupling;

public class LooseCouplingExample {
public static void main(String[] args){
    UserDataProvider dataProvider=new UserDatabaseProvider();
    UserManager userManagerWithDB=new UserManager(dataProvider);
    System.out.println(userManagerWithDB.getUserInfo());

    WebServiceDataProvider wbcDataProvider=new WebServiceDataProvider();
    UserManager userManagerWithWebsvc=new UserManager(wbcDataProvider);
    System.out.println(userManagerWithWebsvc.getUserInfo());

}
}
