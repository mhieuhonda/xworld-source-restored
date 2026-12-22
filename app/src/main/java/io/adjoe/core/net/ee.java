package io.adjoe.core.net;

import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class ee extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f26041a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ee(Context context) {
        super(0);
        this.f26041a = context;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return new sd(this.f26041a);
    }
}
