package androidx.compose.foundation.lazy.staggeredgrid;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class w {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f5821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f5822b;

    public w(@NotNull int[] iArr, @NotNull int[] iArr2) {
        this.f5821a = iArr;
        this.f5822b = iArr2;
    }

    @NotNull
    public final int[] getPositions() {
        return this.f5821a;
    }

    @NotNull
    public final int[] getSizes() {
        return this.f5822b;
    }
}
