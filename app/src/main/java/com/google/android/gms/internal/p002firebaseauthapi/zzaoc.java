package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.common.base.Ascii;
import fe.f1;

/* JADX INFO: loaded from: classes4.dex */
final class zzaoc {
    private static boolean zza(byte b10) {
        return b10 > -65;
    }

    public static /* synthetic */ void zza(byte b10, byte b11, byte b12, byte b13, char[] cArr, int i10) throws zzall {
        if (zza(b11) || (((b10 << Ascii.FS) + (b11 + 112)) >> 30) != 0 || zza(b12) || zza(b13)) {
            throw zzall.zzd();
        }
        int i11 = ((b10 & 7) << 18) | ((b11 & f1.REPLACEMENT_BYTE) << 12) | ((b12 & f1.REPLACEMENT_BYTE) << 6) | (b13 & f1.REPLACEMENT_BYTE);
        cArr[i10] = (char) ((i11 >>> 10) + f1.HIGH_SURROGATE_HEADER);
        cArr[i10 + 1] = (char) ((i11 & 1023) + 56320);
    }

    public static /* synthetic */ void zza(byte b10, char[] cArr, int i10) {
        cArr[i10] = (char) b10;
    }

    public static /* synthetic */ void zza(byte b10, byte b11, byte b12, char[] cArr, int i10) throws zzall {
        if (!zza(b11) && ((b10 != -32 || b11 >= -96) && ((b10 != -19 || b11 < -96) && !zza(b12)))) {
            cArr[i10] = (char) (((b10 & Ascii.SI) << 12) | ((b11 & f1.REPLACEMENT_BYTE) << 6) | (b12 & f1.REPLACEMENT_BYTE));
            return;
        }
        throw zzall.zzd();
    }

    public static /* synthetic */ void zza(byte b10, byte b11, char[] cArr, int i10) throws zzall {
        if (b10 >= -62 && !zza(b11)) {
            cArr[i10] = (char) (((b10 & Ascii.US) << 6) | (b11 & f1.REPLACEMENT_BYTE));
            return;
        }
        throw zzall.zzd();
    }
}
