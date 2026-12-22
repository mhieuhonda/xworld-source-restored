package com.tapjoy.internal;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import j$.util.DesugarCollections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public final class b2 extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f22379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AudioManager f22380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y1 f22381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a2 f22382d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f22383e;

    public b2(Handler handler, Context context, y1 y1Var, a2 a2Var) {
        super(handler);
        this.f22379a = context;
        this.f22380b = (AudioManager) context.getSystemService("audio");
        this.f22381c = y1Var;
        this.f22382d = a2Var;
    }

    public final float a() {
        return this.f22381c.a(this.f22380b.getStreamVolume(3), this.f22380b.getStreamMaxVolume(3));
    }

    public final void b() {
        a2 a2Var = this.f22382d;
        float f10 = this.f22383e;
        b3 b3Var = (b3) a2Var;
        b3Var.f22385a = f10;
        if (b3Var.f22389e == null) {
            b3Var.f22389e = v2.f23250c;
        }
        Iterator it = DesugarCollections.unmodifiableCollection(b3Var.f22389e.f23252b).iterator();
        while (it.hasNext()) {
            ((q2) it.next()).f23091e.a(f10);
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z10) {
        super.onChange(z10);
        float fA = this.f22381c.a(this.f22380b.getStreamVolume(3), this.f22380b.getStreamMaxVolume(3));
        if (fA != this.f22383e) {
            this.f22383e = fA;
            b();
        }
    }
}
