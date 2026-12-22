package com.google.android.gms.internal.p002firebaseauthapi;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class zzame<K, V> {
    public static <K, V> int zza(zzamd<K, V> zzamdVar, K k10, V v10) {
        return zzakx.zza(zzamdVar.zza, 1, k10) + zzakx.zza(zzamdVar.zzc, 2, v10);
    }

    public static <K, V> void zza(zzakn zzaknVar, zzamd<K, V> zzamdVar, K k10, V v10) throws IOException {
        zzakx.zza(zzaknVar, zzamdVar.zza, 1, k10);
        zzakx.zza(zzaknVar, zzamdVar.zzc, 2, v10);
    }
}
