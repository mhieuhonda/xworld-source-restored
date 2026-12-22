package d3;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f23844b;

    public b(int i10, int i11) {
        this.f23843a = i10;
        this.f23844b = i11;
    }

    public static /* synthetic */ b copy$default(b bVar, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = bVar.f23843a;
        }
        if ((i12 & 2) != 0) {
            i11 = bVar.f23844b;
        }
        return bVar.copy(i10, i11);
    }

    public final int component1() {
        return this.f23843a;
    }

    public final int component2() {
        return this.f23844b;
    }

    @NotNull
    public final b copy(int i10, int i11) {
        return new b(i10, i11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f23843a == bVar.f23843a && this.f23844b == bVar.f23844b;
    }

    public final int getCaptureRate() {
        return this.f23843a;
    }

    public final int getEncodeRate() {
        return this.f23844b;
    }

    public int hashCode() {
        return (this.f23843a * 31) + this.f23844b;
    }

    @NotNull
    public String toString() {
        return "CaptureEncodeRates(captureRate=" + this.f23843a + ", encodeRate=" + this.f23844b + ')';
    }
}
