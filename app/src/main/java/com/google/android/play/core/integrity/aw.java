package com.google.android.play.core.integrity;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import j$.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class aw extends ResultReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ax f18594a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aw(ax axVar, Handler handler) {
        super(handler);
        Objects.requireNonNull(axVar);
        this.f18594a = axVar;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i10, Bundle bundle) {
        if (i10 == 1) {
            this.f18594a.f18595a.trySetResult(3);
        } else if (i10 == 2) {
            this.f18594a.f18595a.trySetResult(2);
        } else {
            if (i10 != 3) {
                return;
            }
            this.f18594a.f18595a.trySetResult(1);
        }
    }
}
