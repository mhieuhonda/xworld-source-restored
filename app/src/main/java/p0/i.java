package p0;

import Sudabstract.Sudfor;
import android.content.Context;
import tech.sud.gip.core.GameInfo;

/* JADX INFO: loaded from: classes.dex */
public final class i implements j {
    public static final String Sudelse = "SudGIP ".concat(i.class.getSimpleName());

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final Context f37352Suddo;
    public final o Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public GameInfo f37353Sudif;
    public final ed.a Sudint;
    public long Sudnew = 0;
    public boolean Sudtry = false;
    public long Sudbyte = 0;
    public final a Sudcase = new a(this);

    /* JADX INFO: renamed from: Sudchar, reason: collision with root package name */
    public final f f37351Sudchar = new f(this);

    public i(Context context, ya.a aVar, o oVar) {
        this.f37352Suddo = context;
        this.Sudint = aVar.f47864Suddo;
        this.Sudfor = oVar;
    }

    @Override // p0.j
    public final void Suddo(GameInfo gameInfo, int i10, String str) {
        this.Sudtry = false;
        if (gameInfo == null) {
            this.Sudfor.Suddo(3, -1, "null == gameInfo");
            return;
        }
        this.f37353Sudif = gameInfo;
        this.Sudbyte = gameInfo.mgId;
        if (gameInfo.isInstalled) {
            this.Sudfor.Suddo(3);
            return;
        }
        String str2 = 1 == gameInfo.engine ? gameInfo.eUrl : "";
        if (str2 == null || str2.isEmpty()) {
            this.Sudfor.Suddo(3, -1, "null == gameInfo.eUrl || gameInfo.eUrl.isEmpty()");
            return;
        }
        s.b bVar = new s.b();
        bVar.f45386Suddo = gameInfo.engine;
        bVar.f45387Sudif = Sudfor.LoadMGPackageGamePackage;
        bVar.Sudfor = gameInfo.mgId;
        bVar.Sudint = str2;
        bVar.Sudnew = gameInfo.version;
        bVar.Sudtry = gameInfo.hash;
        ed.a aVar = this.Sudint;
        a aVar2 = this.Sudcase;
        aVar.getClass();
        int i11 = bVar.f45386Suddo;
        this.Sudnew = 1 == i11 ? aVar.f24415Suddo.Suddo(bVar, aVar2) : 5 == i11 ? aVar.f24416Sudif.Suddo(bVar, aVar2) : 0L;
    }

    @Override // p0.j
    public final void cancel() {
        this.Sudtry = true;
        GameInfo gameInfo = this.f37353Sudif;
        if (gameInfo != null) {
            ed.a aVar = this.Sudint;
            int i10 = gameInfo.engine;
            long j10 = this.Sudnew;
            if (1 == i10) {
                aVar.f24415Suddo.getClass();
                String str = g0.e.Sudint;
                g0.b.f24923Suddo.Sudif(j10);
            } else {
                if (5 != i10) {
                    aVar.getClass();
                    return;
                }
                aVar.f24416Sudif.getClass();
                String str2 = g0.e.Sudint;
                g0.b.f24923Suddo.Sudif(j10);
            }
        }
    }
}
