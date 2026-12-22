package org.bouncycastle.pqc.crypto.rainbow;

import org.bouncycastle.crypto.digests.i;
import org.bouncycastle.crypto.digests.k;
import org.bouncycastle.crypto.o;

/* JADX INFO: loaded from: classes7.dex */
public class e implements org.bouncycastle.crypto.f {
    public static final e rainbowIIIcircumzenithal;
    public static final e rainbowIIIclassic;
    public static final e rainbowIIIcompressed;
    public static final e rainbowVcircumzenithal;
    public static final e rainbowVclassic;
    public static final e rainbowVcompressed;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36024b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f36025c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f36026d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f36027e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f36028f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final o f36029g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Version f36030h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f36031i;

    static {
        Version version = Version.CLASSIC;
        rainbowIIIclassic = new e("rainbow-III-classic", 3, version);
        Version version2 = Version.CIRCUMZENITHAL;
        rainbowIIIcircumzenithal = new e("rainbow-III-circumzenithal", 3, version2);
        Version version3 = Version.COMPRESSED;
        rainbowIIIcompressed = new e("rainbow-III-compressed", 3, version3);
        rainbowVclassic = new e("rainbow-V-classic", 5, version);
        rainbowVcircumzenithal = new e("rainbow-V-circumzenithal", 5, version2);
        rainbowVcompressed = new e("rainbow-V-compressed", 5, version3);
    }

    public e(String str, int i10, Version version) {
        o iVar;
        this.f36031i = str;
        if (i10 == 3) {
            this.f36023a = 68;
            this.f36025c = 32;
            this.f36026d = 48;
            iVar = new i();
        } else {
            if (i10 != 5) {
                throw new IllegalArgumentException("No valid version. Please choose one of the following: 3, 5");
            }
            this.f36023a = 96;
            this.f36025c = 36;
            this.f36026d = 64;
            iVar = new k();
        }
        this.f36029g = iVar;
        int i11 = this.f36023a;
        int i12 = this.f36025c;
        this.f36024b = i11 + i12;
        int i13 = this.f36026d;
        this.f36027e = i11 + i12 + i13;
        this.f36028f = i12 + i13;
        this.f36030h = version;
    }

    public o a() {
        return this.f36029g;
    }

    public int b() {
        return 32;
    }

    public int c() {
        return 32;
    }

    public int d() {
        return this.f36028f;
    }

    public int e() {
        return this.f36027e;
    }

    public int f() {
        return this.f36025c;
    }

    public int g() {
        return this.f36026d;
    }

    public String getName() {
        return this.f36031i;
    }

    public int h() {
        return this.f36023a;
    }

    public Version i() {
        return this.f36030h;
    }
}
