package com.amadita.hooks;

import io.cucumber.java.Before;
import io.cucumber.java.After;

public class TestHooks {

    @Before
    public void setup() {
        System.out.println("Setting up test environment...");
    }

    @After
    public void teardown() {
        System.out.println("Cleaning up test environment...");
    }
}
