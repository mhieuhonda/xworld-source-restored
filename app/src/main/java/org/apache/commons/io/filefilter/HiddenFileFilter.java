package org.apache.commons.io.filefilter;

import java.io.File;
import java.io.Serializable;
import je.a;
import je.d;

/* JADX INFO: loaded from: classes7.dex */
public class HiddenFileFilter extends a implements Serializable {
    public static final d HIDDEN;
    public static final d VISIBLE;
    private static final long serialVersionUID = 8930842316112759062L;

    static {
        HiddenFileFilter hiddenFileFilter = new HiddenFileFilter();
        HIDDEN = hiddenFileFilter;
        VISIBLE = new NotFileFilter(hiddenFileFilter);
    }

    @Override // je.a, je.d, java.io.FileFilter
    public boolean accept(File file) {
        return file.isHidden();
    }
}
