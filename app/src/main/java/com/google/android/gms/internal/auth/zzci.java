package com.google.android.gms.internal.auth;

import android.net.Uri;
import androidx.collection.l0;

/* JADX INFO: loaded from: classes4.dex */
public final class zzci {
    private final l0 zza;

    public zzci(l0 l0Var) {
        this.zza = l0Var;
    }

    public final String zza(Uri uri, String str, String str2, String str3) {
        l0 l0Var;
        if (uri != null) {
            l0Var = (l0) this.zza.get(uri.toString());
        } else {
            l0Var = null;
        }
        if (l0Var == null) {
            return null;
        }
        return (String) l0Var.get("".concat(str3));
    }
}
