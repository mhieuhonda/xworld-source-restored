package io.adjoe.foundation;

import android.util.Base64;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: renamed from: io.adjoe.foundation.w0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1147w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1108c0 f27112a;

    public C1147w0(InterfaceC1108c0 keyProvider) {
        Intrinsics.checkNotNullParameter(keyProvider, "keyProvider");
        this.f27112a = keyProvider;
    }

    public final String a(String encoded) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(encoded, "encoded");
        SecretKey secretKeyA = this.f27112a.a();
        byte[] bArrDecode = Base64.decode(encoded, 2);
        if (bArrDecode.length <= 12) {
            throw new IllegalArgumentException("");
        }
        Intrinsics.checkNotNull(bArrDecode);
        byte[] bArrCopyOfRange = kotlin.collections.p.copyOfRange(bArrDecode, 0, 12);
        byte[] bArrCopyOfRange2 = kotlin.collections.p.copyOfRange(bArrDecode, 12, bArrDecode.length);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(2, secretKeyA, new GCMParameterSpec(128, bArrCopyOfRange));
        byte[] bArrDoFinal = cipher.doFinal(bArrCopyOfRange2);
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
        return new String(bArrDoFinal, Charsets.UTF_8);
    }

    public final String b(String plaintext) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        Intrinsics.checkNotNullParameter(plaintext, "plaintext");
        SecretKey secretKeyA = this.f27112a.a();
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, secretKeyA);
        byte[] iv = cipher.getIV();
        byte[] bytes = plaintext.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDoFinal = cipher.doFinal(bytes);
        byte[] bArr = new byte[iv.length + bArrDoFinal.length];
        System.arraycopy(iv, 0, bArr, 0, iv.length);
        System.arraycopy(bArrDoFinal, 0, bArr, iv.length, bArrDoFinal.length);
        String strEncodeToString = Base64.encodeToString(bArr, 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }
}
