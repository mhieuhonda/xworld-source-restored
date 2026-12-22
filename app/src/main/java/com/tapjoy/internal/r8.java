package com.tapjoy.internal;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public class r8 extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public q7 f23155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f23156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public r f23157c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f23158d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f23159e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b8 f23160f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList<WeakReference<h8>> f23161g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList<WeakReference<h8>> f23162h;

    public interface a {
    }

    public r8(Context context, q7 q7Var, a aVar) {
        super(context);
        this.f23157c = r.UNSPECIFIED;
        this.f23158d = 0;
        this.f23159e = 0;
        this.f23160f = null;
        this.f23161g = null;
        this.f23162h = null;
        this.f23155a = q7Var;
        this.f23156b = aVar;
    }

    public final void a() {
        h8 h8Var;
        h8 h8Var2;
        Iterator<b8> it = this.f23155a.f23107a.iterator();
        b8 b8Var = null;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            b8 next = it.next();
            r rVar = next.f22443a;
            if (rVar == this.f23157c) {
                b8Var = next;
                break;
            } else if (rVar == r.UNSPECIFIED) {
                b8Var = next;
            }
        }
        removeAllViews();
        ArrayList<WeakReference<h8>> arrayList = this.f23161g;
        if (arrayList != null) {
            Iterator<WeakReference<h8>> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                h8 h8Var3 = it2.next().get();
                if (h8Var3 != null) {
                    h8Var3.a();
                }
            }
            this.f23161g.clear();
        }
        ArrayList<WeakReference<h8>> arrayList2 = this.f23162h;
        if (arrayList2 != null) {
            Iterator<WeakReference<h8>> it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                h8 h8Var4 = it3.next().get();
                if (h8Var4 != null) {
                    h8Var4.a();
                }
            }
            this.f23162h.clear();
        }
        if (b8Var != null) {
            this.f23160f = b8Var;
            Context context = getContext();
            for (a8 a8Var : b8Var.f22445c) {
                RelativeLayout relativeLayout = new RelativeLayout(context);
                if (a8Var.f22371k.f23437c != null) {
                    h8 h8Var5 = new h8(context);
                    h8Var5.setScaleType(ImageView.ScaleType.FIT_XY);
                    h8Var5.a(a8Var.f22371k.a(), a8Var.f22371k.f23437c);
                    if (this.f23161g == null) {
                        this.f23161g = new ArrayList<>();
                    }
                    this.f23161g.add(new WeakReference<>(h8Var5));
                    h8Var = h8Var5;
                } else {
                    h8Var = null;
                }
                y7 y7Var = a8Var.f22372l;
                if (y7Var == null || y7Var.f23437c == null) {
                    h8Var2 = null;
                } else {
                    h8 h8Var6 = new h8(context);
                    h8Var6.setScaleType(ImageView.ScaleType.FIT_XY);
                    h8Var6.a(a8Var.f22372l.a(), a8Var.f22372l.f23437c);
                    if (this.f23162h == null) {
                        this.f23162h = new ArrayList<>();
                    }
                    this.f23162h.add(new WeakReference<>(h8Var6));
                    h8Var2 = h8Var6;
                }
                ViewGroup.LayoutParams layoutParams = new RelativeLayout.LayoutParams(0, 0);
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
                Bitmap bitmap = a8Var.f22371k.f23436b;
                y7 y7Var2 = a8Var.f22372l;
                Bitmap bitmap2 = y7Var2 != null ? y7Var2.f23436b : null;
                BitmapDrawable bitmapDrawable = bitmap != null ? new BitmapDrawable((Resources) null, bitmap) : null;
                BitmapDrawable bitmapDrawable2 = bitmap2 != null ? new BitmapDrawable((Resources) null, bitmap2) : null;
                if (bitmapDrawable != null) {
                    com.tapjoy.internal.a.a((View) relativeLayout, (Drawable) bitmapDrawable);
                }
                if (h8Var != null) {
                    relativeLayout.addView(h8Var, layoutParams2);
                    h8Var.b();
                }
                if (h8Var2 != null) {
                    relativeLayout.addView(h8Var2, layoutParams2);
                    h8Var2.setVisibility(4);
                }
                relativeLayout.setOnTouchListener(new p8(this, h8Var2, bitmapDrawable2, h8Var, bitmapDrawable));
                relativeLayout.setOnClickListener(new q8(this, h8Var2, relativeLayout, h8Var, a8Var));
                relativeLayout.setTag(a8Var);
                addView(relativeLayout, layoutParams);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        u6.a(u6.this);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006e  */
    @Override // android.widget.RelativeLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onMeasure(int r19, int r20) {
        /*
            Method dump skipped, instruction units count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tapjoy.internal.r8.onMeasure(int, int):void");
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i10) {
        super.onVisibilityChanged(view, i10);
        if (i10 != 0) {
            ArrayList<WeakReference<h8>> arrayList = this.f23161g;
            if (arrayList != null) {
                Iterator<WeakReference<h8>> it = arrayList.iterator();
                while (it.hasNext()) {
                    h8 h8Var = it.next().get();
                    if (h8Var != null) {
                        h8Var.d();
                    }
                }
            }
            ArrayList<WeakReference<h8>> arrayList2 = this.f23162h;
            if (arrayList2 != null) {
                Iterator<WeakReference<h8>> it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    h8 h8Var2 = it2.next().get();
                    if (h8Var2 != null) {
                        h8Var2.d();
                    }
                }
                return;
            }
            return;
        }
        ArrayList<WeakReference<h8>> arrayList3 = this.f23162h;
        if (arrayList3 != null) {
            Iterator<WeakReference<h8>> it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                h8 h8Var3 = it3.next().get();
                if (h8Var3 != null) {
                    h8Var3.setVisibility(4);
                    h8Var3.d();
                }
            }
        }
        ArrayList<WeakReference<h8>> arrayList4 = this.f23161g;
        if (arrayList4 != null) {
            Iterator<WeakReference<h8>> it4 = arrayList4.iterator();
            while (it4.hasNext()) {
                h8 h8Var4 = it4.next().get();
                if (h8Var4 != null) {
                    h8Var4.setVisibility(0);
                    h8Var4.b();
                }
            }
        }
    }
}
