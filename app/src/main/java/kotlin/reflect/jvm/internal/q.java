package kotlin.reflect.jvm.internal;

/* JADX INFO: loaded from: classes6.dex */
public abstract class q {
    public static Object getEnumConstantByName(Class<? extends Enum<?>> cls, String str) {
        return Enum.valueOf(cls, str);
    }
}
