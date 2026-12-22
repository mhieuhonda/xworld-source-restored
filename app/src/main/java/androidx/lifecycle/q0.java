package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.d;

/* JADX INFO: loaded from: classes3.dex */
public class q0 implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f14239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d.a f14240b;

    public q0(Object obj) {
        this.f14239a = obj;
        this.f14240b = d.f14167c.c(obj.getClass());
    }

    @Override // androidx.lifecycle.w
    public void onStateChanged(a0 a0Var, Lifecycle.Event event) {
        this.f14240b.a(a0Var, event, this.f14239a);
    }
}
