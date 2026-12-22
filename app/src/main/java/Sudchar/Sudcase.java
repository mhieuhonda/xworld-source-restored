package Sudchar;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class Sudcase extends IOException {
    public Sudcase(int i10, long j10) {
        super("Response code can't handled on internal " + i10 + " with current offset " + j10);
    }
}
