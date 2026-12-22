package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes4.dex */
final class ay {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.play.integrity.internal.bb f18601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.play.integrity.internal.bb f18602b;

    public ay(com.google.android.play.integrity.internal.bb bbVar, com.google.android.play.integrity.internal.bb bbVar2) {
        this.f18601a = bbVar;
        this.f18602b = bbVar2;
    }

    public final ax a(Activity activity, TaskCompletionSource taskCompletionSource, com.google.android.play.integrity.internal.ae aeVar) {
        Context context = (Context) this.f18601a.a();
        context.getClass();
        t tVar = (t) this.f18602b.a();
        tVar.getClass();
        activity.getClass();
        aeVar.getClass();
        return new ax(context, tVar, activity, taskCompletionSource, aeVar);
    }
}
