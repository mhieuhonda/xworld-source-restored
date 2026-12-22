package org.apache.commons.io.filefilter;

import java.io.File;
import java.io.Serializable;
import je.a;
import je.d;

/* JADX INFO: loaded from: classes7.dex */
public class FileFileFilter extends a implements Serializable {
    public static final d FILE = new FileFileFilter();
    private static final long serialVersionUID = 5345244090827540862L;

    @Override // je.a, je.d, java.io.FileFilter
    public boolean accept(File file) {
        return file.isFile();
    }
}
