package org.bouncycastle.pqc.crypto.saber;

/* JADX INFO: loaded from: classes7.dex */
public class d implements org.bouncycastle.crypto.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f36084c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f36085d;
    public static final d lightsaberkem128r3 = new d("lightsaberkem128r3", 2, 128, false, false);
    public static final d saberkem128r3 = new d("saberkem128r3", 3, 128, false, false);
    public static final d firesaberkem128r3 = new d("firesaberkem128r3", 4, 128, false, false);
    public static final d lightsaberkem192r3 = new d("lightsaberkem192r3", 2, 192, false, false);
    public static final d saberkem192r3 = new d("saberkem192r3", 3, 192, false, false);
    public static final d firesaberkem192r3 = new d("firesaberkem192r3", 4, 192, false, false);
    public static final d lightsaberkem256r3 = new d("lightsaberkem256r3", 2, 256, false, false);
    public static final d saberkem256r3 = new d("saberkem256r3", 3, 256, false, false);
    public static final d firesaberkem256r3 = new d("firesaberkem256r3", 4, 256, false, false);
    public static final d lightsaberkem90sr3 = new d("lightsaberkem90sr3", 2, 256, true, false);
    public static final d saberkem90sr3 = new d("saberkem90sr3", 3, 256, true, false);
    public static final d firesaberkem90sr3 = new d("firesaberkem90sr3", 4, 256, true, false);
    public static final d ulightsaberkemr3 = new d("ulightsaberkemr3", 2, 256, false, true);
    public static final d usaberkemr3 = new d("usaberkemr3", 3, 256, false, true);
    public static final d ufiresaberkemr3 = new d("ufiresaberkemr3", 4, 256, false, true);
    public static final d ulightsaberkem90sr3 = new d("ulightsaberkem90sr3", 2, 256, true, true);
    public static final d usaberkem90sr3 = new d("usaberkem90sr3", 3, 256, true, true);
    public static final d ufiresaberkem90sr3 = new d("ufiresaberkem90sr3", 4, 256, true, true);

    public d(String str, int i10, int i11, boolean z10, boolean z11) {
        this.f36082a = str;
        this.f36083b = i10;
        this.f36084c = i11;
        this.f36085d = new b(i10, i11, z10, z11);
    }

    public b getEngine() {
        return this.f36085d;
    }

    public int getL() {
        return this.f36083b;
    }

    public String getName() {
        return this.f36082a;
    }

    public int getSessionKeySize() {
        return this.f36084c;
    }
}
