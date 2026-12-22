package io.adjoe.utils;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import o5.a;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\u001a=\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0007"}, d2 = {a.GPS_DIRECTION_TRUE, "Lkotlin/Result;", "Lkotlin/Function1;", "", "transform", "mapThrowable", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "utils_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class ResultKt {
    public static final <T> Object mapThrowable(Object obj, Function1<? super Throwable, ? extends Throwable> transform) {
        Intrinsics.checkNotNullParameter(transform, "transform");
        Throwable thM4922exceptionOrNullimpl = Result.m4922exceptionOrNullimpl(obj);
        return thM4922exceptionOrNullimpl == null ? obj : Result.m4919constructorimpl(l.createFailure(transform.invoke(thM4922exceptionOrNullimpl)));
    }
}
