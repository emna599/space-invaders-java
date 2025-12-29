// Logger.java - SINGLETON PATTERN
package com.spaceinvaders.utils;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Logger {
    private static Logger instance;
    private PrintWriter logWriter;
    private DateTimeFormatter formatter;
    
    private Logger() {
    try {
        logWriter = new PrintWriter(new FileWriter("game.log", true), true);
        formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        writeLog("INFO", "Logger initialized"); // <- OK, pas de boucle
    } catch (IOException e) {
        System.err.println("Failed to initialize logger: " + e.getMessage());
    }
}

    
    public static Logger getInstance() {
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }
    
    public static void log(String type, String message) {
        getInstance().writeLog(type, message);
    }
    
    private void writeLog(String type, String message) {
        if (logWriter != null) {
            String timestamp = LocalDateTime.now().format(formatter);
            String logEntry = String.format("[%s] [%s] %s", timestamp, type, message);
            logWriter.println(logEntry);
            System.out.println(logEntry); // Aussi afficher dans console
        }
    }
    
    public static void close() {
        if (instance != null && instance.logWriter != null) {
            instance.log("INFO", "Logger closing");
            instance.logWriter.close();
        }
    }
}