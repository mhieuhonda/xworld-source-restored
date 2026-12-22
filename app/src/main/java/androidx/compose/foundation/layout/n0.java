package androidx.compose.foundation.layout;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class n0 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5271d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5272e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f5273f;

    public n0(int i10, int i11, int i12, int i13, int i14, @NotNull int[] iArr) {
        this.f5268a = i10;
        this.f5269b = i11;
        this.f5270c = i12;
        this.f5271d = i13;
        this.f5272e = i14;
        this.f5273f = iArr;
    }

    public final int getBeforeCrossAxisAlignmentLine() {
        return this.f5272e;
    }

    public final int getCrossAxisSize() {
        return this.f5268a;
    }

    public final int getEndIndex() {
        return this.f5271d;
    }

    @NotNull
    public final int[] getMainAxisPositions() {
        return this.f5273f;
    }

    public final int getMainAxisSize() {
        return this.f5269b;
    }

    public final int getStartIndex() {
        return this.f5270c;
    }
}
