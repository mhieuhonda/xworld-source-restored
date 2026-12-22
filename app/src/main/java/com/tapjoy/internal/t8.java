package com.tapjoy.internal;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tapjoy.TJCorePlacement;
import com.tapjoy.internal.e7;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class t8 extends RelativeLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f23198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f23199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f23200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View f23201d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public FrameLayout f23202e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ImageView f23203f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public o8 f23204g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public v7 f23205h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a f23206i;

    public interface a {
    }

    public t8(Context context, v7 v7Var, a aVar) {
        w7 w7Var;
        y7 y7Var;
        super(context);
        this.f23199b = 1.0f;
        this.f23205h = v7Var;
        this.f23206i = aVar;
        Context context2 = getContext();
        View view = new View(context2);
        this.f23200c = view;
        view.setId(1);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(0, 0);
        layoutParams.addRule(13);
        addView(this.f23200c, layoutParams);
        this.f23201d = new View(context2);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(0, 0);
        layoutParams2.addRule(13);
        addView(this.f23201d, layoutParams2);
        this.f23202e = new FrameLayout(context2);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(0, 0);
        layoutParams3.addRule(13);
        addView(this.f23202e, layoutParams3);
        ImageView imageView = new ImageView(context2);
        this.f23203f = imageView;
        imageView.setOnClickListener(this);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(0, 0);
        layoutParams4.addRule(7, this.f23200c.getId());
        layoutParams4.addRule(6, this.f23200c.getId());
        addView(this.f23203f, layoutParams4);
        w7 w7Var2 = this.f23205h.f23285l;
        if (w7Var2 != null && w7Var2.f23363a != null && (w7Var2.f23364b != null || w7Var2.f23365c != null)) {
            o8 o8Var = new o8(context2);
            this.f23204g = o8Var;
            o8Var.setOnClickListener(this);
            RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(0, 0);
            layoutParams5.addRule(5, this.f23201d.getId());
            layoutParams5.addRule(8, this.f23201d.getId());
            addView(this.f23204g, layoutParams5);
        }
        this.f23203f.setImageBitmap(v7Var.f23276c.f23436b);
        o8 o8Var2 = this.f23204g;
        if (o8Var2 == null || (w7Var = v7Var.f23285l) == null || (y7Var = w7Var.f23363a) == null) {
            return;
        }
        o8Var2.setImageBitmap(y7Var.f23436b);
    }

    public final int a(int i10) {
        return (int) (i10 * this.f23199b);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        o8 o8Var;
        if (view == this.f23203f) {
            e7.this.f22616g.cancel();
            return;
        }
        if (view != null && view == (o8Var = this.f23204g)) {
            o8Var.b();
            e7 e7Var = e7.this;
            e7Var.f22620k = true ^ e7Var.f22620k;
            return;
        }
        if (view.getTag() instanceof r7) {
            a aVar = this.f23206i;
            r7 r7Var = (r7) view.getTag();
            e7.d dVar = (e7.d) aVar;
            e7 e7Var2 = e7.this;
            e7Var2.f22613d.f23475g.a(e7Var2.f22615f.f23284k, r7Var.f23149b);
            g7.a(dVar.f22628a, r7Var.f23151d);
            if (!TextUtils.isEmpty(r7Var.f23152e)) {
                ((TJCorePlacement.f) e7.this.f22695b).a(dVar.f22628a, r7Var.f23152e, com.tapjoy.internal.a.a(r7Var.f23153f));
                e7.this.f22694a = true;
            }
            dVar.f22629b.a(e7.this.f22614e, r7Var.f23154g);
            if (r7Var.f23150c) {
                e7.this.f22616g.dismiss();
            }
        }
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0154  */
    @Override // android.widget.RelativeLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onMeasure(int r8, int r9) {
        /*
            Method dump skipped, instruction units count: 359
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tapjoy.internal.t8.onMeasure(int, int):void");
    }

    public void setLandscape(boolean z10) {
        Bitmap bitmap;
        Bitmap bitmap2;
        ArrayList<r7> arrayList;
        this.f23198a = z10;
        if (z10) {
            v7 v7Var = this.f23205h;
            bitmap = v7Var.f23275b.f23436b;
            bitmap2 = v7Var.f23279f.f23436b;
            arrayList = v7Var.f23283j;
        } else {
            v7 v7Var2 = this.f23205h;
            bitmap = v7Var2.f23274a.f23436b;
            bitmap2 = v7Var2.f23278e.f23436b;
            arrayList = v7Var2.f23282i;
        }
        com.tapjoy.internal.a.a(this.f23200c, (Drawable) new BitmapDrawable((Resources) null, bitmap));
        com.tapjoy.internal.a.a(this.f23201d, (Drawable) new BitmapDrawable((Resources) null, bitmap2));
        if (this.f23202e.getChildCount() > 0) {
            this.f23202e.removeAllViews();
        }
        Context context = getContext();
        for (r7 r7Var : arrayList) {
            View view = new View(context);
            view.setTag(r7Var);
            view.setOnClickListener(this);
            this.f23202e.addView(view, new FrameLayout.LayoutParams(0, 0, 51));
        }
    }
}
