package qh;

import androidx.core.view.a1;

/* JADX INFO: loaded from: classes7.dex */
public class f implements org.bouncycastle.crypto.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f43541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f43542b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f43543c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f43544d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f43545e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f43546f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f43547g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f43548h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f43549i;
    public static final f sntrup653 = new f("sntrup653", 653, 4621, 288, 994, 865, 994, 1518, 32);
    public static final f sntrup761 = new f("sntrup761", 761, 4591, 286, 1158, a1.TYPE_CROSSHAIR, 1158, 1763, 32);
    public static final f sntrup857 = new f("sntrup857", 857, 5167, 322, 1322, 1152, 1322, 1999, 32);
    public static final f sntrup953 = new f("sntrup953", 953, 6343, 396, 1505, 1317, 1505, 2254, 32);
    public static final f sntrup1013 = new f("sntrup1013", 1013, 7177, 448, 1623, 1423, 1623, 2417, 32);
    public static final f sntrup1277 = new f("sntrup1277", 1277, 7879, 492, 2067, 1815, 2067, 3059, 32);

    public f(String str, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        this.f43541a = str;
        this.f43542b = i10;
        this.f43543c = i11;
        this.f43544d = i12;
        this.f43545e = i13;
        this.f43546f = i14;
        this.f43547g = i15;
        this.f43548h = i16;
        this.f43549i = i17;
    }

    public String getName() {
        return this.f43541a;
    }

    public int getP() {
        return this.f43542b;
    }

    public int getPrivateKeyBytes() {
        return this.f43548h;
    }

    public int getPublicKeyBytes() {
        return this.f43547g;
    }

    public int getQ() {
        return this.f43543c;
    }

    public int getRoundedPolynomialBytes() {
        return this.f43546f;
    }

    public int getRqPolynomialBytes() {
        return this.f43545e;
    }

    public int getSessionKeySize() {
        return this.f43549i * 8;
    }

    public int getW() {
        return this.f43544d;
    }
}
