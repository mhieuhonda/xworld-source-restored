package io.adjoe.core.net;

import io.adjoe.sdk.studio.PlaytimePermissionsListener;
import io.adjoe.sdk.studio.PlaytimeResponseError;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class zc extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlaytimePermissionsListener f26841a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc(PlaytimePermissionsListener playtimePermissionsListener) {
        super(1);
        this.f26841a = playtimePermissionsListener;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Exception it = (Exception) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f26841a.onError(new PlaytimeResponseError(it));
        return Unit.INSTANCE;
    }
}
