package androidx.camera.video.internal.encoder;

import android.util.Range;

/* JADX INFO: loaded from: classes.dex */
public interface r1 extends f1 {

    public interface a {
        r1 find(String str);
    }

    boolean canSwapWidthHeight();

    int getHeightAlignment();

    @Override // androidx.camera.video.internal.encoder.f1
    /* synthetic */ String getName();

    Range<Integer> getSupportedBitrateRange();

    Range<Integer> getSupportedHeights();

    Range<Integer> getSupportedHeightsFor(int i10);

    Range<Integer> getSupportedWidths();

    Range<Integer> getSupportedWidthsFor(int i10);

    int getWidthAlignment();

    boolean isSizeSupported(int i10, int i11);

    boolean isSizeSupportedAllowSwapping(int i10, int i11);
}
