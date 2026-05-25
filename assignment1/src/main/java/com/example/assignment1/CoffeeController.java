package com.example.assignment1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;


@RestController
public class CoffeeController {

private final ArrayList<Coffee> coffeeArrayList;


    public CoffeeController(ArrayList<Coffee> coffeeArrayList) {
        this.coffeeArrayList = coffeeArrayList;
    }
    @GetMapping ("/api/coffee")
    public ArrayList<Coffee> getCoffeeArrayList(){
        return coffeeArrayList;
    }
}



