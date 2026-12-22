package com.tapjoy.internal;

import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;

/* JADX INFO: loaded from: classes6.dex */
public class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f23404a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f23405b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f23406c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f23407d = 0.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f23408e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f23409f = 0.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f23410g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f23411h = 0.0f;

    public Animation a() {
        return new TranslateAnimation(this.f23404a, this.f23405b, this.f23406c, this.f23407d, this.f23408e, this.f23409f, this.f23410g, this.f23411h);
    }

    public y b(float f10) {
        this.f23408e = 1;
        this.f23409f = f10;
        return this;
    }

    public y a(float f10) {
        this.f23404a = 1;
        this.f23405b = f10;
        return this;
    }
}
