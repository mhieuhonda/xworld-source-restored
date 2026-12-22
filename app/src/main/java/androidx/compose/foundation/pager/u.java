package androidx.compose.foundation.pager;

/* JADX INFO: loaded from: classes.dex */
public final class u implements t {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5965a;

    public u(int i10) {
        this.f5965a = i10;
    }

    @Override // androidx.compose.foundation.pager.t
    public int calculateTargetPage(int i10, int i11, float f10, int i12, int i13) {
        int i14 = this.f5965a;
        return kotlin.ranges.f.coerceIn(i11, i10 - i14, i10 + i14);
    }

    public boolean equals(Object obj) {
        return (obj instanceof u) && this.f5965a == ((u) obj).f5965a;
    }

    public int hashCode() {
        return this.f5965a;
    }
}
