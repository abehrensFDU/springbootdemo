package com.example.demo;


//this class must be public for it to pass through Jackson 3 (JSON)
//https://medium.com/@AlexanderObregon/using-java-records-with-spring-boot-dtos-619ff1484495
//The professor mentioned it in a standup so i wanted to include records to allow for data transfer objects
public record MessageData(String userInput) {
    //expects JSON { "userInput": "hello" }
}

//records are nice cuz you don't have to make the getters or anything, they are made for you!
//They can have variables and methods, and give you built in toString and equals methods!