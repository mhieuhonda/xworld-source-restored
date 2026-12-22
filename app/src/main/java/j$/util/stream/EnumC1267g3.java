package j$.util.stream;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: j$.util.stream.g3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC1267g3 {
    public static final EnumC1267g3 DOUBLE_VALUE;
    public static final EnumC1267g3 INT_VALUE;
    public static final EnumC1267g3 LONG_VALUE;
    public static final EnumC1267g3 REFERENCE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ EnumC1267g3[] f29491a;

    public static EnumC1267g3 valueOf(String str) {
        return (EnumC1267g3) Enum.valueOf(EnumC1267g3.class, str);
    }

    public static EnumC1267g3[] values() {
        return (EnumC1267g3[]) f29491a.clone();
    }

    static {
        EnumC1267g3 enumC1267g3 = new EnumC1267g3("REFERENCE", 0);
        REFERENCE = enumC1267g3;
        EnumC1267g3 enumC1267g32 = new EnumC1267g3("INT_VALUE", 1);
        INT_VALUE = enumC1267g32;
        EnumC1267g3 enumC1267g33 = new EnumC1267g3("LONG_VALUE", 2);
        LONG_VALUE = enumC1267g33;
        EnumC1267g3 enumC1267g34 = new EnumC1267g3("DOUBLE_VALUE", 3);
        DOUBLE_VALUE = enumC1267g34;
        f29491a = new EnumC1267g3[]{enumC1267g3, enumC1267g32, enumC1267g33, enumC1267g34};
    }
}
