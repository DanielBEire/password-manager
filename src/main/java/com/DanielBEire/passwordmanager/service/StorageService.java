package com.DanielBEire.passwordmanager.service;

import com.DanielBEire.passwordmanager.model.PasswordEntry;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class StorageService {
    private final String filePath;

    public StorageService(String filePath) {
        this.filePath = filePath;
    }

    @SuppressWarnings("unchecked")
    public List<PasswordEntry> loadEntries() {
        File file = new File(filePath);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (List<PasswordEntry>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Could not load password file. It might be corrupted.");
            return new ArrayList<>();
        }
    }

    public void saveEntries(List<PasswordEntry> entries) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
            oos.writeObject(entries);
        }
    }
}
