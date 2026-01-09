package com.lab.manager;

import com.lab.exceptions.RepoException;
import org.jetbrains.annotations.NotNull;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

public class HashingManager {
    private HashingManager() {}

    @NotNull
    public static String sha1(byte[] bytes) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-1");
            byte[] digest = md.digest(bytes);
            StringBuilder sb = new StringBuilder(digest.length * 2);
            for (byte b : digest) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (Exception e) {
            throw new RepoException("SHA-1 not available", e);
        }
    }

    @NotNull
    public static String sha1(@NotNull String text) {
        return sha1(text.getBytes(StandardCharsets.UTF_8));
    }
}
