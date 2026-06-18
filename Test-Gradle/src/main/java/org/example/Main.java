package org.example;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Scanner;

public class Main {

    private static final Logger logger = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        logger.info("Программа запущена");

        Scanner scanner = new Scanner(System.in);
        logger.info("Введите строку: ");
        String input = scanner.nextLine();

        // Используем Apache Commons Lang3
        String result = StringUtils.reverse(input);

        logger.info("Результат: {}", result);
        logger.info("Программа завершена");
    }
}
