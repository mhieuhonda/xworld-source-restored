package com.google.android.gms.internal.p002firebaseauthapi;

import j$.util.DesugarCollections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class zzoj {
    private HashMap<String, String> zza = new HashMap<>();

    public final zzok zza() {
        if (this.zza == null) {
            throw new IllegalStateException("cannot call build() twice");
        }
        zzok zzokVar = new zzok(DesugarCollections.unmodifiableMap(this.zza));
        this.zza = null;
        return zzokVar;
    }
}
