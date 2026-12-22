package org.apache.commons.io.filefilter;

import he.d;
import java.io.File;
import java.io.Serializable;
import java.util.Date;
import je.a;

/* JADX INFO: loaded from: classes7.dex */
public class AgeFileFilter extends a implements Serializable {
    private static final long serialVersionUID = -2132740084016138541L;
    private final boolean acceptOlder;
    private final long cutoff;

    public AgeFileFilter(long j10) {
        this(j10, true);
    }

    @Override // je.a, je.d, java.io.FileFilter
    public boolean accept(File file) {
        return this.acceptOlder != d.isFileNewer(file, this.cutoff);
    }

    @Override // je.a
    public String toString() {
        return super.toString() + "(" + (this.acceptOlder ? "<=" : ">") + this.cutoff + ")";
    }

    public AgeFileFilter(long j10, boolean z10) {
        this.acceptOlder = z10;
        this.cutoff = j10;
    }

    public AgeFileFilter(Date date) {
        this(date, true);
    }

    public AgeFileFilter(Date date, boolean z10) {
        this(date.getTime(), z10);
    }

    public AgeFileFilter(File file) {
        this(file, true);
    }

    public AgeFileFilter(File file, boolean z10) {
        this(file.lastModified(), z10);
    }
}
