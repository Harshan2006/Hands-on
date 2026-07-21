package com.cognizant.logging.exercise3;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LogbackAppenderExample {

    private static final Logger logger =
            LoggerFactory.getLogger(LogbackAppenderExample.class);

    public static void main(String[] args) {

        logger.info("Application started");

        logger.warn("This is a warning");

        logger.error("This is an error");

    }
}