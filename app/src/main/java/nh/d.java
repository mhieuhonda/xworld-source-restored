package nh;

import kotlin.jvm.internal.ShortCompanionObject;
import nh.c;
import org.bouncycastle.crypto.c0;
import org.bouncycastle.crypto.digests.m;

/* JADX INFO: loaded from: classes7.dex */
public class d implements org.bouncycastle.crypto.f {
    public static final d frodokem1344aes;
    public static final d frodokem1344shake;
    public static final d frodokem640aes;
    public static final d frodokem640shake;
    public static final d frodokem976aes;
    public static final d frodokem976shake;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final short[] f33947g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final short[] f33948h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final short[] f33949i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f33952c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f33953d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f33954e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f33955f;

    static {
        short[] sArr = {4643, 13363, 20579, 25843, 29227, 31145, 32103, 32525, 32689, 32745, 32762, 32766, ShortCompanionObject.MAX_VALUE};
        f33947g = sArr;
        short[] sArr2 = {5638, 15915, 23689, 28571, 31116, 32217, 32613, 32731, 32760, 32766, ShortCompanionObject.MAX_VALUE};
        f33948h = sArr2;
        short[] sArr3 = {9142, 23462, 30338, 32361, 32725, 32765, ShortCompanionObject.MAX_VALUE};
        f33949i = sArr3;
        frodokem640aes = new d("frodokem640aes", 640, 15, 2, sArr, new m(128), new c.a(640, 32768));
        frodokem640shake = new d("frodokem640shake", 640, 15, 2, sArr, new m(128), new c.b(640, 32768));
        frodokem976aes = new d("frodokem976aes", 976, 16, 3, sArr2, new m(256), new c.a(976, 65536));
        frodokem976shake = new d("frodokem976shake", 976, 16, 3, sArr2, new m(256), new c.b(976, 65536));
        frodokem1344aes = new d("frodokem1344aes", 1344, 16, 4, sArr3, new m(256), new c.a(1344, 65536));
        frodokem1344shake = new d("frodokem1344shake", 1344, 16, 4, sArr3, new m(256), new c.b(1344, 65536));
    }

    public d(String str, int i10, int i11, int i12, short[] sArr, c0 c0Var, c cVar) {
        this.f33950a = str;
        this.f33951b = i10;
        this.f33952c = i11;
        this.f33953d = i12;
        this.f33954e = i12 * 64;
        this.f33955f = new a(i10, i11, i12, sArr, c0Var, cVar);
    }

    public String getName() {
        return this.f33950a;
    }

    public int getSessionKeySize() {
        return this.f33954e;
    }
}
