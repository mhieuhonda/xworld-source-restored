package kotlin;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class k extends j {
    @NotNull
    public static <T> i lazyOf(T t10) {
        return new InitializedLazyImpl(t10);
    }
}
