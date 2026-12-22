package androidx.compose.foundation.lazy.grid;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class y {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f5549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f5550b;

    public y(@NotNull int[] iArr, @NotNull int[] iArr2) {
        this.f5549a = iArr;
        this.f5550b = iArr2;
    }

    @NotNull
    public final int[] getPositions() {
        return this.f5550b;
    }

    @NotNull
    public final int[] getSizes() {
        return this.f5549a;
    }
}
