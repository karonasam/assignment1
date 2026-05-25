package com.example.assignment1;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;

@Configuration
public class CoffeeConfig {

    @Bean(name = "coffee1")
    public Coffee coffee1(){
       Coffee coffee =new Coffee();
        coffee.setCode("#1");
        coffee.setName("Arabica");
        coffee.setPrice(5.0);
        coffee.setIsAvailable(true);

        return coffee;
    }
    @Bean(name = "coffee2")
    public Coffee coffee2(){
        Coffee coffee =new Coffee();
        coffee.setCode("#2");
        coffee.setName("Espresso");
        coffee.setPrice(4.0);
        coffee.setIsAvailable(false);
        return coffee;
    }
    @Bean(name = "coffee3")
    public Coffee coffee3(){
        Coffee coffee =new Coffee();
        coffee.setCode("#3");
        coffee.setName("Mocha");
        coffee.setPrice(3.5);
        coffee.setIsAvailable(false);
        return coffee;
    }

    @Bean
    public ArrayList<Coffee> coffeeArrayList(){
         ArrayList<Coffee> list = new ArrayList<>();

         list.add(coffee1());
         list.add(coffee2());
         list.add(coffee3());

         return list;

    }

}

