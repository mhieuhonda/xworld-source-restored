package com.google.android.play.core.integrity;

import android.app.Activity;
import android.os.Bundle;
import com.google.android.gms.tasks.Task;
import j$.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class bo extends ag {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bp f18634a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bo(bp bpVar, String str, long j10) {
        super(str, j10);
        Objects.requireNonNull(bpVar);
        this.f18634a = bpVar;
    }

    @Override // com.google.android.play.core.integrity.ag
    public final Task b(Activity activity, Bundle bundle) {
        bp bpVar = this.f18634a;
        bundle.putLong("cloud.prj", bpVar.f18637e);
        return bpVar.f18635c.c(activity, bundle);
    }
}
