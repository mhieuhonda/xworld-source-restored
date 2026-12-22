package org.apache.commons.io.filefilter;

import java.io.File;
import java.io.Serializable;
import je.d;

/* JADX INFO: loaded from: classes7.dex */
public class TrueFileFilter implements d, Serializable {
    public static final d INSTANCE;
    public static final d TRUE;
    private static final long serialVersionUID = 8782512160909720199L;

    static {
        TrueFileFilter trueFileFilter = new TrueFileFilter();
        TRUE = trueFileFilter;
        INSTANCE = trueFileFilter;
    }

    @Override // je.d, java.io.FileFilter
    public boolean accept(File file) {
        return true;
    }

    @Override // je.d, java.io.FilenameFilter
    public boolean accept(File file, String str) {
        return true;
    }
}
