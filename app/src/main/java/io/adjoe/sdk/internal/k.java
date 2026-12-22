package io.adjoe.sdk.internal;

import io.adjoe.core.net.g1;
import io.adjoe.core.net.x5;
import io.adjoe.sdk.internal.PlaytimePartnerApp;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class k extends g1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PlaytimePartnerApp.ViewListener f27853b;

    public k(PlaytimePartnerApp.ViewListener viewListener) {
        this.f27853b = viewListener;
    }

    @Override // io.adjoe.core.net.g1
    public final void a(JSONObject jSONObject) {
        this.f27853b.onFinished();
    }

    @Override // io.adjoe.core.net.g1
    public final void a(x5 x5Var) {
        this.f27853b.onError();
    }
}
