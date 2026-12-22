package y;

/* JADX INFO: loaded from: classes.dex */
public final class g extends d {
    public final /* synthetic */ b Sudcase;
    public final e Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final int f47796Sudif;
    public final e Sudint;

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public boolean f47795Suddo = false;
    public int Sudnew = 0;
    public byte[] Sudtry = new byte[0];
    public int Sudbyte = 0;

    public g(b bVar, int i10, int[] iArr, int[] iArr2) {
        this.Sudcase = bVar;
        this.f47796Sudif = i10;
        this.Sudfor = b.Suddo(iArr);
        this.Sudint = b.Suddo(iArr2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x011b, code lost:
    
        return r5;
     */
    @Override // y.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int Suddo(byte[] r17, int r18, int r19) throws java.io.EOFException {
        /*
            Method dump skipped, instruction units count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y.g.Suddo(byte[], int, int):int");
    }

    @Override // y.d
    public final int Sudfor() {
        if (this.f47795Suddo) {
            return 1;
        }
        return this.f47796Sudif;
    }

    @Override // y.d
    public final boolean Sudif() {
        return !this.f47795Suddo;
    }

    @Override // y.d
    public final int Suddo() {
        return this.Sudbyte - this.Sudnew;
    }
}
