package androidx.compose.ui.graphics;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class i5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f8788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8790c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f8791d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f8792e;

    public i5(@NotNull int[] iArr, int i10, int i11, int i12, int i13) {
        this.f8788a = iArr;
        this.f8789b = i10;
        this.f8790c = i11;
        this.f8791d = i12;
        this.f8792e = i13;
    }

    /* JADX INFO: renamed from: get-WaAFU9c, reason: not valid java name */
    public final long m2573getWaAFU9c(int i10, int i11) {
        return d2.Color(this.f8788a[this.f8791d + (i11 * this.f8792e) + i10]);
    }

    @NotNull
    public final int[] getBuffer() {
        return this.f8788a;
    }

    public final int getBufferOffset() {
        return this.f8791d;
    }

    public final int getHeight() {
        return this.f8790c;
    }

    public final int getStride() {
        return this.f8792e;
    }

    public final int getWidth() {
        return this.f8789b;
    }
}
