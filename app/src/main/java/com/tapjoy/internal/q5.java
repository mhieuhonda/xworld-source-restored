package com.tapjoy.internal;

import android.content.Context;
import com.tapjoy.TJPlacement;
import com.tapjoy.TJPlacementListener;
import com.tapjoy.TJPlacementManager;
import com.tapjoy.internal.k7;
import com.tapjoy.internal.s5;
import java.util.HashMap;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;

/* JADX INFO: loaded from: classes6.dex */
public class q5 extends s6 implements Observer {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f23104d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<String, Integer> f23102b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j5 f23103c = new j5(3600000, 3600000);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final x5<Void> f23105e = new a(this);

    static {
        s6.f23176a = new q5();
    }

    public static void a() {
    }

    @Override // java.util.Observer
    public void update(Observable observable, Object obj) {
        s5.a aVar = s5.f23171a;
    }

    public class a extends x5<Void> {
        public a(q5 q5Var) {
        }

        @Override // com.tapjoy.internal.x5
        public TJPlacement a(Context context, TJPlacementListener tJPlacementListener, Void r42) {
            return TJPlacementManager.createPlacement(context, "AppLaunch", true, tJPlacementListener);
        }

        @Override // com.tapjoy.internal.x5
        public String b(Void r12) {
            return "AppLaunch";
        }

        @Override // com.tapjoy.internal.x5
        public boolean a() {
            if (!super.a()) {
                return false;
            }
            k7 k7Var = k7.f22869a;
            if (k7Var != null && k7Var.a()) {
                return false;
            }
            k7.a aVar = k7.f22870b;
            return aVar == null || aVar.f22873c.a();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0055  */
    @Override // com.tapjoy.internal.s6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(android.app.Activity r4) {
        /*
            r3 = this;
            if (r4 == 0) goto L49
            int r0 = r4.getTaskId()
            r1 = -1
            if (r0 != r1) goto La
            goto L49
        La:
            android.content.Intent r4 = r4.getIntent()
            if (r4 == 0) goto L49
            java.util.Set r1 = r4.getCategories()
            if (r1 == 0) goto L49
            java.lang.String r2 = "android.intent.category.LAUNCHER"
            boolean r1 = r1.contains(r2)
            if (r1 == 0) goto L49
            java.lang.String r1 = r4.getAction()
            java.lang.String r2 = "android.intent.action.MAIN"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L49
            android.content.ComponentName r4 = r4.getComponent()
            if (r4 != 0) goto L31
            goto L49
        L31:
            java.lang.String r4 = r4.getClassName()
            java.util.Map<java.lang.String, java.lang.Integer> r1 = r3.f23102b
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            java.lang.Object r4 = r1.put(r4, r2)
            java.lang.Integer r4 = (java.lang.Integer) r4
            if (r4 == 0) goto L55
            int r4 = r4.intValue()
            if (r4 != r0) goto L55
        L49:
            boolean r4 = r3.f23104d
            if (r4 != 0) goto L5b
            com.tapjoy.internal.j5 r4 = r3.f23103c
            boolean r4 = r4.a()
            if (r4 == 0) goto L5b
        L55:
            com.tapjoy.internal.x5<java.lang.Void> r4 = r3.f23105e
            r0 = 0
            r4.c(r0)
        L5b:
            r4 = 1
            r3.f23104d = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tapjoy.internal.q5.a(android.app.Activity):void");
    }
}
