package j$.util;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class StringJoiner {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f29028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f29029c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String[] f29030d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f29031e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f29032f;

    public StringJoiner(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        Objects.requireNonNull(charSequence2, "The prefix must not be null");
        Objects.requireNonNull(charSequence, "The delimiter must not be null");
        Objects.requireNonNull(charSequence3, "The suffix must not be null");
        this.f29027a = charSequence2.toString();
        this.f29028b = charSequence.toString();
        this.f29029c = charSequence3.toString();
    }

    public static int b(String str, char[] cArr, int i10) {
        int length = str.length();
        str.getChars(0, length, cArr, i10);
        return length;
    }

    public final String toString() {
        String[] strArr = this.f29030d;
        int i10 = this.f29031e;
        String str = this.f29027a;
        int length = str.length();
        String str2 = this.f29029c;
        int length2 = str2.length() + length;
        if (length2 == 0) {
            a();
            return i10 == 0 ? "" : strArr[0];
        }
        char[] cArr = new char[this.f29032f + length2];
        int iB = b(str, cArr, 0);
        if (i10 > 0) {
            int iB2 = b(strArr[0], cArr, iB) + iB;
            for (int i11 = 1; i11 < i10; i11++) {
                int iB3 = b(this.f29028b, cArr, iB2) + iB2;
                iB2 = b(strArr[i11], cArr, iB3) + iB3;
            }
            iB = iB2;
        }
        b(str2, cArr, iB);
        return new String(cArr);
    }

    public StringJoiner add(CharSequence charSequence) {
        String strValueOf = String.valueOf(charSequence);
        String[] strArr = this.f29030d;
        if (strArr == null) {
            this.f29030d = new String[8];
        } else {
            int i10 = this.f29031e;
            if (i10 == strArr.length) {
                this.f29030d = (String[]) Arrays.copyOf(strArr, i10 * 2);
            }
            this.f29032f = this.f29028b.length() + this.f29032f;
        }
        this.f29032f = strValueOf.length() + this.f29032f;
        String[] strArr2 = this.f29030d;
        int i11 = this.f29031e;
        this.f29031e = i11 + 1;
        strArr2[i11] = strValueOf;
        return this;
    }

    public final void a() {
        String[] strArr;
        if (this.f29031e > 1) {
            char[] cArr = new char[this.f29032f];
            int iB = b(this.f29030d[0], cArr, 0);
            int i10 = 1;
            do {
                int iB2 = b(this.f29028b, cArr, iB) + iB;
                iB = b(this.f29030d[i10], cArr, iB2) + iB2;
                strArr = this.f29030d;
                strArr[i10] = null;
                i10++;
            } while (i10 < this.f29031e);
            this.f29031e = 1;
            strArr[0] = new String(cArr);
        }
    }
}
