package com.alyqamar.records;

import java.util.Optional;

public record Person(String firstName, String lastName, Optional<String> nickName) {
    // Canonical Constructor
//    public Person (String firstName, String lastName){
//        this.firstName = firstName;
//        this.lastName = lastName.toLowerCase();
//    }

    //Compact Constructor
    public Person {
        lastName = lastName.toLowerCase();
    }

    public Person(String firstName, String lastName) {
        this(firstName,lastName.toLowerCase(),Optional.empty());
    }

    public String lastName() {
        return lastName.toUpperCase();
    }

    public Optional<String> firstNameAsOptional() {
        return Optional.ofNullable(this.firstName);
    }


}
