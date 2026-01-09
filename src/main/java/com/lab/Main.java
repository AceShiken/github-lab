package com.lab;


import com.lab.commands.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        ICommand command;
        switch (args[0]) {
            case "add" -> command = new Add();
            case "checkout" -> command = new Checkout();
            case "commit" -> command = new Commit();
            case "diff" -> command = new Diff();
            case "init" -> command = new Init();
            case "log" -> command = new Log();
            case "reset" -> command = new Reset();
            case "status" -> command = new Status();
            default -> command = new Help();
        }
        List<String> arguments = new ArrayList<>(Arrays.asList(args).subList(1, args.length));
        StringBuilder sb = new StringBuilder();
        boolean hasExecuted = command.execute(arguments, sb);
        System.out.println(sb);
        if(!hasExecuted) {
            System.out.println("command could not execute");
        }
    }
}