package com.github.razir.progressbutton;

import android.content.res.ColorStateList;

/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f18291b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ColorStateList f18292c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Integer f18293d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f18290a = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f18294e = 150;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f18295f = 150;

    public final long getFadeInMills() {
        return this.f18294e;
    }

    public final long getFadeOutMills() {
        return this.f18295f;
    }

    public final int getTextColor() {
        return this.f18291b;
    }

    public final ColorStateList getTextColorList() {
        return this.f18292c;
    }

    public final Integer getTextColorRes() {
        return this.f18293d;
    }

    public final boolean getUseCurrentTextColor() {
        return this.f18290a;
    }

    public final void setFadeInMills(long j10) {
        this.f18294e = j10;
    }

    public final void setFadeOutMills(long j10) {
        this.f18295f = j10;
    }

    public final void setTextColor(int i10) {
        this.f18291b = i10;
    }

    public final void setTextColorList(ColorStateList colorStateList) {
        this.f18292c = colorStateList;
    }

    public final void setTextColorRes(Integer num) {
        this.f18293d = num;
    }

    public final void setUseCurrentTextColor(boolean z10) {
        this.f18290a = z10;
    }
}
