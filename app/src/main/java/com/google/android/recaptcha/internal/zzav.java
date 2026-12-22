package com.google.android.recaptcha.internal;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class zzav {
    public static final /* synthetic */ int zza = 0;
    private static zzav zzb;

    @NotNull
    private static final Map zzc = new LinkedHashMap();

    @NotNull
    private static final Function0 zzd = zzat.zza;

    @NotNull
    private final Map zze;

    public final Object zzb(int i10) {
        return this.zze.get(Integer.valueOf(i10));
    }
}
