package j$.time.temporal;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f28932b;

    public /* synthetic */ o(int i10, int i11) {
        this.f28931a = i11;
        this.f28932b = i10;
    }

    @Override // j$.time.temporal.n
    public final l j(l lVar) {
        switch (this.f28931a) {
            case 0:
                int iE = lVar.e(a.DAY_OF_WEEK);
                int i10 = this.f28932b;
                if (iE == i10) {
                    return lVar;
                }
                return lVar.b(iE - i10 >= 0 ? 7 - r0 : -r0, ChronoUnit.DAYS);
            default:
                int iE2 = lVar.e(a.DAY_OF_WEEK);
                int i11 = this.f28932b;
                if (iE2 == i11) {
                    return lVar;
                }
                return lVar.t(i11 - iE2 >= 0 ? 7 - r1 : -r1, ChronoUnit.DAYS);
        }
    }
}
