package org.apache.commons.io.filefilter;

import java.io.File;
import java.io.Serializable;
import je.a;
import je.d;

/* JADX INFO: loaded from: classes7.dex */
public class EmptyFileFilter extends a implements Serializable {
    public static final d EMPTY;
    public static final d NOT_EMPTY;
    private static final long serialVersionUID = 3631422087512832211L;

    static {
        EmptyFileFilter emptyFileFilter = new EmptyFileFilter();
        EMPTY = emptyFileFilter;
        NOT_EMPTY = new NotFileFilter(emptyFileFilter);
    }

    @Override // je.a, je.d, java.io.FileFilter
    public boolean accept(File file) {
        if (!file.isDirectory()) {
            return file.length() == 0;
        }
        File[] fileArrListFiles = file.listFiles();
        return fileArrListFiles == null || fileArrListFiles.length == 0;
    }
}
