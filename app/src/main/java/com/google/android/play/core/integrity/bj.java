package com.google.android.play.core.integrity;

import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class bj extends com.google.android.play.integrity.internal.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f18617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ bs f18618b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bj(bs bsVar, TaskCompletionSource taskCompletionSource, Context context) {
        super(taskCompletionSource);
        this.f18617a = context;
        Objects.requireNonNull(bsVar);
        this.f18618b = bsVar;
    }

    @Override // com.google.android.play.integrity.internal.t
    public final void b() {
        this.f18618b.f18644d.trySetResult(Integer.valueOf(com.google.android.play.integrity.internal.ai.a(this.f18617a)));
    }
}
