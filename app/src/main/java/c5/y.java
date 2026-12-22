package c5;

import java.nio.CharBuffer;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public abstract class y {
    public static final x ANYRTL_LTR;
    public static final x FIRSTSTRONG_LTR;
    public static final x FIRSTSTRONG_RTL;
    public static final x LOCALE;
    public static final x LTR = new e(null, false);
    public static final x RTL = new e(null, true);

    public static class a implements c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f16454b = new a(true);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f16455a;

        public a(boolean z10) {
            this.f16455a = z10;
        }

        @Override // c5.y.c
        public int checkRtl(CharSequence charSequence, int i10, int i11) {
            int i12 = i11 + i10;
            boolean z10 = false;
            while (i10 < i12) {
                int iA = y.a(Character.getDirectionality(charSequence.charAt(i10)));
                if (iA != 0) {
                    if (iA != 1) {
                        continue;
                        i10++;
                        z10 = z10;
                    } else if (!this.f16455a) {
                        return 1;
                    }
                } else if (this.f16455a) {
                    return 0;
                }
                z10 = true;
                i10++;
                z10 = z10;
            }
            if (z10) {
                return this.f16455a ? 1 : 0;
            }
            return 2;
        }
    }

    public static class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f16456a = new b();

        @Override // c5.y.c
        public int checkRtl(CharSequence charSequence, int i10, int i11) {
            int i12 = i11 + i10;
            int iB = 2;
            while (i10 < i12 && iB == 2) {
                iB = y.b(Character.getDirectionality(charSequence.charAt(i10)));
                i10++;
            }
            return iB;
        }
    }

    public interface c {
        int checkRtl(CharSequence charSequence, int i10, int i11);
    }

    public static abstract class d implements x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f16457a;

        public d(c cVar) {
            this.f16457a = cVar;
        }

        public final boolean a(CharSequence charSequence, int i10, int i11) {
            int iCheckRtl = this.f16457a.checkRtl(charSequence, i10, i11);
            if (iCheckRtl == 0) {
                return true;
            }
            if (iCheckRtl != 1) {
                return defaultIsRtl();
            }
            return false;
        }

        public abstract boolean defaultIsRtl();

        @Override // c5.x
        public boolean isRtl(char[] cArr, int i10, int i11) {
            return isRtl(CharBuffer.wrap(cArr), i10, i11);
        }

        @Override // c5.x
        public boolean isRtl(CharSequence charSequence, int i10, int i11) {
            if (charSequence == null || i10 < 0 || i11 < 0 || charSequence.length() - i11 < i10) {
                throw new IllegalArgumentException();
            }
            return this.f16457a == null ? defaultIsRtl() : a(charSequence, i10, i11);
        }
    }

    public static class e extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f16458b;

        public e(c cVar, boolean z10) {
            super(cVar);
            this.f16458b = z10;
        }

        @Override // c5.y.d
        public boolean defaultIsRtl() {
            return this.f16458b;
        }
    }

    public static class f extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final f f16459b = new f();

        public f() {
            super(null);
        }

        @Override // c5.y.d
        public boolean defaultIsRtl() {
            return z.getLayoutDirectionFromLocale(Locale.getDefault()) == 1;
        }
    }

    static {
        b bVar = b.f16456a;
        FIRSTSTRONG_LTR = new e(bVar, false);
        FIRSTSTRONG_RTL = new e(bVar, true);
        ANYRTL_LTR = new e(a.f16454b, false);
        LOCALE = f.f16459b;
    }

    public static int a(int i10) {
        if (i10 != 0) {
            return (i10 == 1 || i10 == 2) ? 0 : 2;
        }
        return 1;
    }

    public static int b(int i10) {
        if (i10 != 0) {
            if (i10 == 1 || i10 == 2) {
                return 0;
            }
            switch (i10) {
                case 14:
                case 15:
                    break;
                case 16:
                case 17:
                    return 0;
                default:
                    return 2;
            }
        }
        return 1;
    }
}
