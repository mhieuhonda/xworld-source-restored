package q8;

import a2.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f43424a;

    public f(long j10) {
        this.f43424a = j10;
    }

    public static /* synthetic */ f copy$default(f fVar, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = fVar.f43424a;
        }
        return fVar.copy(j10);
    }

    public final long component1() {
        return this.f43424a;
    }

    @NotNull
    public final f copy(long j10) {
        return new f(j10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && this.f43424a == ((f) obj).f43424a;
    }

    public final long getSeconds() {
        return this.f43424a;
    }

    public int hashCode() {
        return k.a(this.f43424a);
    }

    @NotNull
    public String toString() {
        return "Ttl(seconds=" + this.f43424a + ")";
    }
}
