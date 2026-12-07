package com.example.task01;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class Task01Main {
    public static void main(String[] args) throws IOException, InterruptedException {
        // здесь вы можете вручную протестировать ваше решение, вызывая реализуемый
        // метод и смотря результат
        // например вот так:

        /*
         * System.out.println(extractSoundName(new
         * File("task01/src/main/resources/3727.mp3")));
         */
    }

    public static String extractSoundName(File file) throws IOException, InterruptedException {
        ProcessBuilder builder = new ProcessBuilder();
        builder.command(
                "ffprobe",
                "-v", "error",
                "-of", "flat",
                "-show_format",
                file.toPath().toString());
        Process process = builder.start();
        String result = "";
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(process.getInputStream(), StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith("format.tags.title=")) {
                    result = line.substring("format.tags.title=".length()).replaceAll("^\"|\"$", "");
                }
            }
        }
        int exitCode = process.waitFor();
        if (exitCode != 0) {
            throw new RuntimeException("oopsie");
        }
        return result;
    }
}
