package Sudbreak;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class Suddo extends IOException {
    public Suddo(int i10, long j10) {
        super(j10 + " kb of memory would be needed; limit was " + i10 + " kb. If the file is not corrupt, consider increasing the memory limit.");
    }
}
