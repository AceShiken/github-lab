package com.lab.commands;

import com.lab.models.Repository;

import java.util.List;

public class Log implements ICommand {
    @Override
    public boolean execute(List<String> args, StringBuilder output) {
        try {
            output.append(Repository.getCommitLog());
            return true;
        } catch (Exception e) {
            throw new RuntimeException("No logs retrieved");
        }
    }}
