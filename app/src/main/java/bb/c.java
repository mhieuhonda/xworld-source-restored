package bb;

import c.n;

/* JADX INFO: loaded from: classes6.dex */
public abstract class c {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final vm.b f16172Suddo;
    public String Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public String f16173Sudif;

    static {
        "SudGIP ".concat(c.class.getSimpleName());
    }

    public c(vm.b bVar) {
        new b(this);
        this.f16172Suddo = bVar;
    }

    public abstract c.d Suddo();

    public final void Suddo(int i10, za.a aVar) {
        String str;
        String str2;
        String str3;
        n nVarSudif = Sudif();
        if (nVarSudif == null || (str = nVarSudif.Sudfor) == null || str.isEmpty() || (str2 = nVarSudif.f16363Suddo) == null || str2.isEmpty() || (str3 = nVarSudif.f16364Sudif) == null || str3.isEmpty()) {
            nVarSudif = null;
        }
        if (nVarSudif == null) {
            aVar.Suddo("sdkCoreCfg url_arm64_v8a version key cannot be empty");
        } else {
            aVar.Sudif(co.b.Suddo());
        }
    }

    public abstract void Suddo(long j10, Object obj, d dVar);

    public abstract boolean Suddo(Object obj);

    public abstract n Sudif();
}
