package com.tapjoy.internal;

import android.view.View;
import android.widget.RelativeLayout;
import com.tapjoy.internal.u6;

/* JADX INFO: loaded from: classes6.dex */
public class q8 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h8 f23110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RelativeLayout f23111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h8 f23112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a8 f23113d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r8 f23114e;

    public q8(r8 r8Var, h8 h8Var, RelativeLayout relativeLayout, h8 h8Var2, a8 a8Var) {
        this.f23114e = r8Var;
        this.f23110a = h8Var;
        this.f23111b = relativeLayout;
        this.f23112c = h8Var2;
        this.f23113d = a8Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        h8 h8Var = this.f23110a;
        if (h8Var != null) {
            h8Var.d();
            this.f23111b.removeView(this.f23110a);
        }
        h8 h8Var2 = this.f23112c;
        if (h8Var2 != null) {
            h8Var2.d();
            this.f23111b.removeView(this.f23112c);
        }
        ((u6.a) this.f23114e.f23156b).a(this.f23113d);
    }
}
