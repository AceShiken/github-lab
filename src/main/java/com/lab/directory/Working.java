package com.lab.directory;

public class Working implements IDirectory{
    private static final String DIRECTORY = "directory/working/sample.text";

    @Override
    public String getPath() {
        return DIRECTORY;
    }
}
