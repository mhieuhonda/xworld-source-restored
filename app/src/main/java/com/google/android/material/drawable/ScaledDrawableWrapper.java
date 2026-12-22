package com.google.android.material.drawable;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import p1.c;

/* JADX INFO: loaded from: classes4.dex */
public class ScaledDrawableWrapper extends c {
    private final int height;
    private final int width;

    public ScaledDrawableWrapper(@NonNull Drawable drawable, int i10, int i11) {
        super(drawable);
        this.width = i10;
        this.height = i11;
    }

    @Override // p1.c, android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.height;
    }

    @Override // p1.c, android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.width;
    }
}
