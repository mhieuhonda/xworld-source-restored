package com.tapjoy.internal;

import com.tapjoy.internal.z0;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class a1 extends z0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final z0.a f22315q = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Reader f22317c;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public e1 f22325k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f22326l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f22327m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f22328n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f22329o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f22330p;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v1 f22316b = new v1();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f22318d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final char[] f22319e = new char[1024];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f22320f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f22321g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f22322h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f22323i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List<c1> f22324j = new ArrayList();

    public static class a extends z0.a {
        @Override // com.tapjoy.internal.z0.a
        public z0 a(String str) {
            return new a1(new StringReader(str));
        }
    }

    public a1(Reader reader) {
        a(c1.EMPTY_DOCUMENT);
        this.f22330p = false;
        if (reader == null) {
            throw new NullPointerException("in == null");
        }
        this.f22317c = reader;
    }

    public final void A() {
        char c10;
        do {
            if (this.f22320f >= this.f22321g && !a(1)) {
                return;
            }
            char[] cArr = this.f22319e;
            int i10 = this.f22320f;
            this.f22320f = i10 + 1;
            c10 = cArr[i10];
            if (c10 == '\r') {
                return;
            }
        } while (c10 != '\n');
    }

    public void B() throws IOException {
        y();
        e1 e1Var = this.f22325k;
        if (e1Var == e1.END_ARRAY || e1Var == e1.END_OBJECT) {
            StringBuilder sbA = w1.a("Expected a value but was ");
            sbA.append(this.f22325k);
            throw new IllegalStateException(sbA.toString());
        }
        this.f22330p = true;
        int i10 = 0;
        do {
            try {
                e1 e1VarI = i();
                if (e1VarI == e1.BEGIN_ARRAY || e1VarI == e1.BEGIN_OBJECT) {
                    i10++;
                } else if (e1VarI == e1.END_ARRAY || e1VarI == e1.END_OBJECT) {
                    i10--;
                }
            } finally {
                this.f22330p = false;
            }
        } while (i10 != 0);
    }

    public final void a(e1 e1Var) throws IOException {
        y();
        if (this.f22325k == e1Var) {
            i();
            return;
        }
        throw new IllegalStateException("Expected " + e1Var + " but was " + y());
    }

    public final void b(c1 c1Var) {
        this.f22324j.set(r0.size() - 1, c1Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x004e, code lost:
    
        l();
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0066, code lost:
    
        r0 = r2;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:31:0x0048. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String c(boolean r7) throws com.tapjoy.internal.g1 {
        /*
            r6 = this;
            r0 = -1
            r6.f22328n = r0
            r0 = 0
            r6.f22329o = r0
            r1 = 0
            r2 = r0
            r3 = r1
        L9:
            int r4 = r6.f22320f
            int r4 = r4 + r2
            int r5 = r6.f22321g
            if (r4 >= r5) goto L52
            char[] r5 = r6.f22319e
            char r4 = r5[r4]
            r5 = 9
            if (r4 == r5) goto L66
            r5 = 10
            if (r4 == r5) goto L66
            r5 = 12
            if (r4 == r5) goto L66
            r5 = 13
            if (r4 == r5) goto L66
            r5 = 32
            if (r4 == r5) goto L66
            r5 = 35
            if (r4 == r5) goto L4e
            r5 = 44
            if (r4 == r5) goto L66
            r5 = 47
            if (r4 == r5) goto L4e
            r5 = 61
            if (r4 == r5) goto L4e
            r5 = 123(0x7b, float:1.72E-43)
            if (r4 == r5) goto L66
            r5 = 125(0x7d, float:1.75E-43)
            if (r4 == r5) goto L66
            r5 = 58
            if (r4 == r5) goto L66
            r5 = 59
            if (r4 == r5) goto L4e
            switch(r4) {
                case 91: goto L66;
                case 92: goto L4e;
                case 93: goto L66;
                default: goto L4b;
            }
        L4b:
            int r2 = r2 + 1
            goto L9
        L4e:
            r6.l()
            goto L66
        L52:
            char[] r4 = r6.f22319e
            int r4 = r4.length
            if (r2 >= r4) goto L68
            int r4 = r2 + 1
            boolean r4 = r6.a(r4)
            if (r4 == 0) goto L60
            goto L9
        L60:
            char[] r4 = r6.f22319e
            int r5 = r6.f22321g
            r4[r5] = r0
        L66:
            r0 = r2
            goto L87
        L68:
            if (r3 != 0) goto L6f
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
        L6f:
            char[] r4 = r6.f22319e
            int r5 = r6.f22320f
            r3.append(r4, r5, r2)
            int r4 = r6.f22329o
            int r4 = r4 + r2
            r6.f22329o = r4
            int r4 = r6.f22320f
            int r4 = r4 + r2
            r6.f22320f = r4
            r2 = 1
            boolean r2 = r6.a(r2)
            if (r2 != 0) goto Lba
        L87:
            if (r7 == 0) goto L90
            if (r3 != 0) goto L90
            int r7 = r6.f22320f
            r6.f22328n = r7
            goto Laf
        L90:
            boolean r7 = r6.f22330p
            if (r7 == 0) goto L97
            java.lang.String r1 = "skipped!"
            goto Laf
        L97:
            if (r3 != 0) goto La4
            com.tapjoy.internal.v1 r7 = r6.f22316b
            char[] r1 = r6.f22319e
            int r2 = r6.f22320f
            java.lang.String r1 = r7.a(r1, r2, r0)
            goto Laf
        La4:
            char[] r7 = r6.f22319e
            int r1 = r6.f22320f
            r3.append(r7, r1, r0)
            java.lang.String r1 = r3.toString()
        Laf:
            int r7 = r6.f22329o
            int r7 = r7 + r0
            r6.f22329o = r7
            int r7 = r6.f22320f
            int r7 = r7 + r0
            r6.f22320f = r7
            return r1
        Lba:
            r2 = r0
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tapjoy.internal.a1.c(boolean):java.lang.String");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f22327m = null;
        this.f22325k = null;
        this.f22324j.clear();
        this.f22324j.add(c1.CLOSED);
        this.f22317c.close();
    }

    public final e1 i() throws IOException {
        y();
        e1 e1Var = this.f22325k;
        this.f22325k = null;
        this.f22327m = null;
        this.f22326l = null;
        return e1Var;
    }

    public void j() throws IOException {
        a(e1.BEGIN_ARRAY);
    }

    public void k() throws IOException {
        a(e1.BEGIN_OBJECT);
    }

    public final void l() throws g1 {
        if (this.f22318d) {
            return;
        }
        c("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    public void m() throws IOException {
        a(e1.END_ARRAY);
    }

    public void n() throws IOException {
        a(e1.END_OBJECT);
    }

    public boolean o() throws IOException {
        y();
        e1 e1Var = this.f22325k;
        return (e1Var == e1.END_OBJECT || e1Var == e1.END_ARRAY) ? false : true;
    }

    public boolean p() throws IOException {
        y();
        if (this.f22325k == e1.BOOLEAN) {
            boolean z10 = this.f22327m == "true";
            i();
            return z10;
        }
        StringBuilder sbA = w1.a("Expected a boolean but was ");
        sbA.append(this.f22325k);
        throw new IllegalStateException(sbA.toString());
    }

    public double q() throws IOException {
        y();
        e1 e1Var = this.f22325k;
        if (e1Var == e1.STRING || e1Var == e1.NUMBER) {
            double d10 = Double.parseDouble(this.f22327m);
            i();
            return d10;
        }
        StringBuilder sbA = w1.a("Expected a double but was ");
        sbA.append(this.f22325k);
        throw new IllegalStateException(sbA.toString());
    }

    public int r() throws IOException {
        int i10;
        y();
        e1 e1Var = this.f22325k;
        if (e1Var != e1.STRING && e1Var != e1.NUMBER) {
            StringBuilder sbA = w1.a("Expected an int but was ");
            sbA.append(this.f22325k);
            throw new IllegalStateException(sbA.toString());
        }
        try {
            i10 = Integer.parseInt(this.f22327m);
        } catch (NumberFormatException unused) {
            double d10 = Double.parseDouble(this.f22327m);
            int i11 = (int) d10;
            if (i11 != d10) {
                throw new NumberFormatException(this.f22327m);
            }
            i10 = i11;
        }
        i();
        return i10;
    }

    public long s() throws IOException {
        long j10;
        y();
        e1 e1Var = this.f22325k;
        if (e1Var != e1.STRING && e1Var != e1.NUMBER) {
            StringBuilder sbA = w1.a("Expected a long but was ");
            sbA.append(this.f22325k);
            throw new IllegalStateException(sbA.toString());
        }
        try {
            j10 = Long.parseLong(this.f22327m);
        } catch (NumberFormatException unused) {
            double d10 = Double.parseDouble(this.f22327m);
            long j11 = (long) d10;
            if (j11 != d10) {
                throw new NumberFormatException(this.f22327m);
            }
            j10 = j11;
        }
        i();
        return j10;
    }

    public String t() throws IOException {
        y();
        if (this.f22325k == e1.NAME) {
            String str = this.f22326l;
            i();
            return str;
        }
        StringBuilder sbA = w1.a("Expected a name but was ");
        sbA.append(y());
        throw new IllegalStateException(sbA.toString());
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(a1.class.getSimpleName());
        sb2.append(" near ");
        StringBuilder sb3 = new StringBuilder();
        int iMin = Math.min(this.f22320f, 20);
        sb3.append(this.f22319e, this.f22320f - iMin, iMin);
        sb3.append(this.f22319e, this.f22320f, Math.min(this.f22321g - this.f22320f, 20));
        sb2.append((Object) sb3);
        return sb2.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0053, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int u() throws com.tapjoy.internal.g1, java.io.EOFException {
        /*
            r6 = this;
        L0:
            int r0 = r6.f22320f
            int r1 = r6.f22321g
            r2 = 1
            if (r0 < r1) goto L16
            boolean r0 = r6.a(r2)
            if (r0 == 0) goto Le
            goto L16
        Le:
            java.io.EOFException r0 = new java.io.EOFException
            java.lang.String r1 = "End of input"
            r0.<init>(r1)
            throw r0
        L16:
            char[] r0 = r6.f22319e
            int r1 = r6.f22320f
            int r3 = r1 + 1
            r6.f22320f = r3
            char r0 = r0[r1]
            r1 = 9
            if (r0 == r1) goto L0
            r1 = 10
            if (r0 == r1) goto L0
            r1 = 13
            if (r0 == r1) goto L0
            r1 = 32
            if (r0 == r1) goto L0
            r1 = 35
            if (r0 == r1) goto L98
            r1 = 47
            if (r0 == r1) goto L39
            goto L53
        L39:
            int r4 = r6.f22321g
            if (r3 != r4) goto L44
            boolean r3 = r6.a(r2)
            if (r3 != 0) goto L44
            goto L53
        L44:
            r6.l()
            char[] r3 = r6.f22319e
            int r4 = r6.f22320f
            char r3 = r3[r4]
            r5 = 42
            if (r3 == r5) goto L5c
            if (r3 == r1) goto L54
        L53:
            return r0
        L54:
            int r4 = r4 + 1
            r6.f22320f = r4
            r6.A()
            goto L0
        L5c:
            int r4 = r4 + 1
            r6.f22320f = r4
        L60:
            int r0 = r6.f22320f
            r1 = 2
            int r0 = r0 + r1
            int r3 = r6.f22321g
            if (r0 <= r3) goto L76
            boolean r0 = r6.a(r1)
            if (r0 == 0) goto L6f
            goto L76
        L6f:
            java.lang.String r0 = "Unterminated comment"
            r6.c(r0)
            r0 = 0
            throw r0
        L76:
            r0 = 0
        L77:
            if (r0 >= r1) goto L91
            char[] r3 = r6.f22319e
            int r4 = r6.f22320f
            int r4 = r4 + r0
            char r3 = r3[r4]
        */
        //  java.lang.String r4 = "*/"
        /*
            char r4 = r4.charAt(r0)
            if (r3 == r4) goto L8e
            int r0 = r6.f22320f
            int r0 = r0 + r2
            r6.f22320f = r0
            goto L60
        L8e:
            int r0 = r0 + 1
            goto L77
        L91:
            int r0 = r6.f22320f
            int r0 = r0 + r1
            r6.f22320f = r0
            goto L0
        L98:
            r6.l()
            r6.A()
            goto L0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tapjoy.internal.a1.u():int");
    }

    public void v() throws IOException {
        y();
        if (this.f22325k == e1.NULL) {
            i();
        } else {
            StringBuilder sbA = w1.a("Expected null but was ");
            sbA.append(this.f22325k);
            throw new IllegalStateException(sbA.toString());
        }
    }

    public String w() throws IOException {
        y();
        e1 e1Var = this.f22325k;
        if (e1Var == e1.STRING || e1Var == e1.NUMBER) {
            String str = this.f22327m;
            i();
            return str;
        }
        StringBuilder sbA = w1.a("Expected a string but was ");
        sbA.append(y());
        throw new IllegalStateException(sbA.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x014e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.tapjoy.internal.e1 x() throws com.tapjoy.internal.g1, java.io.EOFException {
        /*
            Method dump skipped, instruction units count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tapjoy.internal.a1.x():com.tapjoy.internal.e1");
    }

    public e1 y() throws IOException {
        e1 e1Var;
        e1 e1Var2 = this.f22325k;
        if (e1Var2 != null) {
            return e1Var2;
        }
        List<c1> list = this.f22324j;
        switch (list.get(list.size() - 1)) {
            case EMPTY_ARRAY:
                return a(true);
            case NONEMPTY_ARRAY:
                return a(false);
            case EMPTY_OBJECT:
                return b(true);
            case DANGLING_NAME:
                int iU = u();
                if (iU != 58) {
                    if (iU != 61) {
                        c("Expected ':'");
                        throw null;
                    }
                    l();
                    if (this.f22320f < this.f22321g || a(1)) {
                        char[] cArr = this.f22319e;
                        int i10 = this.f22320f;
                        if (cArr[i10] == '>') {
                            this.f22320f = i10 + 1;
                        }
                    }
                }
                b(c1.NONEMPTY_OBJECT);
                return x();
            case NONEMPTY_OBJECT:
                return b(false);
            case EMPTY_DOCUMENT:
                b(c1.NONEMPTY_DOCUMENT);
                e1 e1VarX = x();
                if (this.f22318d || (e1Var = this.f22325k) == e1.BEGIN_ARRAY || e1Var == e1.BEGIN_OBJECT) {
                    return e1VarX;
                }
                StringBuilder sbA = w1.a("Expected JSON document to start with '[' or '{' but was ");
                sbA.append(this.f22325k);
                throw new IOException(sbA.toString());
            case NONEMPTY_DOCUMENT:
                try {
                    e1 e1VarX2 = x();
                    if (this.f22318d) {
                        return e1VarX2;
                    }
                    c("Expected EOF");
                    throw null;
                } catch (EOFException unused) {
                    e1 e1Var3 = e1.END_DOCUMENT;
                    this.f22325k = e1Var3;
                    return e1Var3;
                }
            case CLOSED:
                throw new IllegalStateException("JsonReader is closed");
            default:
                throw new AssertionError();
        }
    }

    public final c1 z() {
        return this.f22324j.remove(r0.size() - 1);
    }

    public final e1 b(boolean z10) throws g1, EOFException {
        if (!z10) {
            int iU = u();
            if (iU != 44 && iU != 59) {
                if (iU != 125) {
                    c("Unterminated object");
                    throw null;
                }
                z();
                e1 e1Var = e1.END_OBJECT;
                this.f22325k = e1Var;
                return e1Var;
            }
        } else {
            if (u() == 125) {
                z();
                e1 e1Var2 = e1.END_OBJECT;
                this.f22325k = e1Var2;
                return e1Var2;
            }
            this.f22320f--;
        }
        int iU2 = u();
        if (iU2 == 34) {
            this.f22326l = a((char) iU2);
        } else if (iU2 != 39) {
            l();
            this.f22320f--;
            String strC = c(false);
            this.f22326l = strC;
            if (strC.length() == 0) {
                c("Expected name");
                throw null;
            }
        } else {
            l();
            this.f22326l = a((char) iU2);
        }
        b(c1.DANGLING_NAME);
        e1 e1Var3 = e1.NAME;
        this.f22325k = e1Var3;
        return e1Var3;
    }

    public final void a(c1 c1Var) {
        this.f22324j.add(c1Var);
    }

    public final e1 a(boolean z10) throws g1, EOFException {
        if (z10) {
            b(c1.NONEMPTY_ARRAY);
        } else {
            int iU = u();
            if (iU != 44) {
                if (iU != 59) {
                    if (iU == 93) {
                        z();
                        e1 e1Var = e1.END_ARRAY;
                        this.f22325k = e1Var;
                        return e1Var;
                    }
                    c("Unterminated array");
                    throw null;
                }
                l();
            }
        }
        int iU2 = u();
        if (iU2 != 44 && iU2 != 59) {
            if (iU2 != 93) {
                this.f22320f--;
                return x();
            }
            if (z10) {
                z();
                e1 e1Var2 = e1.END_ARRAY;
                this.f22325k = e1Var2;
                return e1Var2;
            }
        }
        l();
        this.f22320f--;
        this.f22327m = kotlinx.serialization.json.internal.b.NULL;
        e1 e1Var3 = e1.NULL;
        this.f22325k = e1Var3;
        return e1Var3;
    }

    public final boolean a(int i10) throws IOException {
        int i11;
        int i12;
        int i13;
        int i14 = 0;
        while (true) {
            i11 = this.f22320f;
            if (i14 >= i11) {
                break;
            }
            if (this.f22319e[i14] == '\n') {
                this.f22322h++;
                this.f22323i = 1;
            } else {
                this.f22323i++;
            }
            i14++;
        }
        int i15 = this.f22321g;
        if (i15 != i11) {
            int i16 = i15 - i11;
            this.f22321g = i16;
            char[] cArr = this.f22319e;
            System.arraycopy(cArr, i11, cArr, 0, i16);
        } else {
            this.f22321g = 0;
        }
        this.f22320f = 0;
        do {
            Reader reader = this.f22317c;
            char[] cArr2 = this.f22319e;
            int i17 = this.f22321g;
            int i18 = reader.read(cArr2, i17, cArr2.length - i17);
            if (i18 == -1) {
                return false;
            }
            i12 = this.f22321g + i18;
            this.f22321g = i12;
            if (this.f22322h == 1 && (i13 = this.f22323i) == 1 && i12 > 0 && this.f22319e[0] == 65279) {
                this.f22320f++;
                this.f22323i = i13 - 1;
            }
        } while (i12 < i10);
        return true;
    }

    public final IOException c(String str) throws g1 {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(" at line ");
        int i10 = this.f22322h;
        for (int i11 = 0; i11 < this.f22320f; i11++) {
            if (this.f22319e[i11] == '\n') {
                i10++;
            }
        }
        sb2.append(i10);
        sb2.append(" column ");
        int i12 = this.f22323i;
        for (int i13 = 0; i13 < this.f22320f; i13++) {
            i12 = this.f22319e[i13] == '\n' ? 1 : i12 + 1;
        }
        sb2.append(i12);
        throw new g1(sb2.toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x00b9, code lost:
    
        if (r1 != null) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00bb, code lost:
    
        r1 = new java.lang.StringBuilder();
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00c0, code lost:
    
        r1.append(r7.f22319e, r2, r7.f22320f - r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String a(char r8) throws com.tapjoy.internal.g1 {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tapjoy.internal.a1.a(char):java.lang.String");
    }
}
