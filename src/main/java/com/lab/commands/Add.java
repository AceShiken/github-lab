package com.lab.commands;

import com.lab.directory.Staging;
import com.lab.directory.Working;

import java.io.File;
import java.util.List;

import static com.lab.utils.CommonUtils.readFile;
import static com.lab.utils.CommonUtils.writeFile;

public class Add implements ICommand{
    @Override
    public boolean execute(List<String> args, StringBuilder output) {
        try {
            File workingFile = new Working().getFile();
            File stagingFile = new Staging().getFile();
            writeFile(stagingFile, readFile(workingFile));
            return true;
        } catch (Exception e) {
            output.append(e.getMessage());
            return false;
        }
    }
}
