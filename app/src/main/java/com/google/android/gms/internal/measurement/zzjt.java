package com.google.android.gms.internal.measurement;

import android.net.Uri;
import androidx.collection.l0;

/* JADX INFO: loaded from: classes4.dex */
public final class zzjt {
    private final l0 zza;

    public zzjt(l0 l0Var) {
        this.zza = l0Var;
    }

    public final String zza(Uri uri, String str, String str2, String str3) {
        l0 l0Var = uri != null ? (l0) this.zza.get(uri.toString()) : null;
        if (l0Var == null) {
            return null;
        }
        return (String) l0Var.get("".concat(str3));
    }
}
