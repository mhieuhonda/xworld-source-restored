package j$.util.stream;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: j$.util.stream.e3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC1257e3 {
    public static final EnumC1257e3 OP;
    public static final EnumC1257e3 SPLITERATOR;
    public static final EnumC1257e3 STREAM;
    public static final EnumC1257e3 TERMINAL_OP;
    public static final EnumC1257e3 UPSTREAM_TERMINAL_OP;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ EnumC1257e3[] f29459a;

    public static EnumC1257e3 valueOf(String str) {
        return (EnumC1257e3) Enum.valueOf(EnumC1257e3.class, str);
    }

    public static EnumC1257e3[] values() {
        return (EnumC1257e3[]) f29459a.clone();
    }

    static {
        EnumC1257e3 enumC1257e3 = new EnumC1257e3("SPLITERATOR", 0);
        SPLITERATOR = enumC1257e3;
        EnumC1257e3 enumC1257e32 = new EnumC1257e3("STREAM", 1);
        STREAM = enumC1257e32;
        EnumC1257e3 enumC1257e33 = new EnumC1257e3("OP", 2);
        OP = enumC1257e33;
        EnumC1257e3 enumC1257e34 = new EnumC1257e3("TERMINAL_OP", 3);
        TERMINAL_OP = enumC1257e34;
        EnumC1257e3 enumC1257e35 = new EnumC1257e3("UPSTREAM_TERMINAL_OP", 4);
        UPSTREAM_TERMINAL_OP = enumC1257e35;
        f29459a = new EnumC1257e3[]{enumC1257e3, enumC1257e32, enumC1257e33, enumC1257e34, enumC1257e35};
    }
}
