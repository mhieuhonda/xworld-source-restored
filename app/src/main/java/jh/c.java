package jh;

/* JADX INFO: loaded from: classes7.dex */
public class c implements org.bouncycastle.crypto.f {
    public static final c bike128 = new c("bike128", 12323, 142, 134, 256, 5, 3, 128);
    public static final c bike192 = new c("bike192", 24659, 206, 199, 256, 5, 3, 192);
    public static final c bike256 = new c("bike256", 40973, 274, 264, 256, 5, 3, 256);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f29715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f29716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f29717c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f29718d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f29719e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f29720f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f29721g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f29722h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a f29723i;

    public c(String str, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        this.f29715a = str;
        this.f29716b = i10;
        this.f29717c = i11;
        this.f29718d = i12;
        this.f29719e = i13;
        this.f29720f = i14;
        this.f29721g = i15;
        this.f29722h = i16;
        this.f29723i = new a(i10, i11, i12, i13, i14, i15);
    }

    public int getL() {
        return this.f29719e;
    }

    public int getLByte() {
        return this.f29719e / 8;
    }

    public String getName() {
        return this.f29715a;
    }

    public int getNbIter() {
        return this.f29720f;
    }

    public int getR() {
        return this.f29716b;
    }

    public int getRByte() {
        return (this.f29716b + 7) / 8;
    }

    public int getSessionKeySize() {
        return this.f29722h;
    }

    public int getT() {
        return this.f29718d;
    }

    public int getTau() {
        return this.f29721g;
    }

    public int getW() {
        return this.f29717c;
    }
}
