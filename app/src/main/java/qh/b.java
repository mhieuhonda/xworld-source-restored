package qh;

import androidx.core.view.a1;
import com.google.api.client.http.HttpStatusCodes;
import pro.xworld.app.webview.webcreator.webindicator.WebIndicator;

/* JADX INFO: loaded from: classes7.dex */
public class b implements org.bouncycastle.crypto.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f43521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f43522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f43523c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f43524d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f43525e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f43526f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f43527g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f43528h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f43529i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f43530j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f43531k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f43532l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f43533m;
    public static final b ntrulpr653 = new b("ntrulpr653", 653, 4621, 252, 289, 2175, 113, 2031, 290, 865, 897, 1125, 32);
    public static final b ntrulpr761 = new b("ntrulpr761", 761, 4591, 250, 292, 2156, 114, 2007, 287, a1.TYPE_CROSSHAIR, 1039, 1294, 32);
    public static final b ntrulpr857 = new b("ntrulpr857", 857, 5167, 281, 329, 2433, 101, 2265, 324, 1152, 1184, 1463, 32);
    public static final b ntrulpr953 = new b("ntrulpr953", 953, 6343, 345, HttpStatusCodes.STATUS_CODE_NOT_FOUND, 2997, 82, 2798, 400, 1317, 1349, 1652, 32);
    public static final b ntrulpr1013 = new b("ntrulpr1013", 1013, 7177, 392, WebIndicator.MAX_DECELERATE_SPEED_DURATION, 3367, 73, 3143, 449, 1423, 1455, 1773, 32);
    public static final b ntrulpr1277 = new b("ntrulpr1277", 1277, 7879, 429, 502, 3724, 66, 3469, 496, 1815, 1847, 2231, 32);

    public b(String str, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21) {
        this.f43521a = str;
        this.f43522b = i10;
        this.f43523c = i11;
        this.f43524d = i12;
        this.f43525e = i13;
        this.f43526f = i14;
        this.f43527g = i15;
        this.f43528h = i16;
        this.f43529i = i17;
        this.f43530j = i18;
        this.f43531k = i19;
        this.f43532l = i20;
        this.f43533m = i21;
    }

    public int getDelta() {
        return this.f43525e;
    }

    public String getName() {
        return this.f43521a;
    }

    public int getP() {
        return this.f43522b;
    }

    public int getPrivateKeyBytes() {
        return this.f43532l;
    }

    public int getPublicKeyBytes() {
        return this.f43531k;
    }

    public int getQ() {
        return this.f43523c;
    }

    public int getRoundedPolynomialBytes() {
        return this.f43530j;
    }

    public int getSessionKeySize() {
        return this.f43533m * 8;
    }

    public int getTau0() {
        return this.f43526f;
    }

    public int getTau1() {
        return this.f43527g;
    }

    public int getTau2() {
        return this.f43528h;
    }

    public int getTau3() {
        return this.f43529i;
    }

    public int getW() {
        return this.f43524d;
    }
}
