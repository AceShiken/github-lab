package com.lab.commands;

import com.lab.directory.Local;
import com.lab.directory.Remote;
import com.lab.directory.Staging;
import com.lab.directory.Working;

import java.util.List;

import static com.lab.utils.CommonUtils.readFile;

public class Status implements ICommand {
    @Override
    public boolean execute(List<String> args, StringBuilder output) {
        String workingData = new String(readFile(new Working().getFile()));
        String stagingData = new String(readFile(new Staging().getFile()));
        String localData = new String(readFile(new Local().getFile()));
        String remoteData = new String(readFile(new Remote().getFile()));
        if(!workingData.equals(stagingData)) {
            output.append("unstaged changes, add changes required");
        } else if (!stagingData.equals(localData)) {
            output.append("all changes staged, commit changes required");
        } else if(!localData.equals(remoteData)){
            output.append("all changes committed, push required");
        } else {
            output.append("no changes");
        }
        return true;
    }
}
