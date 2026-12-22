package org.apache.commons.io.filefilter;

import java.io.File;
import java.io.Serializable;
import je.a;
import je.d;

/* JADX INFO: loaded from: classes7.dex */
public class CanReadFileFilter extends a implements Serializable {
    public static final d CANNOT_READ;
    public static final d CAN_READ;
    public static final d READ_ONLY;
    private static final long serialVersionUID = 3179904805251622989L;

    static {
        CanReadFileFilter canReadFileFilter = new CanReadFileFilter();
        CAN_READ = canReadFileFilter;
        CANNOT_READ = new NotFileFilter(canReadFileFilter);
        READ_ONLY = new AndFileFilter(canReadFileFilter, CanWriteFileFilter.CANNOT_WRITE);
    }

    @Override // je.a, je.d, java.io.FileFilter
    public boolean accept(File file) {
        return file.canRead();
    }
}
