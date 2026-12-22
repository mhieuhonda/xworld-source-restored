package j$.util;

import java.util.RandomAccess;

/* JADX INFO: renamed from: j$.util.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1223k extends C1221i implements RandomAccess {
    private static final long serialVersionUID = 1530674583602358482L;

    @Override // j$.util.C1221i, java.util.List
    public final java.util.List subList(int i10, int i11) {
        C1223k c1223k;
        synchronized (this.f29170b) {
            c1223k = new C1223k(this.f29171c.subList(i10, i11), this.f29170b);
        }
        return c1223k;
    }

    private Object writeReplace() {
        return new C1221i(this.f29171c);
    }
}
