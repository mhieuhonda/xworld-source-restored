package io.adjoe.core.net;

import io.adjoe.sdk.internal.AdjoeActivity;

/* JADX INFO: loaded from: classes6.dex */
public final class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f26283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AdjoeActivity f26284b;

    public l(AdjoeActivity adjoeActivity, String str) {
        this.f26283a = str;
        this.f26284b = adjoeActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f26284b.b("document.onTrackingLinkLoaded && document.onTrackingLinkLoaded('" + this.f26283a + "');");
    }
}
