package androidx.compose.foundation.text2.input;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class k implements a {
    public static final int $stable = 0;

    @NotNull
    public static final k INSTANCE = new k();

    @NotNull
    public String toString() {
        return "SingleLineCodepointTransformation";
    }

    @Override // androidx.compose.foundation.text2.input.a
    public int transform(int i10, int i11) {
        if (i11 == 10) {
            return 32;
        }
        if (i11 == 13) {
            return 65279;
        }
        return i11;
    }
}
