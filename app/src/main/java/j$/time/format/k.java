package j$.time.format;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f28825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f28826b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final char f28827c;

    @Override // j$.time.format.e
    public final int f(u uVar, CharSequence charSequence, int i10) {
        boolean z10 = uVar.f28858c;
        if (i10 > charSequence.length()) {
            throw new IndexOutOfBoundsException();
        }
        if (i10 == charSequence.length()) {
            return ~i10;
        }
        int length = this.f28826b + i10;
        if (length > charSequence.length()) {
            if (z10) {
                return ~i10;
            }
            length = charSequence.length();
        }
        int i11 = i10;
        while (i11 < length && uVar.a(charSequence.charAt(i11), this.f28827c)) {
            i11++;
        }
        int iF = this.f28825a.f(uVar, charSequence.subSequence(0, length), i11);
        return (iF == length || !z10) ? iF : ~(i10 + i11);
    }

    public k(e eVar, int i10, char c10) {
        this.f28825a = eVar;
        this.f28826b = i10;
        this.f28827c = c10;
    }

    @Override // j$.time.format.e
    public final boolean e(w wVar, StringBuilder sb2) {
        int length = sb2.length();
        if (!this.f28825a.e(wVar, sb2)) {
            return false;
        }
        int length2 = sb2.length() - length;
        int i10 = this.f28826b;
        if (length2 <= i10) {
            for (int i11 = 0; i11 < i10 - length2; i11++) {
                sb2.insert(length, this.f28827c);
            }
            return true;
        }
        throw new j$.time.b("Cannot print as output of " + length2 + " characters exceeds pad width of " + i10);
    }

    public final String toString() {
        String str;
        char c10 = this.f28827c;
        if (c10 == ' ') {
            str = ")";
        } else {
            str = ",'" + c10 + "')";
        }
        return "Pad(" + this.f28825a + "," + this.f28826b + str;
    }
}
