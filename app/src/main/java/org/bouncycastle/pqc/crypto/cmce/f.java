package org.bouncycastle.pqc.crypto.cmce;

/* JADX INFO: loaded from: classes7.dex */
public class f implements org.bouncycastle.crypto.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int[] f35838h;
    public static final f mceliece348864fr3;
    public static final f mceliece348864r3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f35845c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f35846d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f35847e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f35848f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d f35849g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static int[] f35839i = {10, 9, 6, 0};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static int[] f35840j = {7, 2, 1, 0};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static int[] f35841k = {8, 0};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static int[] f35842l = {7, 2, 1, 0};
    public static final f mceliece460896r3 = new f("mceliece460896", 13, 4608, 96, f35839i, false, 192);
    public static final f mceliece460896fr3 = new f("mceliece460896f", 13, 4608, 96, f35839i, true, 192);
    public static final f mceliece6688128r3 = new f("mceliece6688128", 13, 6688, 128, f35840j, false, 256);
    public static final f mceliece6688128fr3 = new f("mceliece6688128f", 13, 6688, 128, f35840j, true, 256);
    public static final f mceliece6960119r3 = new f("mceliece6960119", 13, 6960, 119, f35841k, false, 256);
    public static final f mceliece6960119fr3 = new f("mceliece6960119f", 13, 6960, 119, f35841k, true, 256);
    public static final f mceliece8192128r3 = new f("mceliece8192128", 13, 8192, 128, f35842l, false, 256);
    public static final f mceliece8192128fr3 = new f("mceliece8192128f", 13, 8192, 128, f35842l, true, 256);

    static {
        int[] iArr = {3, 1, 0};
        f35838h = iArr;
        mceliece348864r3 = new f("mceliece348864", 12, 3488, 64, iArr, false, 128);
        mceliece348864fr3 = new f("mceliece348864f", 12, 3488, 64, f35838h, true, 128);
    }

    public f(String str, int i10, int i11, int i12, int[] iArr, boolean z10, int i13) {
        this.f35843a = str;
        this.f35844b = i10;
        this.f35845c = i11;
        this.f35846d = i12;
        this.f35847e = z10;
        this.f35848f = i13;
        this.f35849g = new d(i10, i11, i12, iArr, z10, i13);
    }

    public d a() {
        return this.f35849g;
    }

    public int getM() {
        return this.f35844b;
    }

    public int getMu() {
        return this.f35847e ? 32 : 0;
    }

    public int getN() {
        return this.f35845c;
    }

    public String getName() {
        return this.f35843a;
    }

    public int getNu() {
        return this.f35847e ? 64 : 0;
    }

    public int getSessionKeySize() {
        return this.f35848f;
    }

    public int getT() {
        return this.f35846d;
    }
}
