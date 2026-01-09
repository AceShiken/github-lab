package com.lab.commands;

import com.lab.models.Repository;

import java.util.List;

public interface ICommand {
    boolean execute(List<String> args, StringBuilder output);
}
