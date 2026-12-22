package org.apache.commons.io.filefilter;

import java.io.File;
import java.io.Serializable;
import je.d;

/* JADX INFO: loaded from: classes7.dex */
public class FalseFileFilter implements d, Serializable {
    public static final d FALSE;
    public static final d INSTANCE;
    private static final long serialVersionUID = 6210271677940926200L;

    static {
        FalseFileFilter falseFileFilter = new FalseFileFilter();
        FALSE = falseFileFilter;
        INSTANCE = falseFileFilter;
    }

    @Override // je.d, java.io.FileFilter
    public boolean accept(File file) {
        return false;
    }

    @Override // je.d, java.io.FilenameFilter
    public boolean accept(File file, String str) {
        return false;
    }
}
