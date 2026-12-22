package io.adjoe.core.net;

import io.adjoe.sdk.studio.PlaytimeExecuteEngagementListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class j5 extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlaytimeExecuteEngagementListener f26235a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j5(PlaytimeExecuteEngagementListener playtimeExecuteEngagementListener) {
        super(0);
        this.f26235a = playtimeExecuteEngagementListener;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f26235a.onFinished();
        return Unit.INSTANCE;
    }
}
