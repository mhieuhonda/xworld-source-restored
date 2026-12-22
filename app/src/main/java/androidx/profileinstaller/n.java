package androidx.profileinstaller;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public abstract class n {
    public static final int MIN_SUPPORTED_SDK = 24;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f14622a = {48, 49, 53, 0};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f14623b = {48, 49, 48, 0};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f14624c = {48, 48, 57, 0};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f14625d = {48, 48, 53, 0};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f14626e = {48, 48, 49, 0};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f14627f = {48, 48, 49, 0};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final byte[] f14628g = {48, 48, 50, 0};

    public static String a(byte[] bArr) {
        return (Arrays.equals(bArr, f14626e) || Arrays.equals(bArr, f14625d)) ? ":" : "!";
    }
}
