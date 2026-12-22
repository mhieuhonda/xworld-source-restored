package org.apache.commons.sudcompress.archivers;

import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public abstract class ArchiveInputStream extends InputStream {
    private static final int BYTE_MASK = 255;
    private final byte[] single = new byte[1];
    private long bytesRead = 0;

    public boolean canReadEntryData(ArchiveEntry archiveEntry) {
        return true;
    }

    public void count(int i10) {
        count(i10);
    }

    public long getBytesRead() {
        return this.bytesRead;
    }

    @Deprecated
    public int getCount() {
        return (int) this.bytesRead;
    }

    public abstract ArchiveEntry getNextEntry();

    public void pushedBackBytes(long j10) {
        this.bytesRead -= j10;
    }

    @Override // java.io.InputStream
    public int read() {
        if (read(this.single, 0, 1) == -1) {
            return -1;
        }
        return this.single[0] & 255;
    }

    public void count(long j10) {
        if (j10 != -1) {
            this.bytesRead += j10;
        }
    }
}
