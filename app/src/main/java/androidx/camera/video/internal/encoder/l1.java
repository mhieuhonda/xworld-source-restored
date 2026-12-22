package androidx.camera.video.internal.encoder;

import android.util.Range;

/* JADX INFO: loaded from: classes.dex */
public class l1 implements r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r1 f3881a;

    public l1(r1 r1Var) {
        androidx.core.util.i.checkArgument(r1Var.canSwapWidthHeight());
        this.f3881a = r1Var;
    }

    @Override // androidx.camera.video.internal.encoder.r1
    public boolean canSwapWidthHeight() {
        return this.f3881a.canSwapWidthHeight();
    }

    @Override // androidx.camera.video.internal.encoder.r1
    public int getHeightAlignment() {
        return this.f3881a.getWidthAlignment();
    }

    @Override // androidx.camera.video.internal.encoder.r1, androidx.camera.video.internal.encoder.f1
    public String getName() {
        return this.f3881a.getName();
    }

    @Override // androidx.camera.video.internal.encoder.r1
    public Range<Integer> getSupportedBitrateRange() {
        return this.f3881a.getSupportedBitrateRange();
    }

    @Override // androidx.camera.video.internal.encoder.r1
    public Range<Integer> getSupportedHeights() {
        return this.f3881a.getSupportedWidths();
    }

    @Override // androidx.camera.video.internal.encoder.r1
    public Range<Integer> getSupportedHeightsFor(int i10) {
        return this.f3881a.getSupportedWidthsFor(i10);
    }

    @Override // androidx.camera.video.internal.encoder.r1
    public Range<Integer> getSupportedWidths() {
        return this.f3881a.getSupportedHeights();
    }

    @Override // androidx.camera.video.internal.encoder.r1
    public Range<Integer> getSupportedWidthsFor(int i10) {
        return this.f3881a.getSupportedHeightsFor(i10);
    }

    @Override // androidx.camera.video.internal.encoder.r1
    public int getWidthAlignment() {
        return this.f3881a.getHeightAlignment();
    }

    @Override // androidx.camera.video.internal.encoder.r1
    public boolean isSizeSupported(int i10, int i11) {
        return this.f3881a.isSizeSupported(i11, i10);
    }

    @Override // androidx.camera.video.internal.encoder.r1
    public /* bridge */ /* synthetic */ boolean isSizeSupportedAllowSwapping(int i10, int i11) {
        return q1.a(this, i10, i11);
    }
}
