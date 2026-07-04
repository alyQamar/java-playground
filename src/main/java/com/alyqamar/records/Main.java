package com.alyqamar.records;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.stream.Stream;

public class Main {
    private static final Logger log = LoggerFactory.getLogger(Main.class);


    public static void main(String[] args) {
        var person1 = new Person("Aly", "Qamar");
        var person2 = new Person("Aly", "Qamar");
        var person3 = new Person("Ahmed", "Muhammed");

        log.info("firstname: {}", person1.firstName());
        log.info("lastname: {}", person1.lastName());
        log.info("toString: {}", person1);

        log.info("firstname: {}", person2.firstName());
        log.info("lastname: {}", person2.lastName());
        log.info("toString: {}", person2);

        log.info("firstname: {}", person3.firstName());
        log.info("lastname: {}", person3.lastName());
        log.info("toString: {}", person3);

        log.info("person1 == person2: {}", person1 == person2);
        log.info("person1 equals person2:  {}", person1.equals(person2));
        log.info("person1 equals person3: {}", person1.equals(person3));

        log.info("person1 hashcode: {}", person1.hashCode());
        log.info("person2 hashcode: {}", person2.hashCode());
        log.info("person3 hashcode: {}", person3.hashCode());

        //--------------------------------------------------------
        var task1 = new Task("submit report", LocalDate.now());//canonical constructor
        var task2 = new Task("submit report");//non-canonical constructor

        log.info("task1: {}", task1);
        log.info("task2: {}", task2);
        //--------------------------------------------------------
        //Record Immutability
        var members = new ArrayList<String>();
        members.add("Aly");
        members.add("Ahmed");

        var team1 = new Team("Team 1", members);

        log.info("team1: {}", team1);

        members.add("Zaki");

        log.info("team1: {}", team1);
        //--------------------------------------------------------
        //Static Members
        log.info("{}",Price.usd(10.50));
        log.info("{}",Price.egp(10.51));
        //--------------------------------------------------------
        // Record Implementing Interfaces
        var emailTemplate = new EmailTemplate("Hi %s, Welcome...");

        Stream.of("Sam","mike","jake")
                .map(emailTemplate)
                .forEach(log::info);


    }
}
