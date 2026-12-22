package com.google.android.gms.internal.mlkit_vision_common;

/* JADX INFO: loaded from: classes4.dex */
public final class zzlk {
    private static zzlk zza;

    private zzlk() {
    }

    public static synchronized zzlk zza() {
        try {
            if (zza == null) {
                zza = new zzlk();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return zza;
    }

    public static final boolean zzb() {
        return zzlj.zza("mlkit-dev-profiling");
    }
}
