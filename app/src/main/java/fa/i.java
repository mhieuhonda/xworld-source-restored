package fa;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f24713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f24714b;

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f24711c = 1000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f24712d = "Normal closure";

    @NotNull
    public static final i GRACEFUL = new i(1000, "Normal closure");

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public i(int i10, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.f24713a = i10;
        this.f24714b = reason;
    }

    public static /* synthetic */ i copy$default(i iVar, int i10, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = iVar.f24713a;
        }
        if ((i11 & 2) != 0) {
            str = iVar.f24714b;
        }
        return iVar.copy(i10, str);
    }

    public final int component1() {
        return this.f24713a;
    }

    @NotNull
    public final String component2() {
        return this.f24714b;
    }

    @NotNull
    public final i copy(int i10, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        return new i(i10, reason);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f24713a == iVar.f24713a && Intrinsics.areEqual(this.f24714b, iVar.f24714b);
    }

    public final int getCode() {
        return this.f24713a;
    }

    @NotNull
    public final String getReason() {
        return this.f24714b;
    }

    public int hashCode() {
        return (this.f24713a * 31) + this.f24714b.hashCode();
    }

    @NotNull
    public String toString() {
        return "ShutdownReason(code=" + this.f24713a + ", reason=" + this.f24714b + ')';
    }
}
