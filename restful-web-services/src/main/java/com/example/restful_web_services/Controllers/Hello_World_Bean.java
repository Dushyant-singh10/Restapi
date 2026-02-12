package com.example.restful_web_services.Controllers;

import org.springframework.stereotype.Component;

public class Hello_World_Bean {
    private String message;
    public Hello_World_Bean(String message){

        this.message=message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    @Override
    public String toString() {
        return "helloworldbean [ message=" +message+"]";
    }
}
