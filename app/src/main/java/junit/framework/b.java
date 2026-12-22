package junit.framework;

/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f29801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f29802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f29803d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f29804e;

    public b(int i10, String str, String str2) {
        this.f29800a = i10;
        this.f29801b = str;
        this.f29802c = str2;
    }

    public final boolean a() {
        return this.f29801b.equals(this.f29802c);
    }

    public final String b(String str) {
        String str2 = "[" + str.substring(this.f29803d, (str.length() - this.f29804e) + 1) + "]";
        if (this.f29803d > 0) {
            str2 = c() + str2;
        }
        if (this.f29804e <= 0) {
            return str2;
        }
        return str2 + d();
    }

    public final String c() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f29803d > this.f29800a ? "..." : "");
        sb2.append(this.f29801b.substring(Math.max(0, this.f29803d - this.f29800a), this.f29803d));
        return sb2.toString();
    }

    public String compact(String str) {
        if (this.f29801b == null || this.f29802c == null || a()) {
            return a.format(str, this.f29801b, this.f29802c);
        }
        e();
        f();
        return a.format(str, b(this.f29801b), b(this.f29802c));
    }

    public final String d() {
        int iMin = Math.min((this.f29801b.length() - this.f29804e) + 1 + this.f29800a, this.f29801b.length());
        StringBuilder sb2 = new StringBuilder();
        String str = this.f29801b;
        sb2.append(str.substring((str.length() - this.f29804e) + 1, iMin));
        sb2.append((this.f29801b.length() - this.f29804e) + 1 < this.f29801b.length() - this.f29800a ? "..." : "");
        return sb2.toString();
    }

    public final void e() {
        this.f29803d = 0;
        int iMin = Math.min(this.f29801b.length(), this.f29802c.length());
        while (true) {
            int i10 = this.f29803d;
            if (i10 >= iMin || this.f29801b.charAt(i10) != this.f29802c.charAt(this.f29803d)) {
                return;
            } else {
                this.f29803d++;
            }
        }
    }

    public final void f() {
        int length = this.f29801b.length() - 1;
        int length2 = this.f29802c.length() - 1;
        while (true) {
            int i10 = this.f29803d;
            if (length2 < i10 || length < i10 || this.f29801b.charAt(length) != this.f29802c.charAt(length2)) {
                break;
            }
            length2--;
            length--;
        }
        this.f29804e = this.f29801b.length() - length;
    }
}
