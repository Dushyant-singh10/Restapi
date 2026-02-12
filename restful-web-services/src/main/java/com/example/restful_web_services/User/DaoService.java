package com.example.restful_web_services.User;

import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;

@Component
public class DaoService {
    //used to store details in the database use jpa/hibernate
    //UserDaoservice > static list
    //public List<User> findAll(){
    //public User save (User user){
    //public User findOne(int id){
    private static List<User> users =new ArrayList<>();
    static{
        users.add(new User(1,"Dushyant", LocalDate.now().minusYears(30)));
        users.add(new User(2,"Dushyant singh", LocalDate.now().minusYears(25)));
        users.add(new User(3,"Manish", LocalDate.now().minusYears(31)));
        users.add(new User(4,"Rahul", LocalDate.now().minusYears(29)));

    }


    public List<User> findAll() {
        return users;
    }


   /* public User findOne(int id){
        return users.stream()
                .filter(user -> user.getId() == id)
                .findFirst()
                .orElse(null);
    }*/


    public User findOne(int id){
        for(User user: users){
            if(user.getId()==id){
                return user;
            }
        }
        return  null;

    }
}
