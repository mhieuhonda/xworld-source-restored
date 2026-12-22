package com.tapjoy.internal;

import android.content.Context;
import android.os.Handler;

/* JADX INFO: loaded from: classes6.dex */
public class c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f22459a;

    public String a() {
        return "1.3.16-tapjoy";
    }

    public boolean b() {
        return this.f22459a;
    }

    public void a(Context context) {
        a.a((Object) context, "Application Context cannot be null");
        if (this.f22459a) {
            return;
        }
        this.f22459a = true;
        b3 b3VarC = b3.c();
        b3VarC.f22388d = b3VarC.f22386b.a(new Handler(), context, b3VarC.f22387c.a(), b3VarC);
        w2.f23296d.a(context);
        h3.a(context);
        y2.f23413b.a(context);
    }
}
