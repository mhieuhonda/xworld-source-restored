package com.google.android.gms.internal.p002firebaseauthapi;

import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Base64Utils;
import he.e;
import java.io.UnsupportedEncodingException;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zzahx {
    public static long zza(String str) {
        zzahw zzahwVarZzb = zzb(str);
        return zzahwVarZzb.zza().longValue() - zzahwVarZzb.zzb().longValue();
    }

    @NonNull
    private static zzahw zzb(String str) {
        Preconditions.checkNotEmpty(str);
        List<String> listZza = zzt.zza(e.EXTENSION_SEPARATOR).zza((CharSequence) str);
        if (listZza.size() >= 2) {
            try {
                return zzahw.zza(new String(Base64Utils.decodeUrlSafeNoPadding(listZza.get(1)), "UTF-8"));
            } catch (UnsupportedEncodingException e10) {
                throw new RuntimeException("Unable to decode token", e10);
            }
        }
        throw new RuntimeException("Invalid idToken " + str);
    }
}
