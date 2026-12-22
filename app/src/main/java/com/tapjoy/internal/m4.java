package com.tapjoy.internal;

import com.tapjoy.TapjoyLog;

/* JADX INFO: loaded from: classes6.dex */
public class m4 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n4 f22924a;

    public m4(n4 n4Var) {
        this.f22924a = n4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f22924a.f22953c.b();
        } catch (Exception e10) {
            StringBuilder sbA = w1.a("Failed to start with exception: ");
            sbA.append(e10.getMessage());
            TapjoyLog.d("TJOMViewabilityAgent", sbA.toString());
        }
    }
}
