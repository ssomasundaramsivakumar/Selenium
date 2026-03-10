package org.cmpny.Pages;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadProperties {
    public static void main(String[] args) throws IOException {
        Properties prop = new Properties();
        prop.load(new FileInputStream("./testdata.properties"));
        String txt=prop.getProperty("password");
        System.out.println(txt);
    }
}
