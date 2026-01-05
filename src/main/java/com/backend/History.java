package com.backend;

import java.io.*;

public class History {

    /**
     * Save a new content in the history file
     * @param conversion
     */
    public void save(String conversion) {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter("./src/main/java/com/backend/history.txt", true));

            if (this.existContent()) {
                writer.newLine();
            }

            writer.write(conversion);
            writer.close();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Read the content saved in the history file
     * @return String
     */
    public String read() {
        try {
            String line;
            StringBuilder history = new StringBuilder();
            BufferedReader reader = new BufferedReader(new FileReader("./src/main/java/com/backend/history.txt"));

            while ((line = reader.readLine()) != null) {
                if (!history.isEmpty()) {
                    history.append("\n");
                }

                history.append(line);
            }

            reader.close();
            return history.toString();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Validate if already exists a content saved in the history file
     * @return boolean
     */
    private boolean existContent() {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("./src/main/java/com/backend/history.txt"));
            int firstChar = reader.read();
            return firstChar != -1;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
