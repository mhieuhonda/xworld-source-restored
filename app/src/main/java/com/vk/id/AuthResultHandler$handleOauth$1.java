package com.vk.id;

import com.facebook.login.CustomTabLoginMethodHandler;
import kotlin.Metadata;
import kotlin.coroutines.e;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@pb.d(c = "com.vk.id.AuthResultHandler", f = "AuthResultHandler.kt", i = {0, 0, 1, 1}, l = {50, 74}, m = "handleOauth", n = {"this", CustomTabLoginMethodHandler.OAUTH_DIALOG, "this", CustomTabLoginMethodHandler.OAUTH_DIALOG}, s = {"L$0", "L$1", "L$0", "L$1"})
public final class AuthResultHandler$handleOauth$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AuthResultHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthResultHandler$handleOauth$1(AuthResultHandler authResultHandler, e<? super AuthResultHandler$handleOauth$1> eVar) {
        super(eVar);
        this.this$0 = authResultHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.c(null, this);
    }
}
