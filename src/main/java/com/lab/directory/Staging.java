package com.lab.directory;

public class Staging implements IDirectory{
    private static final String DIRECTORY = "directory/staging/sample.text";

    @Override
    public String getPath() {
        return DIRECTORY;
    }
}
