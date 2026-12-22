package com.google.crypto.tink.subtle;

import com.google.crypto.tink.KeyWrap;
import com.reown.android.internal.common.crypto.kmr.BouncyCastleKeyManagementRepository;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes5.dex */
public class Kwp implements KeyWrap {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    static final int MAX_WRAP_KEY_SIZE = 4096;
    static final int MIN_WRAP_KEY_SIZE = 16;
    static final byte[] PREFIX = {-90, 89, 89, -90};
    static final int ROUNDS = 6;
    private final SecretKey aesKey;

    public Kwp(byte[] bArr) throws GeneralSecurityException {
        if (bArr.length != 16 && bArr.length != 32) {
            throw new GeneralSecurityException("Unsupported key length");
        }
        this.aesKey = new SecretKeySpec(bArr, BouncyCastleKeyManagementRepository.AES);
    }

    private byte[] computeW(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr2.length <= 8 || bArr2.length > 2147483631 || bArr.length != 8) {
            throw new GeneralSecurityException("computeW called with invalid parameters");
        }
        int iWrappingSize = wrappingSize(bArr2.length);
        byte[] bArr3 = new byte[iWrappingSize];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, 8, bArr2.length);
        int i10 = 1;
        int i11 = (iWrappingSize / 8) - 1;
        Cipher engineFactory = EngineFactory.CIPHER.getInstance("AES/ECB/NoPadding");
        engineFactory.init(1, this.aesKey);
        byte[] bArr4 = new byte[16];
        System.arraycopy(bArr3, 0, bArr4, 0, 8);
        int i12 = 0;
        while (i12 < 6) {
            int i13 = 0;
            while (i13 < i11) {
                int i14 = i13 + 1;
                int i15 = i14 * 8;
                System.arraycopy(bArr3, i15, bArr4, 8, 8);
                engineFactory.doFinal(bArr4, 0, 16, bArr4);
                int i16 = (i12 * i11) + i13 + i10;
                for (int i17 = 0; i17 < 4; i17++) {
                    int i18 = 7 - i17;
                    bArr4[i18] = (byte) (((byte) (i16 & 255)) ^ bArr4[i18]);
                    i16 >>>= 8;
                }
                System.arraycopy(bArr4, 8, bArr3, i15, 8);
                i13 = i14;
                i10 = 1;
            }
            i12++;
            i10 = 1;
        }
        System.arraycopy(bArr4, 0, bArr3, 0, 8);
        return bArr3;
    }

    private byte[] invertW(byte[] bArr) throws GeneralSecurityException {
        if (bArr.length < 24 || bArr.length % 8 != 0) {
            throw new GeneralSecurityException("Incorrect data size");
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        int length = bArrCopyOf.length / 8;
        int i10 = length - 1;
        Cipher engineFactory = EngineFactory.CIPHER.getInstance("AES/ECB/NoPadding");
        engineFactory.init(2, this.aesKey);
        byte[] bArr2 = new byte[16];
        System.arraycopy(bArrCopyOf, 0, bArr2, 0, 8);
        for (int i11 = 5; i11 >= 0; i11--) {
            for (int i12 = length - 2; i12 >= 0; i12--) {
                int i13 = (i12 + 1) * 8;
                System.arraycopy(bArrCopyOf, i13, bArr2, 8, 8);
                int i14 = (i11 * i10) + i12 + 1;
                for (int i15 = 0; i15 < 4; i15++) {
                    int i16 = 7 - i15;
                    bArr2[i16] = (byte) (bArr2[i16] ^ ((byte) (i14 & 255)));
                    i14 >>>= 8;
                }
                engineFactory.doFinal(bArr2, 0, 16, bArr2);
                System.arraycopy(bArr2, 8, bArrCopyOf, i13, 8);
            }
        }
        System.arraycopy(bArr2, 0, bArrCopyOf, 0, 8);
        return bArrCopyOf;
    }

    private int wrappingSize(int i10) {
        return i10 + (7 - ((i10 + 7) % 8)) + 8;
    }

    @Override // com.google.crypto.tink.KeyWrap
    public byte[] unwrap(byte[] bArr) throws GeneralSecurityException {
        int i10;
        if (bArr.length < wrappingSize(16)) {
            throw new GeneralSecurityException("Wrapped key size is too small");
        }
        if (bArr.length > wrappingSize(4096)) {
            throw new GeneralSecurityException("Wrapped key size is too large");
        }
        if (bArr.length % 8 != 0) {
            throw new GeneralSecurityException("Wrapped key size must be a multiple of 8 bytes");
        }
        byte[] bArrInvertW = invertW(bArr);
        boolean z10 = true;
        boolean z11 = false;
        int i11 = 0;
        while (true) {
            if (i11 >= 4) {
                break;
            }
            if (PREFIX[i11] != bArrInvertW[i11]) {
                z10 = false;
            }
            i11++;
        }
        int i12 = 0;
        for (i10 = 4; i10 < 8; i10++) {
            i12 = (i12 << 8) + (bArrInvertW[i10] & 255);
        }
        if (wrappingSize(i12) == bArrInvertW.length) {
            for (int i13 = i12 + 8; i13 < bArrInvertW.length; i13++) {
                if (bArrInvertW[i13] != 0) {
                    z10 = false;
                }
            }
            z11 = z10;
        }
        if (z11) {
            return Arrays.copyOfRange(bArrInvertW, 8, i12 + 8);
        }
        throw new BadPaddingException("Invalid padding");
    }

    @Override // com.google.crypto.tink.KeyWrap
    public byte[] wrap(byte[] bArr) throws GeneralSecurityException {
        if (bArr.length < 16) {
            throw new GeneralSecurityException("Key size of key to wrap too small");
        }
        if (bArr.length > 4096) {
            throw new GeneralSecurityException("Key size of key to wrap too large");
        }
        byte[] bArr2 = new byte[8];
        byte[] bArr3 = PREFIX;
        System.arraycopy(bArr3, 0, bArr2, 0, bArr3.length);
        for (int i10 = 0; i10 < 4; i10++) {
            bArr2[i10 + 4] = (byte) ((bArr.length >> ((3 - i10) * 8)) & 255);
        }
        return computeW(bArr2, bArr);
    }
}
