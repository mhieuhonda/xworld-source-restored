package com.google.android.play.core.integrity;

import android.app.Activity;
import android.os.Bundle;
import com.google.android.gms.tasks.Task;
import j$.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class ap extends ag {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ aq f18575a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ap(aq aqVar, String str, long j10) {
        super(str, j10);
        Objects.requireNonNull(aqVar);
        this.f18575a = aqVar;
    }

    @Override // com.google.android.play.core.integrity.ag
    public final Task b(Activity activity, Bundle bundle) {
        return this.f18575a.f18576a.b(activity, bundle);
    }
}
