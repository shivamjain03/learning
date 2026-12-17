package com.example.learning_shivam.design_patterns.bheavioural.mediator;

public class MediatorExample {
    // Group chat system
    // Problem :  each user has to send message to rest n-1 users one by one..

    // Solution : Multple participants communicate through a central chat mediator

    // one interface as mediator and one impl class of this interface which implement sendMessage() method

    // sendMessage will have sender user and message as a parameter and it will iterator all other users
     // to send the message to everyone

}
