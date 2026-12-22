package j$.util;

import java.util.RandomAccess;

/* JADX INFO: renamed from: j$.util.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1364v extends C1228p implements RandomAccess {
    private static final long serialVersionUID = -2542308836966382001L;

    @Override // j$.util.C1228p, java.util.List
    public final java.util.List subList(int i10, int i11) {
        return new C1364v(this.f29196b.subList(i10, i11));
    }

    private Object writeReplace() {
        return new C1228p(this.f29196b);
    }
}
