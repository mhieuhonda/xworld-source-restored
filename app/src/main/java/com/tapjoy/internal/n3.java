package com.tapjoy.internal;

/* JADX INFO: loaded from: classes6.dex */
public class n3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o3 f22949a;

    public n3(o3 o3Var) {
        this.f22949a = o3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        w3 w3Var = this.f22949a.f23014e;
        w3Var.f23301b.a(new t3(w3Var));
    }
}
