package org.akbhai;

import java.util.List;
import java.util.Map;

public class UserService {
//    private Map<Integer,String> username;
//    UserService(Map<Integer,String> username){
//        this.username = username;
//        System.out.println("UserService bean is created.");
//    }
//    public String getName(int key){
//        return username.get(key);
//    }

    public void init(){
        System.out.println("Post construct phase");
    }
    public void cleanup (){
        System.out.println("Pre Destroy phase");
    }
}
