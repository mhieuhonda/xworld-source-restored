package k0;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class c extends i0.a {
    public final String Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final int f29817Sudif;
    public final File Sudint;
    public final String Sudnew;
    public final File Sudtry;

    public c(int i10, e eVar) {
        this.f29817Sudif = i10;
        this.Sudfor = eVar.Sudfor;
        this.Sudtry = eVar.Sudshort;
        this.Sudint = eVar.Sudfloat;
        this.Sudnew = eVar.Sudfinal.f46915Suddo;
    }

    @Override // i0.a
    public final String Suddo() {
        return this.Sudnew;
    }

    @Override // i0.a
    public final File Sudfor() {
        return this.Sudtry;
    }

    @Override // i0.a
    public final int Sudif() {
        return this.f29817Sudif;
    }

    @Override // i0.a
    public final File Sudint() {
        return this.Sudint;
    }

    @Override // i0.a
    public final String Sudnew() {
        return this.Sudfor;
    }
}
