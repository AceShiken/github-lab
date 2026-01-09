package com.lab.manager;

import name.fraser.neil.plaintext.diff_match_patch;

import java.nio.charset.StandardCharsets;
import java.util.LinkedList;

public class DiffManager {
    private final diff_match_patch dmp = new diff_match_patch();

    public String diffText(byte[] aBytes, byte[] bBytes, String aLabel, String bLabel) {
        String a = new String(aBytes == null ? new byte[0] : aBytes, StandardCharsets.UTF_8);
        String b = new String(bBytes == null ? new byte[0] : bBytes, StandardCharsets.UTF_8);

        LinkedList<diff_match_patch.Diff> diffs = dmp.diff_main(a, b);
        dmp.diff_cleanupSemantic(diffs);

        StringBuilder sb = new StringBuilder();
        sb.append("--- ").append(aLabel).append("\n");
        sb.append("+++ ").append(bLabel).append("\n");

        // Simple line-ish formatting: prefix operations and keep output readable.
        for (diff_match_patch.Diff d : diffs) {
            String text = d.text;
            if (text.isEmpty()) continue;
            switch (d.operation) {
                case EQUAL -> appendPrefixed(sb, " ", text);
                case INSERT -> appendPrefixed(sb, "+", text);
                case DELETE -> appendPrefixed(sb, "-", text);
            }
        }
        return sb.toString();
    }

    private static void appendPrefixed(StringBuilder sb, String prefix, String text) {
        // Split by lines while preserving last line if no newline.
        String[] parts = text.split("\n", -1);
        for (int i = 0; i < parts.length; i++) {
            String line = parts[i];
            // Avoid emitting an extra empty final line if text ended with '\n'
            if (i == parts.length - 1 && line.isEmpty()) continue;
            sb.append(prefix).append(line).append("\n");
        }
    }
}
