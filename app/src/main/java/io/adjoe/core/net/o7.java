package io.adjoe.core.net;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public final class o7 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ o7[] f26383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ kotlin.enums.a f26384c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26385a;

    static {
        o7[] o7VarArr = {new o7("READY", 0, "Ready"), new o7("BLOCKED", 1, "Blocked"), new o7("VPN", 2, "VPN"), new o7("GEO_MISMATCH", 3, "GeoMismatch")};
        f26383b = o7VarArr;
        f26384c = kotlin.enums.b.enumEntries(o7VarArr);
    }

    public o7(String str, int i10, String str2) {
        this.f26385a = str2;
    }

    public static o7 valueOf(String str) {
        return (o7) Enum.valueOf(o7.class, str);
    }

    public static o7[] values() {
        return (o7[]) f26383b.clone();
    }
}
