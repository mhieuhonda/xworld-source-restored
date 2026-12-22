package j$.time.format;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class B {
    public static final B LENIENT;
    public static final B SMART;
    public static final B STRICT;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ B[] f28772a;

    public static B valueOf(String str) {
        return (B) Enum.valueOf(B.class, str);
    }

    public static B[] values() {
        return (B[]) f28772a.clone();
    }

    static {
        B b10 = new B("STRICT", 0);
        STRICT = b10;
        B b11 = new B("SMART", 1);
        SMART = b11;
        B b12 = new B("LENIENT", 2);
        LENIENT = b12;
        f28772a = new B[]{b10, b11, b12};
    }
}
