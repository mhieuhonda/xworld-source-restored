package com.google.android.play.integrity.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import j$.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class ac implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ae f18703a;

    public /* synthetic */ ac(ae aeVar, ad adVar) {
        Objects.requireNonNull(aeVar);
        this.f18703a = aeVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        ae aeVar = this.f18703a;
        aeVar.f18706c.d("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        aeVar.c().post(new aa(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        ae aeVar = this.f18703a;
        aeVar.f18706c.d("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        aeVar.c().post(new ab(this));
    }
}
