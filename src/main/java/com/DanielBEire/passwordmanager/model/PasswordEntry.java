package com.DanielBEire.passwordmanager.model;

import java.io.Serializable;
import java.util.Arrays;

public class PasswordEntry implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String website;
    private final String username;
    private final byte[] salt;
    private final byte[] iv;
    private final byte[] encryptedPassword;

    public PasswordEntry(String website, String username, byte[] salt, byte[] iv, byte[] encryptedPassword) {
        this.website = website;
        this.username = username;
        this.salt = salt;
        this.iv = iv;
        this.encryptedPassword = encryptedPassword;
    }

    public String getWebsite() { return website; }
    public String getUsername() { return username; }
    public byte[] getSalt() { return Arrays.copyOf(salt, salt.length); }
    public byte[] getIv() { return Arrays.copyOf(iv, iv.length); }
    public byte[] getEncryptedPassword() { return Arrays.copyOf(encryptedPassword, encryptedPassword.length); }
}