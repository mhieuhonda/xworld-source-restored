package io.adjoe.core.net;

import io.adjoe.sdk.PlaytimeOptionsListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class z9 extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlaytimeOptionsListener f26839a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z9(PlaytimeOptionsListener playtimeOptionsListener) {
        super(1);
        this.f26839a = playtimeOptionsListener;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String localizedMessage;
        Exception exc = (Exception) obj;
        if (exc != null && (localizedMessage = exc.getLocalizedMessage()) != null) {
            this.f26839a.onError(localizedMessage);
        }
        return Unit.INSTANCE;
    }
}
