package com.lab.commands;

import com.lab.directory.Local;
import com.lab.directory.Remote;
import com.lab.directory.Staging;
import com.lab.directory.Working;
import com.lab.exceptions.RepoException;

import java.io.File;
import java.util.List;

public class Init implements ICommand {
    @Override
    public boolean execute(List<String> args, StringBuilder output) {
        try {
            File localFile = new File(new Local().getPath());
            File remoteFile = new File(new Remote().getPath());
            File stagingFile = new File(new Staging().getPath());
            File workingFile = new File(new Working().getPath());
            output.append(localFile.getAbsolutePath());
            return localFile.createNewFile() && remoteFile.createNewFile() &&
                    stagingFile.createNewFile() && workingFile.createNewFile();
        } catch (Exception e) {
            System.out.println(e);
            throw new RepoException("Can not initialise " + e.getMessage());
        }
    }
}
