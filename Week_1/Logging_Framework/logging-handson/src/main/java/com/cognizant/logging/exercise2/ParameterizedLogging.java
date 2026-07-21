package com.cognizant.logging.exercise2;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ParameterizedLogging {

    private static final Logger logger =
            LoggerFactory.getLogger(ParameterizedLogging.class);

    public static void main(String[] args) {

        String username = "Harshan";
        int marks = 95;

        logger.info("Student {} scored {} marks.", username, marks);

        logger.debug("Debugging student {} details.", username);

        logger.error("Unable to fetch marks for student {}.", username);

    }
}