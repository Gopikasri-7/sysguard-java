package org.example;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Logger {
    private static final String FILE = "sysguard_output.txt";
    private static final DateTimeFormatter TF = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public static synchronized void log(String msg) {
        String ts = LocalDateTime.now().format(TF);
        String line = ts + " | " + msg;
        System.out.println(line);
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE, true))) {
            pw.println(line);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
