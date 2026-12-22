package com.tapjoy.internal;

import com.tapjoy.TJConnectListener;
import com.tapjoy.internal.c6;

/* JADX INFO: loaded from: classes6.dex */
public class b6 implements TJConnectListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c6 f22440a;

    public b6(c6 c6Var) {
        this.f22440a = c6Var;
    }

    @Override // com.tapjoy.TJConnectListener
    public void onConnectFailure() {
        this.f22440a.a(false);
    }

    @Override // com.tapjoy.TJConnectListener
    public void onConnectSuccess() {
        this.f22440a.a(c6.c.CONNECTED);
        this.f22440a.a(true);
    }
}
