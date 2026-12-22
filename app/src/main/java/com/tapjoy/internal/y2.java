package com.tapjoy.internal;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: loaded from: classes6.dex */
public class y2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SuppressLint({"StaticFieldLeak"})
    public static y2 f23413b = new y2();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f23414a;

    public Context a() {
        return this.f23414a;
    }

    public void a(Context context) {
        this.f23414a = context != null ? context.getApplicationContext() : null;
    }
}
