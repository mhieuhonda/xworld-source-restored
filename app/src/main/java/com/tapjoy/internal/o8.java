package com.tapjoy.internal;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;

/* JADX INFO: loaded from: classes6.dex */
public class o8 extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f23027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Bitmap f23028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Rect f23029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Rect f23030d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Rect f23031e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Rect f23032f;

    public o8(Context context) {
        super(context);
        this.f23027a = false;
        this.f23028b = null;
        this.f23029c = null;
        this.f23030d = null;
        this.f23031e = null;
        this.f23032f = new Rect();
    }

    public final void a() {
        if (this.f23027a) {
            this.f23031e = this.f23029c;
        } else {
            this.f23031e = this.f23030d;
        }
    }

    public void b() {
        this.f23027a = !this.f23027a;
        a();
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f23031e == null || this.f23028b == null) {
            return;
        }
        getDrawingRect(this.f23032f);
        canvas.drawBitmap(this.f23028b, this.f23031e, this.f23032f, (Paint) null);
    }

    public void setImageBitmap(Bitmap bitmap) {
        this.f23028b = bitmap;
        int width = bitmap.getWidth();
        int height = this.f23028b.getHeight();
        int i10 = width / 2;
        this.f23030d = new Rect(0, 0, i10, height);
        this.f23029c = new Rect(i10, 0, width, height);
        a();
    }
}
