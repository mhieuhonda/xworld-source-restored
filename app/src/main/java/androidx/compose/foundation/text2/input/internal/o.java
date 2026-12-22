package androidx.compose.foundation.text2.input.internal;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public char[] f6543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6544c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6545d;

    public o(@NotNull char[] cArr, int i10, int i11) {
        this.f6542a = cArr.length;
        this.f6543b = cArr;
        this.f6544c = i10;
        this.f6545d = i11;
    }

    public static /* synthetic */ void replace$default(o oVar, int i10, int i11, CharSequence charSequence, int i12, int i13, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            i12 = 0;
        }
        int i15 = i12;
        if ((i14 & 16) != 0) {
            i13 = charSequence.length();
        }
        oVar.replace(i10, i11, charSequence, i15, i13);
    }

    public final void a(int i10, int i11) {
        int i12 = this.f6544c;
        if (i10 < i12 && i11 <= i12) {
            int i13 = i12 - i11;
            char[] cArr = this.f6543b;
            kotlin.collections.p.copyInto(cArr, cArr, this.f6545d - i13, i11, i12);
            this.f6544c = i10;
            this.f6545d -= i13;
            return;
        }
        if (i10 < i12 && i11 >= i12) {
            this.f6545d = i11 + b();
            this.f6544c = i10;
            return;
        }
        int iB = i10 + b();
        int iB2 = i11 + b();
        int i14 = this.f6545d;
        char[] cArr2 = this.f6543b;
        kotlin.collections.p.copyInto(cArr2, cArr2, this.f6544c, i14, iB);
        this.f6544c += iB - i14;
        this.f6545d = iB2;
    }

    public final void append(@NotNull StringBuilder sb2) {
        sb2.append(this.f6543b, 0, this.f6544c);
        char[] cArr = this.f6543b;
        int i10 = this.f6545d;
        sb2.append(cArr, i10, this.f6542a - i10);
    }

    public final int b() {
        return this.f6545d - this.f6544c;
    }

    public final void c(int i10) {
        if (i10 <= b()) {
            return;
        }
        int iB = i10 - b();
        int i11 = this.f6542a;
        do {
            i11 *= 2;
        } while (i11 - this.f6542a < iB);
        char[] cArr = new char[i11];
        kotlin.collections.p.copyInto(this.f6543b, cArr, 0, 0, this.f6544c);
        int i12 = this.f6542a;
        int i13 = this.f6545d;
        int i14 = i12 - i13;
        int i15 = i11 - i14;
        kotlin.collections.p.copyInto(this.f6543b, cArr, i15, i13, i14 + i13);
        this.f6543b = cArr;
        this.f6542a = i11;
        this.f6545d = i15;
    }

    public final char get(int i10) {
        int i11 = this.f6544c;
        return i10 < i11 ? this.f6543b[i10] : this.f6543b[(i10 - i11) + this.f6545d];
    }

    public final int length() {
        return this.f6542a - b();
    }

    public final void replace(int i10, int i11, @NotNull CharSequence charSequence, int i12, int i13) {
        int i14 = i13 - i12;
        c(i14 - (i11 - i10));
        a(i10, i11);
        b0.toCharArray(charSequence, this.f6543b, this.f6544c, i12, i13);
        this.f6544c += i14;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) sb2);
        return sb2.toString();
    }
}
