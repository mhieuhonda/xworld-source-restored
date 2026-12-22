package ae;

/* JADX INFO: loaded from: classes7.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f317b;

    public h(int i10, int i11) {
        this.f316a = i10;
        this.f317b = i11;
    }

    public static NumberFormatException a(String str) {
        throw new NumberFormatException("Invalid Size: \"" + str + "\"");
    }

    public static h parseSize(String str) throws NumberFormatException {
        int iIndexOf = str.indexOf(42);
        if (iIndexOf < 0) {
            iIndexOf = str.indexOf(120);
        }
        if (iIndexOf < 0) {
            throw a(str);
        }
        try {
            return new h(Integer.parseInt(str.substring(0, iIndexOf)), Integer.parseInt(str.substring(iIndexOf + 1)));
        } catch (NumberFormatException unused) {
            throw a(str);
        }
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (this.f316a == hVar.f316a && this.f317b == hVar.f317b) {
                return true;
            }
        }
        return false;
    }

    public int getHeight() {
        return this.f317b;
    }

    public int getWidth() {
        return this.f316a;
    }

    public int hashCode() {
        int i10 = this.f317b;
        int i11 = this.f316a;
        return i10 ^ ((i11 >>> 16) | (i11 << 16));
    }

    public boolean isEmpty() {
        return this.f316a == 0 || this.f317b == 0;
    }

    public void set(int i10, int i11) {
        this.f316a = i10;
        this.f317b = i11;
    }

    public String toString() {
        return this.f316a + "x" + this.f317b;
    }

    public h() {
    }
}
