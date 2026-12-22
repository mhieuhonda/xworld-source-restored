package org.junit;

import si.c;

/* JADX INFO: loaded from: classes7.dex */
public class ComparisonFailure extends AssertionError {
    private static final int MAX_CONTEXT_LENGTH = 20;
    private static final long serialVersionUID = 1;
    private String fActual;
    private String fExpected;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f36338a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f36339b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f36340c;

        public class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f36341a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final String f36342b;

            public final String a(String str) {
                return "[" + str.substring(this.f36341a.length(), str.length() - this.f36342b.length()) + "]";
            }

            public String actualDiff() {
                return a(b.this.f36340c);
            }

            public String compactPrefix() {
                if (this.f36341a.length() <= b.this.f36338a) {
                    return this.f36341a;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("...");
                String str = this.f36341a;
                sb2.append(str.substring(str.length() - b.this.f36338a));
                return sb2.toString();
            }

            public String compactSuffix() {
                if (this.f36342b.length() <= b.this.f36338a) {
                    return this.f36342b;
                }
                return this.f36342b.substring(0, b.this.f36338a) + "...";
            }

            public String expectedDiff() {
                return a(b.this.f36339b);
            }

            public a() {
                String strF = b.this.f();
                this.f36341a = strF;
                this.f36342b = b.this.g(strF);
            }
        }

        public b(int i10, String str, String str2) {
            this.f36338a = i10;
            this.f36339b = str;
            this.f36340c = str2;
        }

        public String compact(String str) {
            String str2;
            String str3 = this.f36339b;
            if (str3 == null || (str2 = this.f36340c) == null || str3.equals(str2)) {
                return c.i(str, this.f36339b, this.f36340c);
            }
            a aVar = new a();
            String strCompactPrefix = aVar.compactPrefix();
            String strCompactSuffix = aVar.compactSuffix();
            return c.i(str, strCompactPrefix + aVar.expectedDiff() + strCompactSuffix, strCompactPrefix + aVar.actualDiff() + strCompactSuffix);
        }

        public final String f() {
            int iMin = Math.min(this.f36339b.length(), this.f36340c.length());
            for (int i10 = 0; i10 < iMin; i10++) {
                if (this.f36339b.charAt(i10) != this.f36340c.charAt(i10)) {
                    return this.f36339b.substring(0, i10);
                }
            }
            return this.f36339b.substring(0, iMin);
        }

        public final String g(String str) {
            int iMin = Math.min(this.f36339b.length() - str.length(), this.f36340c.length() - str.length()) - 1;
            int i10 = 0;
            while (i10 <= iMin) {
                if (this.f36339b.charAt((r1.length() - 1) - i10) != this.f36340c.charAt((r2.length() - 1) - i10)) {
                    break;
                }
                i10++;
            }
            String str2 = this.f36339b;
            return str2.substring(str2.length() - i10);
        }
    }

    public ComparisonFailure(String str, String str2, String str3) {
        super(str);
        this.fExpected = str2;
        this.fActual = str3;
    }

    public String getActual() {
        return this.fActual;
    }

    public String getExpected() {
        return this.fExpected;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return new b(20, this.fExpected, this.fActual).compact(super.getMessage());
    }
}
