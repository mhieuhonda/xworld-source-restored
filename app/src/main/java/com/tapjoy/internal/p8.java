package com.tapjoy.internal;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes6.dex */
public class p8 implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h8 f23074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BitmapDrawable f23075b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h8 f23076c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BitmapDrawable f23077d;

    public p8(r8 r8Var, h8 h8Var, BitmapDrawable bitmapDrawable, h8 h8Var2, BitmapDrawable bitmapDrawable2) {
        this.f23074a = h8Var;
        this.f23075b = bitmapDrawable;
        this.f23076c = h8Var2;
        this.f23077d = bitmapDrawable2;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        h8 h8Var;
        if (motionEvent.getAction() == 0) {
            if (this.f23074a != null || this.f23075b != null) {
                h8 h8Var2 = this.f23076c;
                if (h8Var2 != null) {
                    h8Var2.d();
                    this.f23076c.setVisibility(4);
                }
                a.a(view, (Drawable) null);
            }
            BitmapDrawable bitmapDrawable = this.f23075b;
            if (bitmapDrawable != null) {
                a.a(view, (Drawable) bitmapDrawable);
            } else {
                h8 h8Var3 = this.f23074a;
                if (h8Var3 != null) {
                    h8Var3.setVisibility(0);
                    this.f23074a.b();
                }
            }
        } else {
            boolean z10 = true;
            if (motionEvent.getAction() == 1) {
                float x10 = motionEvent.getX();
                float y10 = motionEvent.getY();
                if (x10 >= 0.0f && x10 < view.getWidth() && y10 >= 0.0f && y10 < view.getHeight()) {
                    z10 = false;
                }
                if (z10) {
                    BitmapDrawable bitmapDrawable2 = this.f23077d;
                    if (bitmapDrawable2 != null) {
                        a.a(view, (Drawable) bitmapDrawable2);
                    } else if (this.f23075b != null) {
                        a.a(view, (Drawable) null);
                    }
                }
                h8 h8Var4 = this.f23074a;
                if (h8Var4 != null) {
                    h8Var4.d();
                    this.f23074a.setVisibility(4);
                }
                if ((this.f23074a != null || this.f23075b != null) && (h8Var = this.f23076c) != null && z10) {
                    h8Var.setVisibility(0);
                    this.f23076c.b();
                }
            }
        }
        return false;
    }
}
