package com.lab.commands;

import com.lab.directory.Local;
import com.lab.directory.Remote;
import com.lab.directory.Staging;
import com.lab.directory.Working;
import com.lab.exceptions.RepoException;
import com.lab.manager.DiffManager;
import com.lab.models.Repository;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.List;

import static com.lab.utils.CommonUtils.readFile;

public class Diff implements ICommand {
    @Override
    public boolean execute(List<String> args, StringBuilder output) {
        int n = args.size();
        if(n==0) {
            output.append(
                new DiffManager().diffText(readFile(new Staging().getFile()),
                        readFile(new Working().getFile()),
                        "------STAGING-------",
                        "------WORKING-------")
            );
            return true;
        } else if(n==2) {
            String from = args.get(0);
            String to = args.get(1);
            File fromFile = from.equals("local") ?
                    new Local().getFile() :
                    from.equals("staging") ?
                            new Staging().getFile() :
                            from.equals("remote") ?
                                    new Remote().getFile() :
                                    new Working().getFile();
            File toFile = to.equals("local") ?
                    new Local().getFile() :
                    from.equals("staging") ?
                            new Staging().getFile() :
                            from.equals("remote") ?
                                    new Remote().getFile() :
                                    new Working().getFile();
            output.append(
                    new DiffManager().diffText(readFile(toFile), readFile(fromFile), to, from)
            );
            return true;
        } else if(n==1) {
            String commitId = args.getFirst();
            String data = Repository.getCommitChange(commitId);
            if(data == null) {
                throw new RepoException("Incorrect commit id");
            }
            output.append(
                    new DiffManager().diffText(readFile(new Working().getFile()),
                            data.getBytes(StandardCharsets.UTF_8),
                            commitId,
                            "------WORKING-------")
            );
            return true;
        }
        return false;
    }
}
