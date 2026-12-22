package c5;

import android.text.SpannableStringBuilder;
import com.google.common.base.Ascii;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final x f16419d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f16420e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f16421f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f16422g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f16423h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f16424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x f16426c;

    public static class b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final byte[] f16430f = new byte[1792];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final CharSequence f16431a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f16432b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f16433c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f16434d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public char f16435e;

        static {
            for (int i10 = 0; i10 < 1792; i10++) {
                f16430f[i10] = Character.getDirectionality(i10);
            }
        }

        public b(CharSequence charSequence, boolean z10) {
            this.f16431a = charSequence;
            this.f16432b = z10;
            this.f16433c = charSequence.length();
        }

        public static byte c(char c10) {
            return c10 < 1792 ? f16430f[c10] : Character.getDirectionality(c10);
        }

        public byte a() {
            char cCharAt = this.f16431a.charAt(this.f16434d - 1);
            this.f16435e = cCharAt;
            if (Character.isLowSurrogate(cCharAt)) {
                int iCodePointBefore = Character.codePointBefore(this.f16431a, this.f16434d);
                this.f16434d -= Character.charCount(iCodePointBefore);
                return Character.getDirectionality(iCodePointBefore);
            }
            this.f16434d--;
            byte bC = c(this.f16435e);
            if (!this.f16432b) {
                return bC;
            }
            char c10 = this.f16435e;
            return c10 == '>' ? h() : c10 == ';' ? f() : bC;
        }

        public byte b() {
            char cCharAt = this.f16431a.charAt(this.f16434d);
            this.f16435e = cCharAt;
            if (Character.isHighSurrogate(cCharAt)) {
                int iCodePointAt = Character.codePointAt(this.f16431a, this.f16434d);
                this.f16434d += Character.charCount(iCodePointAt);
                return Character.getDirectionality(iCodePointAt);
            }
            this.f16434d++;
            byte bC = c(this.f16435e);
            if (!this.f16432b) {
                return bC;
            }
            char c10 = this.f16435e;
            return c10 == '<' ? i() : c10 == '&' ? g() : bC;
        }

        public int d() {
            this.f16434d = 0;
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            while (this.f16434d < this.f16433c && i10 == 0) {
                byte b10 = b();
                if (b10 != 0) {
                    if (b10 == 1 || b10 == 2) {
                        if (i12 == 0) {
                            return 1;
                        }
                    } else if (b10 != 9) {
                        switch (b10) {
                            case 14:
                            case 15:
                                i12++;
                                i11 = -1;
                                continue;
                            case 16:
                            case 17:
                                i12++;
                                i11 = 1;
                                continue;
                            case 18:
                                i12--;
                                i11 = 0;
                                continue;
                        }
                    }
                } else if (i12 == 0) {
                    return -1;
                }
                i10 = i12;
            }
            if (i10 == 0) {
                return 0;
            }
            if (i11 != 0) {
                return i11;
            }
            while (this.f16434d > 0) {
                switch (a()) {
                    case 14:
                    case 15:
                        if (i10 == i12) {
                            return -1;
                        }
                        break;
                    case 16:
                    case 17:
                        if (i10 == i12) {
                            return 1;
                        }
                        break;
                    case 18:
                        i12++;
                        continue;
                }
                i12--;
            }
            return 0;
        }

        public int e() {
            this.f16434d = this.f16433c;
            int i10 = 0;
            while (true) {
                int i11 = i10;
                while (this.f16434d > 0) {
                    byte bA = a();
                    if (bA == 0) {
                        if (i10 == 0) {
                            return -1;
                        }
                        if (i11 == 0) {
                            break;
                        }
                    } else if (bA == 1 || bA == 2) {
                        if (i10 == 0) {
                            return 1;
                        }
                        if (i11 == 0) {
                            break;
                        }
                    } else if (bA != 9) {
                        switch (bA) {
                            case 14:
                            case 15:
                                if (i11 == i10) {
                                    return -1;
                                }
                                i10--;
                                break;
                            case 16:
                            case 17:
                                if (i11 == i10) {
                                    return 1;
                                }
                                i10--;
                                break;
                            case 18:
                                i10++;
                                break;
                            default:
                                if (i11 != 0) {
                                }
                                break;
                        }
                    } else {
                        continue;
                    }
                }
                return 0;
            }
        }

        public final byte f() {
            char cCharAt;
            int i10 = this.f16434d;
            do {
                int i11 = this.f16434d;
                if (i11 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f16431a;
                int i12 = i11 - 1;
                this.f16434d = i12;
                cCharAt = charSequence.charAt(i12);
                this.f16435e = cCharAt;
                if (cCharAt == '&') {
                    return Ascii.FF;
                }
            } while (cCharAt != ';');
            this.f16434d = i10;
            this.f16435e = ';';
            return Ascii.CR;
        }

        public final byte g() {
            char cCharAt;
            do {
                int i10 = this.f16434d;
                if (i10 >= this.f16433c) {
                    return Ascii.FF;
                }
                CharSequence charSequence = this.f16431a;
                this.f16434d = i10 + 1;
                cCharAt = charSequence.charAt(i10);
                this.f16435e = cCharAt;
            } while (cCharAt != ';');
            return Ascii.FF;
        }

        public final byte h() {
            char cCharAt;
            int i10 = this.f16434d;
            while (true) {
                int i11 = this.f16434d;
                if (i11 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f16431a;
                int i12 = i11 - 1;
                this.f16434d = i12;
                char cCharAt2 = charSequence.charAt(i12);
                this.f16435e = cCharAt2;
                if (cCharAt2 == '<') {
                    return Ascii.FF;
                }
                if (cCharAt2 == '>') {
                    break;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i13 = this.f16434d;
                        if (i13 > 0) {
                            CharSequence charSequence2 = this.f16431a;
                            int i14 = i13 - 1;
                            this.f16434d = i14;
                            cCharAt = charSequence2.charAt(i14);
                            this.f16435e = cCharAt;
                        }
                    } while (cCharAt != cCharAt2);
                }
            }
            this.f16434d = i10;
            this.f16435e = '>';
            return Ascii.CR;
        }

        public final byte i() {
            char cCharAt;
            int i10 = this.f16434d;
            while (true) {
                int i11 = this.f16434d;
                if (i11 >= this.f16433c) {
                    this.f16434d = i10;
                    this.f16435e = '<';
                    return Ascii.CR;
                }
                CharSequence charSequence = this.f16431a;
                this.f16434d = i11 + 1;
                char cCharAt2 = charSequence.charAt(i11);
                this.f16435e = cCharAt2;
                if (cCharAt2 == '>') {
                    return Ascii.FF;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i12 = this.f16434d;
                        if (i12 < this.f16433c) {
                            CharSequence charSequence2 = this.f16431a;
                            this.f16434d = i12 + 1;
                            cCharAt = charSequence2.charAt(i12);
                            this.f16435e = cCharAt;
                        }
                    } while (cCharAt != cCharAt2);
                }
            }
        }
    }

    static {
        x xVar = y.FIRSTSTRONG_LTR;
        f16419d = xVar;
        f16420e = Character.toString((char) 8206);
        f16421f = Character.toString((char) 8207);
        f16422g = new a(false, 2, xVar);
        f16423h = new a(true, 2, xVar);
    }

    public a(boolean z10, int i10, x xVar) {
        this.f16424a = z10;
        this.f16425b = i10;
        this.f16426c = xVar;
    }

    public static int a(CharSequence charSequence) {
        return new b(charSequence, false).d();
    }

    public static int b(CharSequence charSequence) {
        return new b(charSequence, false).e();
    }

    public static boolean c(Locale locale) {
        return z.getLayoutDirectionFromLocale(locale) == 1;
    }

    public static a getInstance() {
        return new C0250a().build();
    }

    public final String d(CharSequence charSequence, x xVar) {
        boolean zIsRtl = xVar.isRtl(charSequence, 0, charSequence.length());
        return (this.f16424a || !(zIsRtl || b(charSequence) == 1)) ? this.f16424a ? (!zIsRtl || b(charSequence) == -1) ? f16421f : "" : "" : f16420e;
    }

    public final String e(CharSequence charSequence, x xVar) {
        boolean zIsRtl = xVar.isRtl(charSequence, 0, charSequence.length());
        return (this.f16424a || !(zIsRtl || a(charSequence) == 1)) ? this.f16424a ? (!zIsRtl || a(charSequence) == -1) ? f16421f : "" : "" : f16420e;
    }

    public boolean getStereoReset() {
        return (this.f16425b & 2) != 0;
    }

    public boolean isRtl(String str) {
        return isRtl((CharSequence) str);
    }

    public boolean isRtlContext() {
        return this.f16424a;
    }

    public String unicodeWrap(String str, x xVar, boolean z10) {
        if (str == null) {
            return null;
        }
        return unicodeWrap((CharSequence) str, xVar, z10).toString();
    }

    /* JADX INFO: renamed from: c5.a$a, reason: collision with other inner class name */
    public static final class C0250a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f16427a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f16428b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public x f16429c;

        public C0250a() {
            b(a.c(Locale.getDefault()));
        }

        public static a a(boolean z10) {
            return z10 ? a.f16423h : a.f16422g;
        }

        public final void b(boolean z10) {
            this.f16427a = z10;
            this.f16429c = a.f16419d;
            this.f16428b = 2;
        }

        public a build() {
            return (this.f16428b == 2 && this.f16429c == a.f16419d) ? a(this.f16427a) : new a(this.f16427a, this.f16428b, this.f16429c);
        }

        public C0250a setTextDirectionHeuristic(x xVar) {
            this.f16429c = xVar;
            return this;
        }

        public C0250a stereoReset(boolean z10) {
            if (z10) {
                this.f16428b |= 2;
                return this;
            }
            this.f16428b &= -3;
            return this;
        }

        public C0250a(boolean z10) {
            b(z10);
        }

        public C0250a(Locale locale) {
            b(a.c(locale));
        }
    }

    public static a getInstance(boolean z10) {
        return new C0250a(z10).build();
    }

    public boolean isRtl(CharSequence charSequence) {
        return this.f16426c.isRtl(charSequence, 0, charSequence.length());
    }

    public CharSequence unicodeWrap(CharSequence charSequence, x xVar, boolean z10) {
        if (charSequence == null) {
            return null;
        }
        boolean zIsRtl = xVar.isRtl(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (getStereoReset() && z10) {
            spannableStringBuilder.append((CharSequence) e(charSequence, zIsRtl ? y.RTL : y.LTR));
        }
        if (zIsRtl != this.f16424a) {
            spannableStringBuilder.append(zIsRtl ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z10) {
            spannableStringBuilder.append((CharSequence) d(charSequence, zIsRtl ? y.RTL : y.LTR));
        }
        return spannableStringBuilder;
    }

    public static a getInstance(Locale locale) {
        return new C0250a(locale).build();
    }

    public String unicodeWrap(String str, x xVar) {
        return unicodeWrap(str, xVar, true);
    }

    public CharSequence unicodeWrap(CharSequence charSequence, x xVar) {
        return unicodeWrap(charSequence, xVar, true);
    }

    public String unicodeWrap(String str, boolean z10) {
        return unicodeWrap(str, this.f16426c, z10);
    }

    public CharSequence unicodeWrap(CharSequence charSequence, boolean z10) {
        return unicodeWrap(charSequence, this.f16426c, z10);
    }

    public String unicodeWrap(String str) {
        return unicodeWrap(str, this.f16426c, true);
    }

    public CharSequence unicodeWrap(CharSequence charSequence) {
        return unicodeWrap(charSequence, this.f16426c, true);
    }
}
