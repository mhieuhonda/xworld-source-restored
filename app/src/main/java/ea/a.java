package ea;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f24398a;

    public a(int i10) {
        this.f24398a = i10;
    }

    public static /* synthetic */ a copy$default(a aVar, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = aVar.f24398a;
        }
        return aVar.copy(i10);
    }

    public final int component1() {
        return this.f24398a;
    }

    @NotNull
    public final a copy(int i10) {
        return new a(i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f24398a == ((a) obj).f24398a;
    }

    public final int getResult() {
        return this.f24398a;
    }

    public int hashCode() {
        return this.f24398a;
    }

    @NotNull
    public String toString() {
        return "LaunchResult(result=" + this.f24398a + ')';
    }
}
