package io.adjoe.core.net;

import io.adjoe.sdk.internal.PlaytimePartnerApp;
import io.adjoe.sdk.studio.PlaytimeExecuteEngagementListener;
import io.adjoe.sdk.studio.PlaytimeResponseError;
import kotlin.Unit;

/* JADX INFO: loaded from: classes6.dex */
public final class h5 implements PlaytimePartnerApp.ClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlaytimeExecuteEngagementListener f26167a;

    public h5(PlaytimeExecuteEngagementListener playtimeExecuteEngagementListener) {
        this.f26167a = playtimeExecuteEngagementListener;
    }

    @Override // io.adjoe.sdk.internal.PlaytimePartnerApp.ClickListener
    public final void onAlreadyClicking() {
        this.f26167a.onAlreadyEngaging();
    }

    @Override // io.adjoe.sdk.internal.PlaytimePartnerApp.ClickListener
    public final void onError(Exception exc) {
        Unit unit;
        if (exc != null) {
            this.f26167a.onError(new PlaytimeResponseError(exc));
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            this.f26167a.onError(null);
        }
    }

    @Override // io.adjoe.sdk.internal.PlaytimePartnerApp.ClickListener
    public final void onFinished() {
        this.f26167a.onFinished();
    }
}
