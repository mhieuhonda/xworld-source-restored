package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.Task;
import com.google.android.recaptcha.RecaptchaException;
import kotlin.coroutines.e;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.TimeoutCancellationException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class zzcq {
    private static zzcv zza;

    @NotNull
    public static final zzcv zza(@NotNull Application application) {
        zzcv zzcvVar = zza;
        if (zzcvVar == null) {
            zzcvVar = new zzcv(application);
        }
        if (zza == null) {
            zza = zzcvVar;
        }
        return zzcvVar;
    }

    public static final Object zzb(@NotNull Application application, @NotNull String str, long j10, @NotNull e eVar) throws RecaptchaException, TimeoutCancellationException, ApiException {
        return zzcv.zzh(zza(application), str, j10, null, null, null, eVar, 28, null);
    }

    @NotNull
    public static final Task zzc(@NotNull Application application, @NotNull String str, long j10) throws RecaptchaException, TimeoutCancellationException, ApiException {
        return zzas.zza(BuildersKt__Builders_commonKt.async$default(zza(application).zzd().zza(), null, null, new zzco(application, str, j10, null), 3, null));
    }

    public static final Object zzd(@NotNull Application application, @NotNull String str, @NotNull e eVar) throws RecaptchaException, ApiException {
        zzcv zzcvVarZza = zza(application);
        return zzcv.zzh(zzcvVarZza, str, 0L, null, zzcvVarZza.zzf, zzch.zzb, eVar, 2, null);
    }

    @NotNull
    public static final Task zze(@NotNull Application application, @NotNull String str) throws RecaptchaException, ApiException {
        return zzas.zza(BuildersKt__Builders_commonKt.async$default(zza(application).zzd().zza(), null, null, new zzcp(application, str, null), 3, null));
    }
}
