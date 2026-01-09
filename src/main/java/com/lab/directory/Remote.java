package com.lab.directory;

public class Remote implements IDirectory{
    private static final String DIRECTORY = "directory/remote/sample.text";

    @Override
    public String getPath() {
        return DIRECTORY;
    }
}
