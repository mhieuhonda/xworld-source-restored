package org.apache.commons.io.filefilter;

import java.io.File;
import java.io.Serializable;
import je.a;

/* JADX INFO: loaded from: classes7.dex */
public class SizeFileFilter extends a implements Serializable {
    private static final long serialVersionUID = 7388077430788600069L;
    private final boolean acceptLarger;
    private final long size;

    public SizeFileFilter(long j10) {
        this(j10, true);
    }

    @Override // je.a, je.d, java.io.FileFilter
    public boolean accept(File file) {
        return this.acceptLarger != ((file.length() > this.size ? 1 : (file.length() == this.size ? 0 : -1)) < 0);
    }

    @Override // je.a
    public String toString() {
        return super.toString() + "(" + (this.acceptLarger ? ">=" : "<") + this.size + ")";
    }

    public SizeFileFilter(long j10, boolean z10) {
        if (j10 < 0) {
            throw new IllegalArgumentException("The size must be non-negative");
        }
        this.size = j10;
        this.acceptLarger = z10;
    }
}
