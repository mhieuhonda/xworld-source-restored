package org.apache.commons.io.filefilter;

import java.io.File;
import java.io.Serializable;
import je.a;
import je.d;

/* JADX INFO: loaded from: classes7.dex */
public class DirectoryFileFilter extends a implements Serializable {
    public static final d DIRECTORY;
    public static final d INSTANCE;
    private static final long serialVersionUID = -5148237843784525732L;

    static {
        DirectoryFileFilter directoryFileFilter = new DirectoryFileFilter();
        DIRECTORY = directoryFileFilter;
        INSTANCE = directoryFileFilter;
    }

    @Override // je.a, je.d, java.io.FileFilter
    public boolean accept(File file) {
        return file.isDirectory();
    }
}
