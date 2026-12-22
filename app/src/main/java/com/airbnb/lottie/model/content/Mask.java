package com.airbnb.lottie.model.content;

import d7.d;
import d7.h;

/* JADX INFO: loaded from: classes3.dex */
public class Mask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MaskMode f17278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f17279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f17280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f17281d;

    public enum MaskMode {
        MASK_MODE_ADD,
        MASK_MODE_SUBTRACT,
        MASK_MODE_INTERSECT,
        MASK_MODE_NONE
    }

    public Mask(MaskMode maskMode, h hVar, d dVar, boolean z10) {
        this.f17278a = maskMode;
        this.f17279b = hVar;
        this.f17280c = dVar;
        this.f17281d = z10;
    }

    public MaskMode getMaskMode() {
        return this.f17278a;
    }

    public h getMaskPath() {
        return this.f17279b;
    }

    public d getOpacity() {
        return this.f17280c;
    }

    public boolean isInverted() {
        return this.f17281d;
    }
}
