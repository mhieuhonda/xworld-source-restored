package v;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    public final long Sudbyte;

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public boolean f46916Suddo;
    public boolean Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public boolean f46917Sudif;
    public boolean Sudint;
    public final k0.e Sudnew;
    public final o0.g Sudtry;

    public d(k0.e eVar, o0.g gVar, long j10) {
        this.Sudnew = eVar;
        this.Sudtry = gVar;
        this.Sudbyte = j10;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0097 A[EDGE_INSN: B:37:0x0097->B:40:0x009d BREAK  A[LOOP:0: B:34:0x0085->B:38:0x0099]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Suddo() {
        /*
            r10 = this;
            k0.e r0 = r10.Sudnew
            android.net.Uri r0 = r0.Sudint
            java.lang.String r1 = r0.getScheme()
            java.lang.String r2 = "content"
            boolean r1 = r1.equals(r2)
            r2 = 0
            r4 = 0
            r5 = 1
            if (r1 == 0) goto L1d
            long r0 = i0.d.Suddo(r0)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L2d
            goto L2b
        L1d:
            k0.e r0 = r10.Sudnew
            java.io.File r0 = r0.Sudbyte()
            if (r0 == 0) goto L2d
            boolean r0 = r0.exists()
            if (r0 == 0) goto L2d
        L2b:
            r0 = r5
            goto L2e
        L2d:
            r0 = r4
        L2e:
            r10.f46917Sudif = r0
            o0.g r0 = r10.Sudtry
            java.util.ArrayList r0 = r0.Sudbyte
            int r0 = r0.size()
            if (r0 > 0) goto L3b
            goto L97
        L3b:
            o0.g r1 = r10.Sudtry
            boolean r6 = r1.f33985Sudchar
            if (r6 == 0) goto L42
            goto L97
        L42:
            java.io.File r1 = r1.Sudif()
            if (r1 != 0) goto L49
            goto L97
        L49:
            k0.e r1 = r10.Sudnew
            java.io.File r1 = r1.Sudbyte()
            o0.g r6 = r10.Sudtry
            java.io.File r6 = r6.Sudif()
            boolean r1 = r6.equals(r1)
            if (r1 != 0) goto L5c
            goto L97
        L5c:
            o0.g r1 = r10.Sudtry
            java.io.File r1 = r1.Sudif()
            long r6 = r1.length()
            o0.g r1 = r10.Sudtry
            long r8 = r1.Sudfor()
            int r1 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r1 <= 0) goto L71
            goto L97
        L71:
            long r6 = r10.Sudbyte
            int r1 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r1 <= 0) goto L84
            o0.g r1 = r10.Sudtry
            long r6 = r1.Sudfor()
            long r8 = r10.Sudbyte
            int r1 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r1 == 0) goto L84
            goto L97
        L84:
            r1 = r4
        L85:
            if (r1 >= r0) goto L9c
            o0.g r6 = r10.Sudtry
            java.util.ArrayList r6 = r6.Sudbyte
            java.lang.Object r6 = r6.get(r1)
            o0.e r6 = (o0.e) r6
            long r6 = r6.f33982Sudif
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 > 0) goto L99
        L97:
            r0 = r4
            goto L9d
        L99:
            int r1 = r1 + 1
            goto L85
        L9c:
            r0 = r5
        L9d:
            r10.Sudfor = r0
            k0.f r0 = k0.f.Suddo()
            d0.f r0 = r0.Sudnew
            r10.Sudint = r5
            boolean r0 = r10.Sudfor
            if (r0 == 0) goto Lb0
            boolean r0 = r10.f46917Sudif
            if (r0 == 0) goto Lb0
            goto Lb1
        Lb0:
            r4 = r5
        Lb1:
            r10.f46916Suddo = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: v.d.Suddo():void");
    }

    public final String toString() {
        return "fileExist[" + this.f46917Sudif + "] infoRight[" + this.Sudfor + "] outputStreamSupport[" + this.Sudint + "] " + super.toString();
    }
}
