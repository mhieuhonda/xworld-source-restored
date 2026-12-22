package com.google.android.gms.internal.mlkit_vision_common;

/* JADX INFO: loaded from: classes4.dex */
public final class zzlg {
    private static zzlf zza;

    public static synchronized zzkx zza(zzkr zzkrVar) {
        try {
            if (zza == null) {
                zza = new zzlf(null);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (zzkx) zza.get(zzkrVar);
    }

    public static synchronized zzkx zzb(String str) {
        return zza(zzkr.zzd("vision-common").zzd());
    }
}
