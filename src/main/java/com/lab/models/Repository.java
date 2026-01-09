package com.lab.models;

import com.lab.directory.Staging;
import com.lab.manager.HashingManager;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import static com.lab.utils.CommonUtils.readFile;

public class Repository {
    private static final TreeMap<String, String> commitToChangeMap = new TreeMap<>();
    private static final Map<String, String> commitToMessage = new HashMap<>();

    public static String getCommitChange(String commitId) {
        return commitToChangeMap.getOrDefault(commitId, null);
    }

    public static String addCommit(String message) {
        byte[] staging = readFile(new File(new Staging().getPath()));
        String commitId = HashingManager.sha1(staging);
        commitToChangeMap.put(commitId, new String(staging));
        commitToMessage.put(commitId, message);
        return commitId;
    }

    public static void removeCommit(String commitId) {
        commitToChangeMap.remove(commitId);
        commitToMessage.remove(commitId);
    }

    public static List<String> getCommitList() {
        return commitToChangeMap.sequencedEntrySet().stream().map(x -> x.getKey()).toList();
    }

    public static String getCommitLog() {
        StringBuilder logOutput = new StringBuilder();
        for(Map.Entry<String, String> entry :commitToChangeMap.entrySet()) {
            logOutput.append(entry.getKey()).append(" : ").append(commitToMessage.get(entry.getKey())).append("\n");
        }
        return logOutput.toString();
    }
}
