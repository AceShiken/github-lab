package com.lab.directory;

public class Local implements IDirectory{
    private static final String DIRECTORY = "directory/local/sample.text";

    @Override
    public String getPath() {
        return DIRECTORY;
    }
}
