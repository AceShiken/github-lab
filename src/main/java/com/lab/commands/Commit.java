package com.lab.commands;

import com.lab.directory.Local;
import com.lab.directory.Staging;
import com.lab.exceptions.RepoException;
import com.lab.models.Repository;

import java.util.List;

import static com.lab.utils.CommonUtils.readFile;
import static com.lab.utils.CommonUtils.writeFile;

public class Commit implements ICommand {
    @Override
    public boolean execute(List<String> args, StringBuilder output) {
        try {
            byte[] stagingData = readFile(new Staging().getFile());
            String commitId = Repository.addCommit(args.get(1));
            writeFile(new Local().getFile(), stagingData);
            output.append("Committed changes to local ").append(commitId);
            return true;
        } catch (Exception e) {
            throw new RepoException("Can not commit changes");
        }
    }
}
