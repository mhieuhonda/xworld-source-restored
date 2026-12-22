package com.google.android.material.color.utilities;

/* JADX INFO: loaded from: classes4.dex */
public final class ToneDeltaConstraint {
    public final double delta;
    public final DynamicColor keepAway;
    public final TonePolarity keepAwayPolarity;

    public ToneDeltaConstraint(double d10, DynamicColor dynamicColor, TonePolarity tonePolarity) {
        this.delta = d10;
        this.keepAway = dynamicColor;
        this.keepAwayPolarity = tonePolarity;
    }
}
