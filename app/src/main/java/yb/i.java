package yb;

import java.util.NoSuchElementException;
import kotlin.collections.x0;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f47882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f47883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f47884c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f47885d;

    public i(long j10, long j11, long j12) {
        this.f47882a = j12;
        this.f47883b = j11;
        boolean z10 = false;
        if (j12 <= 0 ? j10 >= j11 : j10 <= j11) {
            z10 = true;
        }
        this.f47884c = z10;
        this.f47885d = z10 ? j10 : j11;
    }

    public final long getStep() {
        return this.f47882a;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f47884c;
    }

    @Override // kotlin.collections.x0
    public long nextLong() {
        long j10 = this.f47885d;
        if (j10 != this.f47883b) {
            this.f47885d = this.f47882a + j10;
            return j10;
        }
        if (!this.f47884c) {
            throw new NoSuchElementException();
        }
        this.f47884c = false;
        return j10;
    }
}
