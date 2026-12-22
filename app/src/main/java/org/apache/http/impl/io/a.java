package org.apache.http.impl.io;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.http.HttpException;
import org.apache.http.ParseException;
import org.apache.http.ProtocolException;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a implements ef.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ef.h f34837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ve.c f34838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f34839c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34840d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public org.apache.http.n f34841e;
    protected final org.apache.http.message.p lineParser;

    @Deprecated
    public a(ef.h hVar, org.apache.http.message.p pVar, ff.d dVar) {
        jf.a.notNull(hVar, "Session input buffer");
        jf.a.notNull(dVar, "HTTP parameters");
        this.f34837a = hVar;
        this.f34838b = ff.c.getMessageConstraints(dVar);
        this.lineParser = pVar == null ? org.apache.http.message.j.INSTANCE : pVar;
        this.f34839c = new ArrayList();
        this.f34840d = 0;
    }

    public static org.apache.http.d[] parseHeaders(ef.h hVar, int i10, int i11, org.apache.http.message.p pVar) throws HttpException, IOException {
        ArrayList arrayList = new ArrayList();
        if (pVar == null) {
            pVar = org.apache.http.message.j.INSTANCE;
        }
        return parseHeaders(hVar, i10, i11, pVar, arrayList);
    }

    @Override // ef.c
    public org.apache.http.n parse() throws HttpException, IOException {
        int i10 = this.f34840d;
        if (i10 == 0) {
            try {
                this.f34841e = parseHead(this.f34837a);
                this.f34840d = 1;
            } catch (ParseException e10) {
                throw new ProtocolException(e10.getMessage(), e10);
            }
        } else if (i10 != 1) {
            throw new IllegalStateException("Inconsistent parser state");
        }
        this.f34841e.setHeaders(parseHeaders(this.f34837a, this.f34838b.getMaxHeaderCount(), this.f34838b.getMaxLineLength(), this.lineParser, this.f34839c));
        org.apache.http.n nVar = this.f34841e;
        this.f34841e = null;
        this.f34839c.clear();
        this.f34840d = 0;
        return nVar;
    }

    public abstract org.apache.http.n parseHead(ef.h hVar) throws HttpException, ParseException, IOException;

    /* JADX WARN: Code restructure failed: missing block: B:37:0x008d, code lost:
    
        r8 = new org.apache.http.d[r12.size()];
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0097, code lost:
    
        if (r5 >= r12.size()) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x009f, code lost:
    
        r8[r5] = r11.parseHeader(r12.get(r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a5, code lost:
    
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a8, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b2, code lost:
    
        throw new org.apache.http.ProtocolException(r8.getMessage());
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00b3, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.apache.http.d[] parseHeaders(ef.h r8, int r9, int r10, org.apache.http.message.p r11, java.util.List<org.apache.http.util.CharArrayBuffer> r12) throws org.apache.http.HttpException, java.io.IOException {
        /*
            java.lang.String r0 = "Session input buffer"
            jf.a.notNull(r8, r0)
            java.lang.String r0 = "Line parser"
            jf.a.notNull(r11, r0)
            java.lang.String r0 = "Header line list"
            jf.a.notNull(r12, r0)
            r0 = 0
            r1 = r0
            r2 = r1
        L12:
            if (r1 != 0) goto L1c
            org.apache.http.util.CharArrayBuffer r1 = new org.apache.http.util.CharArrayBuffer
            r3 = 64
            r1.<init>(r3)
            goto L1f
        L1c:
            r1.clear()
        L1f:
            int r3 = r8.readLine(r1)
            r4 = -1
            r5 = 0
            if (r3 == r4) goto L8d
            int r3 = r1.length()
            r4 = 1
            if (r3 >= r4) goto L2f
            goto L8d
        L2f:
            char r3 = r1.charAt(r5)
            r6 = 9
            r7 = 32
            if (r3 == r7) goto L3f
            char r3 = r1.charAt(r5)
            if (r3 != r6) goto L77
        L3f:
            if (r2 == 0) goto L77
        L41:
            int r3 = r1.length()
            if (r5 >= r3) goto L53
            char r3 = r1.charAt(r5)
            if (r3 == r7) goto L50
            if (r3 == r6) goto L50
            goto L53
        L50:
            int r5 = r5 + 1
            goto L41
        L53:
            if (r10 <= 0) goto L6b
            int r3 = r2.length()
            int r3 = r3 + r4
            int r4 = r1.length()
            int r3 = r3 + r4
            int r3 = r3 - r5
            if (r3 > r10) goto L63
            goto L6b
        L63:
            org.apache.http.MessageConstraintException r8 = new org.apache.http.MessageConstraintException
            java.lang.String r9 = "Maximum line length limit exceeded"
            r8.<init>(r9)
            throw r8
        L6b:
            r2.append(r7)
            int r3 = r1.length()
            int r3 = r3 - r5
            r2.append(r1, r5, r3)
            goto L7c
        L77:
            r12.add(r1)
            r2 = r1
            r1 = r0
        L7c:
            if (r9 <= 0) goto L12
            int r3 = r12.size()
            if (r3 >= r9) goto L85
            goto L12
        L85:
            org.apache.http.MessageConstraintException r8 = new org.apache.http.MessageConstraintException
            java.lang.String r9 = "Maximum header count exceeded"
            r8.<init>(r9)
            throw r8
        L8d:
            int r8 = r12.size()
            org.apache.http.d[] r8 = new org.apache.http.d[r8]
        L93:
            int r9 = r12.size()
            if (r5 >= r9) goto Lb3
            java.lang.Object r9 = r12.get(r5)
            org.apache.http.util.CharArrayBuffer r9 = (org.apache.http.util.CharArrayBuffer) r9
            org.apache.http.d r9 = r11.parseHeader(r9)     // Catch: org.apache.http.ParseException -> La8
            r8[r5] = r9     // Catch: org.apache.http.ParseException -> La8
            int r5 = r5 + 1
            goto L93
        La8:
            r8 = move-exception
            org.apache.http.ProtocolException r9 = new org.apache.http.ProtocolException
            java.lang.String r8 = r8.getMessage()
            r9.<init>(r8)
            throw r9
        Lb3:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.http.impl.io.a.parseHeaders(ef.h, int, int, org.apache.http.message.p, java.util.List):org.apache.http.d[]");
    }

    public a(ef.h hVar, org.apache.http.message.p pVar, ve.c cVar) {
        this.f34837a = (ef.h) jf.a.notNull(hVar, "Session input buffer");
        this.lineParser = pVar == null ? org.apache.http.message.j.INSTANCE : pVar;
        this.f34838b = cVar == null ? ve.c.DEFAULT : cVar;
        this.f34839c = new ArrayList();
        this.f34840d = 0;
    }
}
