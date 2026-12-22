package j$.util.stream;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class I3 {
    public static final I3 MAYBE_MORE;
    public static final I3 NO_MORE;
    public static final I3 UNLIMITED;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ I3[] f29283a;

    static {
        I3 i32 = new I3("NO_MORE", 0);
        NO_MORE = i32;
        I3 i33 = new I3("MAYBE_MORE", 1);
        MAYBE_MORE = i33;
        I3 i34 = new I3("UNLIMITED", 2);
        UNLIMITED = i34;
        f29283a = new I3[]{i32, i33, i34};
    }

    public static I3 valueOf(String str) {
        return (I3) Enum.valueOf(I3.class, str);
    }

    public static I3[] values() {
        return (I3[]) f29283a.clone();
    }
}
