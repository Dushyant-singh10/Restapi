package com.example.restful_web_services.Controllers;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorldController {
    @GetMapping(path="/helloworld")
    public String helloworld(){
        return "helloworld";
    }
    @GetMapping(path="/helloworldbean")
    public Hello_World_Bean helloworldbean(){
        return new Hello_World_Bean("helloworld");
    }
             //path parameters
    //users/{id}todos/{id} =>{name}
    // /hello-world/path-variable/dushyant
    @GetMapping("/helloworldb/path-variable/{name}")
    public Hello_World_Bean helloworldb(@PathVariable String name){
        return new Hello_World_Bean(
                String.format( "helloworld , %s",name));

    }
}//so path parameters are just variable values
