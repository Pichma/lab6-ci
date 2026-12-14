package org.example;

import com.google.gson.Gson;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Main {
    private static final Logger log = LogManager.getLogger(Main.class);

    record Info(String app, String version) {}

    public static void main(String[] args) {
        System.out.println("Программа запущена");
        log.info("Приложение запущено");
        String json = new Gson().toJson(new Info("build-automation-app", "1.0.0-SNAPSHOT"));
        log.info("JSON: {}", json);
        System.out.println("JSON: " + json);
    }
}