package com.lab.commands;

import com.lab.directory.Staging;
import com.lab.directory.Working;
import com.lab.exceptions.RepoException;
import com.lab.models.Repository;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.List;

import static com.lab.utils.CommonUtils.writeFile;

public class Reset implements ICommand {
    @Override
    public boolean execute(List<String> args, StringBuilder output) {
        try {
            List<String> commitIdList = Repository.getCommitList();
            int n = commitIdList.size();
            if(args.get(0).equals("--soft")) {
                File workingFile = new Working().getFile();
                if(args.size() == 1) {
                    Repository.removeCommit(commitIdList.get(n - 1));
                    writeFile(workingFile, commitIdList.get(n-2).getBytes(StandardCharsets.UTF_8));
                } else {
                    int i = n-1;
                    while (!commitIdList.get(i).equals(args.get(1))) {
                        Repository.removeCommit(commitIdList.get(i));
                        i--;
                    }
                    writeFile(workingFile, commitIdList.get(i).getBytes(StandardCharsets.UTF_8));
                }
                return true;
            } else if (args.get(0).equals("--hard")) {
                File stagingFile = new Staging().getFile();
                File workingFile = new Working().getFile();
                if(args.size() == 1) {
                    Repository.removeCommit(commitIdList.get(n-1));
                    writeFile(workingFile, commitIdList.get(n-2).getBytes(StandardCharsets.UTF_8));
                    writeFile(stagingFile, commitIdList.get(n-2).getBytes(StandardCharsets.UTF_8));
                } else {
                    int i = n-1;
                    while (!commitIdList.get(i).equals(args.get(1))) {
                        Repository.removeCommit(commitIdList.get(i));
                        i--;
                    }
                    writeFile(workingFile, commitIdList.get(i).getBytes(StandardCharsets.UTF_8));
                    writeFile(stagingFile, commitIdList.get(i).getBytes(StandardCharsets.UTF_8));
                }
                return true;
            }
            return false;
        } catch (Exception e) {
            throw new RepoException("Can not reset");
        }
    }
}
