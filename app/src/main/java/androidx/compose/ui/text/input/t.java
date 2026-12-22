package androidx.compose.ui.text.input;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public char[] f10574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10576d;

    public t(@NotNull char[] cArr, int i10, int i11) {
        this.f10573a = cArr.length;
        this.f10574b = cArr;
        this.f10575c = i10;
        this.f10576d = i11;
    }

    public final void a(int i10, int i11) {
        int i12 = this.f10575c;
        if (i10 < i12 && i11 <= i12) {
            int i13 = i12 - i11;
            char[] cArr = this.f10574b;
            kotlin.collections.p.copyInto(cArr, cArr, this.f10576d - i13, i11, i12);
            this.f10575c = i10;
            this.f10576d -= i13;
            return;
        }
        if (i10 < i12 && i11 >= i12) {
            this.f10576d = i11 + b();
            this.f10575c = i10;
            return;
        }
        int iB = i10 + b();
        int iB2 = i11 + b();
        int i14 = this.f10576d;
        char[] cArr2 = this.f10574b;
        kotlin.collections.p.copyInto(cArr2, cArr2, this.f10575c, i14, iB);
        this.f10575c += iB - i14;
        this.f10576d = iB2;
    }

    public final void append(@NotNull StringBuilder sb2) {
        sb2.append(this.f10574b, 0, this.f10575c);
        char[] cArr = this.f10574b;
        int i10 = this.f10576d;
        sb2.append(cArr, i10, this.f10573a - i10);
    }

    public final int b() {
        return this.f10576d - this.f10575c;
    }

    public final void c(int i10) {
        if (i10 <= b()) {
            return;
        }
        int iB = i10 - b();
        int i11 = this.f10573a;
        do {
            i11 *= 2;
        } while (i11 - this.f10573a < iB);
        char[] cArr = new char[i11];
        kotlin.collections.p.copyInto(this.f10574b, cArr, 0, 0, this.f10575c);
        int i12 = this.f10573a;
        int i13 = this.f10576d;
        int i14 = i12 - i13;
        int i15 = i11 - i14;
        kotlin.collections.p.copyInto(this.f10574b, cArr, i15, i13, i14 + i13);
        this.f10574b = cArr;
        this.f10573a = i11;
        this.f10576d = i15;
    }

    public final char get(int i10) {
        int i11 = this.f10575c;
        return i10 < i11 ? this.f10574b[i10] : this.f10574b[(i10 - i11) + this.f10576d];
    }

    public final int length() {
        return this.f10573a - b();
    }

    public final void replace(int i10, int i11, @NotNull String str) {
        c(str.length() - (i11 - i10));
        a(i10, i11);
        u.a(str, this.f10574b, this.f10575c);
        this.f10575c += str.length();
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) sb2);
        return sb2.toString();
    }
}
