package j$.util.stream;

/* JADX INFO: loaded from: classes2.dex */
public final class Y3 extends AbstractC1301n2 implements n4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f29402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f29403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f29404d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Z3 f29405e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y3(Z3 z32, InterfaceC1320r2 interfaceC1320r2, boolean z10) {
        super(interfaceC1320r2);
        this.f29405e = z32;
        this.f29404d = z10;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0015  */
    @Override // java.util.function.Consumer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void accept(java.lang.Object r7) {
        /*
            r6 = this;
            boolean r0 = r6.f29403c
            if (r0 != 0) goto L15
            j$.util.stream.Z3 r0 = r6.f29405e
            java.util.function.Predicate r0 = r0.f29407s
            boolean r0 = r0.test(r7)
            r1 = r0 ^ 1
            r6.f29403c = r1
            if (r0 != 0) goto L13
            goto L15
        L13:
            r0 = 0
            goto L16
        L15:
            r0 = 1
        L16:
            boolean r1 = r6.f29404d
            if (r1 == 0) goto L23
            if (r0 != 0) goto L23
            long r2 = r6.f29402b
            r4 = 1
            long r2 = r2 + r4
            r6.f29402b = r2
        L23:
            if (r1 != 0) goto L29
            if (r0 == 0) goto L28
            goto L29
        L28:
            return
        L29:
            j$.util.stream.r2 r0 = r6.f29543a
            r0.accept(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: j$.util.stream.Y3.accept(java.lang.Object):void");
    }

    @Override // j$.util.stream.n4
    public final long i() {
        return this.f29402b;
    }
}
