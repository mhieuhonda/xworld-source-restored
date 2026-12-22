package pl.droidsonroids.gif;

/* JADX INFO: loaded from: classes7.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public char f37648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f37649b;

    public c() {
        a();
    }

    public final void a() {
        this.f37648a = (char) 1;
        this.f37649b = false;
    }

    public void setInIsOpaque(boolean z10) {
        this.f37649b = z10;
    }

    public void setInSampleSize(int i10) {
        if (i10 < 1 || i10 > 65535) {
            this.f37648a = (char) 1;
        } else {
            this.f37648a = (char) i10;
        }
    }
}
