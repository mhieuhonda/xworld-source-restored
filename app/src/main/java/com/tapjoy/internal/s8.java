package com.tapjoy.internal;

import android.content.Context;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes6.dex */
public class s8 extends z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final v7 f23178d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t8 f23179e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public r f23180f;

    public s8(Context context, v7 v7Var, t8 t8Var) {
        super(context);
        this.f23178d = v7Var;
        this.f23179e = t8Var;
        addView(t8Var, new ViewGroup.LayoutParams(-1, -1));
        this.f23180f = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0090  */
    @Override // com.tapjoy.internal.z, com.tapjoy.internal.a0, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onMeasure(int r7, int r8) {
        /*
            r6 = this;
            android.content.Context r0 = r6.getContext()
            com.tapjoy.internal.r r0 = com.tapjoy.internal.r.a(r0)
            com.tapjoy.internal.v7 r1 = r6.f23178d
            boolean r1 = r1.b()
            r2 = 3
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L72
            com.tapjoy.internal.v7 r1 = r6.f23178d
            boolean r1 = r1.a()
            if (r1 == 0) goto L57
            boolean r1 = r0.c()
            if (r1 == 0) goto L24
            com.tapjoy.internal.r r0 = com.tapjoy.internal.r.PORTRAIT
            goto L53
        L24:
            boolean r0 = r0.b()
            if (r0 == 0) goto L2d
            com.tapjoy.internal.r r0 = com.tapjoy.internal.r.LANDSCAPE
            goto L53
        L2d:
            android.content.Context r0 = r6.getContext()
            android.content.res.Resources r0 = r0.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
            int r0 = r0.orientation
            if (r0 == r4) goto L46
            r1 = 2
            if (r0 == r1) goto L43
            com.tapjoy.internal.r r0 = com.tapjoy.internal.r.UNSPECIFIED
            goto L48
        L43:
            com.tapjoy.internal.r r0 = com.tapjoy.internal.r.LANDSCAPE
            goto L48
        L46:
            com.tapjoy.internal.r r0 = com.tapjoy.internal.r.PORTRAIT
        L48:
            boolean r0 = r0.c()
            if (r0 == 0) goto L51
            com.tapjoy.internal.r r0 = com.tapjoy.internal.r.PORTRAIT
            goto L53
        L51:
            com.tapjoy.internal.r r0 = com.tapjoy.internal.r.LANDSCAPE
        L53:
            r6.setRotationCount(r3)
            goto L8c
        L57:
            com.tapjoy.internal.r r1 = com.tapjoy.internal.r.PORTRAIT
            boolean r5 = r0.b()
            if (r5 == 0) goto L6d
            int r0 = r0.a()
            if (r0 != r2) goto L69
            r6.setRotationCount(r4)
            goto L70
        L69:
            r6.setRotationCount(r2)
            goto L70
        L6d:
            r6.setRotationCount(r3)
        L70:
            r0 = r1
            goto L8c
        L72:
            com.tapjoy.internal.r r1 = com.tapjoy.internal.r.LANDSCAPE
            boolean r5 = r0.c()
            if (r5 == 0) goto L88
            int r0 = r0.a()
            if (r0 != r2) goto L84
            r6.setRotationCount(r4)
            goto L70
        L84:
            r6.setRotationCount(r4)
            goto L70
        L88:
            r6.setRotationCount(r3)
            goto L70
        L8c:
            com.tapjoy.internal.r r1 = r6.f23180f
            if (r1 == r0) goto L9b
            r6.f23180f = r0
            com.tapjoy.internal.t8 r1 = r6.f23179e
            boolean r0 = r0.b()
            r1.setLandscape(r0)
        L9b:
            super.onMeasure(r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tapjoy.internal.s8.onMeasure(int, int):void");
    }
}
