package com.lab.utils;

import java.io.*;
import java.nio.charset.StandardCharsets;

public class CommonUtils {
    public static byte[] readFile(File file) {
        StringBuilder output = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                output.append(line);
            }
        } catch (IOException e) {
            throw new RuntimeException("Can not read file " + file.getPath());
        }
        return output.toString().getBytes(StandardCharsets.UTF_8);
    }

    public static void writeFile(File file, byte[] data) {
        try (FileOutputStream fos = new FileOutputStream(file)) {
            // Write the entire byte array to the file
            fos.write(data);
            System.out.println("Data successfully written to " + file.getPath() + " using FileOutputStream.");

        } catch (IOException e) {
            System.err.println("An error occurred while writing the file: " + e.getMessage());
            throw new RuntimeException("Can not write file " + file.getPath());
        }
    }
}
