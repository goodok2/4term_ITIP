package org.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Main {

    private static final Logger logger = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {

        logger.info("Приложение запущено");

        User user = new User("Egor", 21);

        try {
            String json = JsonUtil.toJson(user);
            logger.info("Сериализация: " + json);

            User restored = JsonUtil.fromJson(json, User.class);
            logger.info("Десериализация: " + restored);

        } catch (Exception e) {
            logger.error("Ошибка: ", e);
        }
    }
}