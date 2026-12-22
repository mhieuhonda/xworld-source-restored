package org.apache.commons.io.filefilter;

import java.io.File;
import java.io.Serializable;
import je.a;
import je.d;

/* JADX INFO: loaded from: classes7.dex */
public class CanWriteFileFilter extends a implements Serializable {
    public static final d CANNOT_WRITE;
    public static final d CAN_WRITE;
    private static final long serialVersionUID = 5132005214688990379L;

    static {
        CanWriteFileFilter canWriteFileFilter = new CanWriteFileFilter();
        CAN_WRITE = canWriteFileFilter;
        CANNOT_WRITE = new NotFileFilter(canWriteFileFilter);
    }

    @Override // je.a, je.d, java.io.FileFilter
    public boolean accept(File file) {
        return file.canWrite();
    }
}
