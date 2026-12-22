package io.adjoe.core.net;

import io.adjoe.sdk.PlaytimeInitialisationListener;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class i9 implements PlaytimeInitialisationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function0 f26207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1 f26208b;

    public i9(Function0 function0, Function1 function1) {
        this.f26207a = function0;
        this.f26208b = function1;
    }

    @Override // io.adjoe.sdk.PlaytimeInitialisationListener
    public final void onInitialisationError(Exception exc) {
        this.f26208b.invoke(exc);
    }

    @Override // io.adjoe.sdk.PlaytimeInitialisationListener
    public final void onInitialisationFinished() {
        this.f26207a.invoke();
    }
}
