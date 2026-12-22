package com.tapjoy;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.widget.ImageButton;

/* JADX INFO: loaded from: classes6.dex */
public class TJImageButton extends ImageButton {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Bitmap f22077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Bitmap f22078b;

    public TJImageButton(Context context) {
        super(context);
    }

    public void setDisableImageBitmap(Bitmap bitmap) {
        this.f22078b = bitmap;
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        setImageBitmap(z10 ? this.f22077a : this.f22078b);
    }

    public void setEnabledImageBitmap(Bitmap bitmap) {
        this.f22077a = bitmap;
    }

    public TJImageButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public TJImageButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    @TargetApi(21)
    public TJImageButton(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
    }
}
