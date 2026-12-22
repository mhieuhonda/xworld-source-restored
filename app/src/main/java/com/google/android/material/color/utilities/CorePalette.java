package com.google.android.material.color.utilities;

/* JADX INFO: loaded from: classes4.dex */
public final class CorePalette {

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public TonalPalette f18380a1;

    /* JADX INFO: renamed from: a2, reason: collision with root package name */
    public TonalPalette f18381a2;

    /* JADX INFO: renamed from: a3, reason: collision with root package name */
    public TonalPalette f18382a3;
    public TonalPalette error;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    public TonalPalette f18383n1;

    /* JADX INFO: renamed from: n2, reason: collision with root package name */
    public TonalPalette f18384n2;

    private CorePalette(int i10, boolean z10) {
        Hct hctFromInt = Hct.fromInt(i10);
        double hue = hctFromInt.getHue();
        double chroma = hctFromInt.getChroma();
        if (z10) {
            this.f18380a1 = TonalPalette.fromHueAndChroma(hue, chroma);
            this.f18381a2 = TonalPalette.fromHueAndChroma(hue, chroma / 3.0d);
            this.f18382a3 = TonalPalette.fromHueAndChroma(60.0d + hue, chroma / 2.0d);
            this.f18383n1 = TonalPalette.fromHueAndChroma(hue, Math.min(chroma / 12.0d, 4.0d));
            this.f18384n2 = TonalPalette.fromHueAndChroma(hue, Math.min(chroma / 6.0d, 8.0d));
        } else {
            this.f18380a1 = TonalPalette.fromHueAndChroma(hue, Math.max(48.0d, chroma));
            this.f18381a2 = TonalPalette.fromHueAndChroma(hue, 16.0d);
            this.f18382a3 = TonalPalette.fromHueAndChroma(60.0d + hue, 24.0d);
            this.f18383n1 = TonalPalette.fromHueAndChroma(hue, 4.0d);
            this.f18384n2 = TonalPalette.fromHueAndChroma(hue, 8.0d);
        }
        this.error = TonalPalette.fromHueAndChroma(25.0d, 84.0d);
    }

    public static CorePalette contentOf(int i10) {
        return new CorePalette(i10, true);
    }

    public static CorePalette of(int i10) {
        return new CorePalette(i10, false);
    }
}
