package androidx.compose.foundation.lazy.grid;

/* JADX INFO: loaded from: classes.dex */
public abstract class a0 {
    public static final long GridItemSpan(int i10) {
        if (i10 > 0) {
            return b.m699constructorimpl(i10);
        }
        throw new IllegalArgumentException("The span value should be higher than 0");
    }
}
