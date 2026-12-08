package com.example.greeter;

public final class Greeter {

    public String greet(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name must not be blank");
        }
        return "Hello, " + name.trim() + "!";
    }
}
// trigger TI non-skip run 20261208T113702Z
