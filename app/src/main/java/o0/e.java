package o0;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final long f33981Suddo;
    public final AtomicLong Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final long f33982Sudif;

    public e(long j10, long j11, long j12) {
        if (j10 < 0 || ((j11 < 0 && j11 != -1) || j12 < 0)) {
            throw new IllegalArgumentException();
        }
        this.f33981Suddo = j10;
        this.f33982Sudif = j11;
        this.Sudfor = new AtomicLong(j12);
    }

    public final String toString() {
        return "[" + this.f33981Suddo + ", " + ((this.f33981Suddo + this.f33982Sudif) - 1) + ")-current:" + this.Sudfor;
    }
}
