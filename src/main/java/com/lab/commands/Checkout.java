package com.lab.commands;

import com.lab.directory.Local;
import com.lab.directory.Remote;
import com.lab.directory.Staging;
import com.lab.directory.Working;
import com.lab.exceptions.RepoException;
import com.lab.models.Repository;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.List;

import static com.lab.utils.CommonUtils.readFile;
import static com.lab.utils.CommonUtils.writeFile;

public class Checkout implements ICommand{
    @Override
    public boolean execute(List<String> args, StringBuilder output) {
        try {
            String argument = args.getFirst();
            switch (argument) {
                case "local" -> {
                    File localFile = new Local().getFile();
                    File workingFile = new Working().getFile();
                    writeFile(workingFile, readFile(localFile));
                    return true;
                }
                case "staging" -> {
                    File stagingFile = new Staging().getFile();
                    File workingFile = new Working().getFile();
                    writeFile(workingFile, readFile(stagingFile));
                    return true;
                }
                case "remote" -> {
                    File remoteFile = new Remote().getFile();
                    File workingFile = new Working().getFile();
                    writeFile(workingFile, readFile(remoteFile));
                    return true;
                }
                case "working" -> {
                    return true;
                }
                default -> {
                    String commitChange = Repository.getCommitChange(argument);
                    if(commitChange == null) {
                        throw new RepoException("Incorrect commit id");
                    }
                    File workingFile = new Working().getFile();
                    writeFile(workingFile, commitChange.getBytes(StandardCharsets.UTF_8));
                }
            }
            return true;
        } catch (Exception e) {
            output.append(e.getMessage());
            return false;
        }
    }
}
