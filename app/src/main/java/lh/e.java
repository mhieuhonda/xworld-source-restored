package lh;

/* JADX INFO: loaded from: classes7.dex */
public class e implements org.bouncycastle.crypto.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f32960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f32962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f32963d;
    public static final e kyber512 = new e("kyber512", 2, 256, false);
    public static final e kyber768 = new e("kyber768", 3, 256, false);
    public static final e kyber1024 = new e("kyber1024", 4, 256, false);

    public e(String str, int i10, int i11, boolean z10) {
        this.f32960a = str;
        this.f32961b = i10;
        this.f32962c = i11;
        this.f32963d = z10;
    }

    public b a() {
        return new b(this.f32961b, this.f32963d);
    }

    public String getName() {
        return this.f32960a;
    }

    public int getSessionKeySize() {
        return this.f32962c;
    }
}
