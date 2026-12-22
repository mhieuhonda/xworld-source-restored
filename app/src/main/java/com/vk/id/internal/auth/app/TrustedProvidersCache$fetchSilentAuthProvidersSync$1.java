package com.vk.id.internal.auth.app;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@pb.d(c = "com.vk.id.internal.auth.app.TrustedProvidersCache", f = "TrustedProvidersCache.kt", i = {0}, l = {ConstraintLayout.b.a.LAYOUT_CONSTRAINT_TAG}, m = "fetchSilentAuthProvidersSync", n = {"this"}, s = {"L$0"})
public final class TrustedProvidersCache$fetchSilentAuthProvidersSync$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TrustedProvidersCache this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrustedProvidersCache$fetchSilentAuthProvidersSync$1(TrustedProvidersCache trustedProvidersCache, kotlin.coroutines.e<? super TrustedProvidersCache$fetchSilentAuthProvidersSync$1> eVar) {
        super(eVar);
        this.this$0 = trustedProvidersCache;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a(this);
    }
}
