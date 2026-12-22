package com.google.android.recaptcha.internal;

import kotlin.Result;
import kotlin.coroutines.e;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
final class zzcw extends ContinuationImpl {
    /* synthetic */ Object zza;
    final /* synthetic */ zzdc zzb;
    int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcw(zzdc zzdcVar, e eVar) {
        super(eVar);
        this.zzb = zzdcVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(@NotNull Object obj) {
        this.zza = obj;
        this.zzc |= Integer.MIN_VALUE;
        Object objMo4066execute0E7RQCE = this.zzb.mo4066execute0E7RQCE(null, 0L, this);
        return objMo4066execute0E7RQCE == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objMo4066execute0E7RQCE : Result.m4918boximpl(objMo4066execute0E7RQCE);
    }
}
