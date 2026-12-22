package com.google.android.gms.internal.p002firebaseauthapi;

import com.fasterxml.jackson.core.json.a;
import com.google.common.base.Ascii;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.util.Arrays;
import org.msgpack.core.c;

/* JADX INFO: loaded from: classes4.dex */
public final class zzng {
    private static final byte[][] zza = {new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new byte[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new byte[]{c.a.NEGFIXINT_PREFIX, -21, 122, 124, 59, 65, -72, -82, Ascii.SYN, 86, -29, -6, -15, -97, c.a.BIN8, 106, c.a.STR16, 9, -115, -21, -100, 50, -79, -3, -122, 98, 5, Ascii.SYN, 95, 73, -72, 0}, new byte[]{95, -100, -107, -68, -93, 80, -116, 36, -79, c.a.INT8, -79, 85, -100, -125, a.UTF8_BOM_1, 91, 4, 68, 92, c.a.BIN8, 88, Ascii.FS, -114, -122, c.a.FIXEXT16, 34, 78, c.a.ARRAY32, c.a.INT8, -97, 17, 87}, new byte[]{-20, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 127}, new byte[]{-19, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 127}, new byte[]{-18, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 127}};

    public static void zza(long[] jArr, byte[] bArr, byte[] bArr2) throws InvalidKeyException {
        int i10 = 32;
        if (bArr2.length != 32) {
            throw new InvalidKeyException("Public key length is not 32-byte");
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr2, bArr2.length);
        bArrCopyOf[31] = (byte) (bArrCopyOf[31] & 127);
        int i11 = 0;
        int i12 = 0;
        while (true) {
            byte[][] bArr3 = zza;
            if (i12 >= bArr3.length) {
                long[] jArrZza = zznm.zza(bArrCopyOf);
                long[] jArr2 = new long[19];
                long[] jArr3 = new long[19];
                jArr3[0] = 1;
                long[] jArr4 = new long[19];
                jArr4[0] = 1;
                long[] jArr5 = new long[19];
                long[] jArr6 = new long[19];
                long[] jArr7 = new long[19];
                jArr7[0] = 1;
                long[] jArr8 = new long[19];
                long[] jArr9 = new long[19];
                jArr9[0] = 1;
                int i13 = 10;
                System.arraycopy(jArrZza, 0, jArr2, 0, 10);
                int i14 = 0;
                while (i14 < i10) {
                    int i15 = bArr[31 - i14] & 255;
                    while (i11 < 8) {
                        int i16 = (i15 >> (7 - i11)) & 1;
                        zza(jArr4, jArr2, i16);
                        zza(jArr5, jArr3, i16);
                        long[] jArrCopyOf = Arrays.copyOf(jArr4, i13);
                        int i17 = i15;
                        long[] jArr10 = new long[19];
                        int i18 = i11;
                        long[] jArr11 = new long[19];
                        int i19 = i14;
                        long[] jArr12 = new long[19];
                        long[] jArr13 = new long[19];
                        long[] jArr14 = new long[19];
                        long[] jArr15 = jArr9;
                        long[] jArr16 = new long[19];
                        long[] jArr17 = new long[19];
                        zznm.zzd(jArr4, jArr5);
                        zznm.zzc(jArr5, jArrCopyOf);
                        long[] jArrCopyOf2 = Arrays.copyOf(jArr2, 10);
                        zznm.zzd(jArr2, jArr3);
                        zznm.zzc(jArr3, jArrCopyOf2);
                        zznm.zzb(jArr13, jArr2, jArr5);
                        zznm.zzb(jArr14, jArr4, jArr3);
                        zznm.zzb(jArr13);
                        zznm.zza(jArr13);
                        zznm.zzb(jArr14);
                        zznm.zza(jArr14);
                        long[] jArr18 = jArr2;
                        System.arraycopy(jArr13, 0, jArrCopyOf2, 0, 10);
                        zznm.zzd(jArr13, jArr14);
                        zznm.zzc(jArr14, jArrCopyOf2);
                        zznm.zzb(jArr17, jArr13);
                        zznm.zzb(jArr16, jArr14);
                        zznm.zzb(jArr14, jArr16, jArrZza);
                        zznm.zzb(jArr14);
                        zznm.zza(jArr14);
                        System.arraycopy(jArr17, 0, jArr6, 0, 10);
                        System.arraycopy(jArr14, 0, jArr7, 0, 10);
                        zznm.zzb(jArr11, jArr4);
                        zznm.zzb(jArr12, jArr5);
                        zznm.zzb(jArr8, jArr11, jArr12);
                        zznm.zzb(jArr8);
                        zznm.zza(jArr8);
                        zznm.zzc(jArr12, jArr11);
                        Arrays.fill(jArr10, 10, 18, 0L);
                        zznm.zza(jArr10, jArr12, 121665L);
                        zznm.zza(jArr10);
                        zznm.zzd(jArr10, jArr11);
                        zznm.zzb(jArr15, jArr12, jArr10);
                        zznm.zzb(jArr15);
                        zznm.zza(jArr15);
                        zza(jArr8, jArr6, i16);
                        zza(jArr15, jArr7, i16);
                        i11 = i18 + 1;
                        long[] jArr19 = jArr7;
                        jArr7 = jArr3;
                        jArr3 = jArr19;
                        long[] jArr20 = jArr8;
                        jArr8 = jArr4;
                        jArr4 = jArr20;
                        jArr9 = jArr5;
                        jArr5 = jArr15;
                        jArr2 = jArr6;
                        i15 = i17;
                        i14 = i19;
                        jArr6 = jArr18;
                        i13 = 10;
                    }
                    i14++;
                    i10 = 32;
                    i11 = 0;
                    i13 = 10;
                }
                int i20 = i13;
                long[] jArr21 = new long[i20];
                zznm.zza(jArr21, jArr5);
                zznm.zza(jArr, jArr4, jArr21);
                long[] jArr22 = new long[i20];
                long[] jArr23 = new long[i20];
                long[] jArr24 = new long[11];
                long[] jArr25 = new long[11];
                long[] jArr26 = new long[11];
                zznm.zza(jArr22, jArrZza, jArr);
                zznm.zzd(jArr23, jArrZza, jArr);
                long[] jArr27 = new long[i20];
                jArr27[0] = 486662;
                zznm.zzd(jArr25, jArr23, jArr27);
                zznm.zza(jArr25, jArr25, jArr3);
                zznm.zzd(jArr25, jArr2);
                zznm.zza(jArr25, jArr25, jArr22);
                zznm.zza(jArr25, jArr25, jArr2);
                zznm.zza(jArr24, jArr25, 4L);
                zznm.zza(jArr24);
                zznm.zza(jArr25, jArr22, jArr3);
                zznm.zzc(jArr25, jArr25, jArr3);
                zznm.zza(jArr26, jArr23, jArr2);
                zznm.zzd(jArr25, jArr25, jArr26);
                zznm.zzb(jArr25, jArr25);
                if (MessageDigest.isEqual(zznm.zzc(jArr24), zznm.zzc(jArr25))) {
                    return;
                }
                throw new IllegalStateException("Arithmetic error in curve multiplication with the public key: " + zzzx.zza(bArr2));
            }
            if (MessageDigest.isEqual(bArr3[i12], bArrCopyOf)) {
                throw new InvalidKeyException("Banned public key: " + zzzx.zza(bArr3[i12]));
            }
            i12++;
        }
    }

    private static void zza(long[] jArr, long[] jArr2, int i10) {
        int i11 = -i10;
        for (int i12 = 0; i12 < 10; i12++) {
            int i13 = (((int) jArr[i12]) ^ ((int) jArr2[i12])) & i11;
            jArr[i12] = ((int) r1) ^ i13;
            jArr2[i12] = ((int) jArr2[i12]) ^ i13;
        }
    }
}
