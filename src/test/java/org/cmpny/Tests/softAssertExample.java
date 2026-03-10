package org.cmpny.Tests;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class softAssertExample {

        @Test
        public void softAssert() {

            SoftAssert soft = new SoftAssert();

            soft.assertTrue(true, "This should pass");
            soft.assertEquals(5, 6, "Values should match");
            System.out.println("Sample text");

            soft.assertAll(); // mandatory
        }
    }

