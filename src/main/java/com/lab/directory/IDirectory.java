package com.lab.directory;

import java.io.File;

public interface IDirectory {

    String getPath();

    default File getFile() {
        return new File(getPath());
    }
}
