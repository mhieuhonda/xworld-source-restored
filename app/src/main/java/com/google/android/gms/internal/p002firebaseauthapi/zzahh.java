package com.google.android.gms.internal.p002firebaseauthapi;

import ru.ok.android.sdk.d;

/* JADX INFO: loaded from: classes4.dex */
public enum zzahh {
    REFRESH_TOKEN(d.PARAM_REFRESH_TOKEN),
    AUTHORIZATION_CODE("authorization_code");

    private final String zzd;

    zzahh(String str) {
        this.zzd = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.zzd;
    }
}
