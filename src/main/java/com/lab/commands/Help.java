package com.lab.commands;

import java.util.List;

public class Help implements ICommand {
    @Override
    public boolean execute(List<String> args, StringBuilder output) {
        output.append("""
                add      : add changes from working repository to staging repository
                checkout : checkout to commitId, working, staging, local, remote
                commit   : argument -m "<message>" commits your changes to local repository
                diff     : diff without argument (working vs staging)
                                with argument (<layer1> <layer2>)
                                with argument (<commit_id>)
                init     : initialises all repositories with default sample.text file
                log      : gives commit history
                reset    : with argument (--soft) deletes last commit
                           with argument (--hard) deletes last commit and restores file
                           with argument (--soft/--hard) <commit_id> resets file to specific commitId
                status   : gives current status of sample.text file in all given environments
                """);
        return true;
    }
}
