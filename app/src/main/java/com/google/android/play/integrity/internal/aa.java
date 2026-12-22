package com.google.android.play.integrity.internal;

import android.os.IBinder;
import android.os.IInterface;
import j$.util.Objects;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class aa extends t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ IBinder f18700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ac f18701b;

    public aa(ac acVar, IBinder iBinder) {
        this.f18700a = iBinder;
        Objects.requireNonNull(acVar);
        this.f18701b = acVar;
    }

    @Override // com.google.android.play.integrity.internal.t
    public final void b() {
        ae aeVar = this.f18701b.f18703a;
        aeVar.f18718o = (IInterface) aeVar.f18713j.a(this.f18700a);
        ae.s(aeVar);
        aeVar.f18711h = false;
        Iterator it = aeVar.f18708e.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        aeVar.f18708e.clear();
    }
}
