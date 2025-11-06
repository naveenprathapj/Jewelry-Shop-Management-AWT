package com.jewellery.shop.storage;

import com.jewellery.shop.AppState;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class FileHandler {
    private static final String DATA_DIR = "resources/data";
    private static final String DATA_FILE = DATA_DIR + "/appstate.ser";

    public static AppState load() {
        try {
            Path dir = Paths.get(DATA_DIR);
            if (!Files.exists(dir)) {
                Files.createDirectories(dir);
            }
            Path file = Paths.get(DATA_FILE);
            if (!Files.exists(file)) {
                return new AppState();
            }
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(DATA_FILE))) {
                Object obj = ois.readObject();
                if (obj instanceof AppState) {
                    return (AppState) obj;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new AppState();
    }

    public static void save(AppState state) {
        try {
            Path dir = Paths.get(DATA_DIR);
            if (!Files.exists(dir)) {
                Files.createDirectories(dir);
            }
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
                oos.writeObject(state);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
