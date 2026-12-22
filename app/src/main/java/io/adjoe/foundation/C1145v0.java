package io.adjoe.foundation;

import android.util.Base64;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: renamed from: io.adjoe.foundation.v0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1145v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f27109a;

    public C1145v0(byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter("RSA-OAEP-256+AES-256-GCM", "algorithm");
        this.f27109a = data;
    }

    public final String a() {
        if (Intrinsics.areEqual("RSA-OAEP-256+AES-256-GCM", "unencrypted")) {
            return new String(this.f27109a, Charsets.UTF_8);
        }
        String strEncodeToString = Base64.encodeToString(this.f27109a, 2);
        Intrinsics.checkNotNull(strEncodeToString);
        return strEncodeToString;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1145v0) && Intrinsics.areEqual(this.f27109a, ((C1145v0) obj).f27109a) && Intrinsics.areEqual("RSA-OAEP-256+AES-256-GCM", "RSA-OAEP-256+AES-256-GCM");
    }

    public final int hashCode() {
        return (Arrays.hashCode(this.f27109a) * 31) + 1191417822;
    }

    public final String toString() {
        return "LogEncryptionResult(data=" + Arrays.toString(this.f27109a) + ", algorithm=RSA-OAEP-256+AES-256-GCM)";
    }
}
