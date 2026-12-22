package io.adjoe.core.net;

import io.adjoe.sdk.studio.PlaytimeExecuteEngagementListener;
import io.adjoe.sdk.studio.PlaytimeResponseError;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class eb extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlaytimeExecuteEngagementListener f26038a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb(PlaytimeExecuteEngagementListener playtimeExecuteEngagementListener) {
        super(1);
        this.f26038a = playtimeExecuteEngagementListener;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Exception error = (Exception) obj;
        Intrinsics.checkNotNullParameter(error, "error");
        this.f26038a.onError(new PlaytimeResponseError(error));
        return Unit.INSTANCE;
    }
}
