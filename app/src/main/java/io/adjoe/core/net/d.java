package io.adjoe.core.net;

import io.adjoe.sdk.internal.AdjoeActivity;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f25972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AdjoeActivity f25973b;

    public d(AdjoeActivity adjoeActivity, String str) {
        this.f25973b = adjoeActivity;
        this.f25972a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f25973b.b("document.onTrackingLinkLoaded && document.onTrackingLinkLoaded('" + this.f25972a + "');");
    }
}
