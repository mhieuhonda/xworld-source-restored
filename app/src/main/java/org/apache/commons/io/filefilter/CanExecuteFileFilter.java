package org.apache.commons.io.filefilter;

import java.io.File;
import java.io.Serializable;
import je.a;
import je.d;

/* JADX INFO: loaded from: classes7.dex */
public class CanExecuteFileFilter extends a implements Serializable {
    public static final d CANNOT_EXECUTE;
    public static final d CAN_EXECUTE;
    private static final long serialVersionUID = 3179904805251622989L;

    static {
        CanExecuteFileFilter canExecuteFileFilter = new CanExecuteFileFilter();
        CAN_EXECUTE = canExecuteFileFilter;
        CANNOT_EXECUTE = new NotFileFilter(canExecuteFileFilter);
    }

    @Override // je.a, je.d, java.io.FileFilter
    public boolean accept(File file) {
        return file.canExecute();
    }
}
