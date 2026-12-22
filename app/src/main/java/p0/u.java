package p0;

import android.content.Context;
import tech.sud.gip.core.GameInfo;

/* JADX INFO: loaded from: classes.dex */
public final class u implements j {
    public static final String Sudtry = "SudGIP ".concat(u.class.getSimpleName());

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final o f37365Suddo;
    public GameInfo Sudfor;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final ab.a f37366Sudif;
    public final long Sudint = 0;
    public boolean Sudnew = false;

    public u(Context context, ya.a aVar, o oVar) {
        new n(this);
        new q(this);
        this.f37365Suddo = oVar;
        this.f37366Sudif = aVar.f47865Sudif;
    }

    @Override // p0.j
    public final void Suddo(GameInfo gameInfo, int i10, String str) {
        this.Sudnew = false;
        if (gameInfo == null) {
            this.f37365Suddo.Suddo(2, -1, "gameInfo params cannot be null");
            return;
        }
        this.Sudfor = gameInfo;
        ab.a aVar = this.f37366Sudif;
        int i11 = gameInfo.engine;
        s sVar = new s(this);
        if (1 == i11) {
            aVar.f194Suddo.Suddo(i11, sVar);
            return;
        }
        if (5 == i11) {
            aVar.f195Sudif.Suddo(i11, sVar);
            return;
        }
        aVar.getClass();
        sVar.Suddo("不支持engine=" + i11);
    }

    @Override // p0.j
    public final void cancel() {
        this.Sudnew = true;
        GameInfo gameInfo = this.Sudfor;
        if (gameInfo != null) {
            ab.a aVar = this.f37366Sudif;
            int i10 = gameInfo.engine;
            long j10 = this.Sudint;
            if (1 == i10) {
                aVar.f194Suddo.getClass();
                String str = g0.e.Sudint;
                g0.b.f24923Suddo.Sudif(j10);
            } else {
                if (5 != i10) {
                    aVar.getClass();
                    return;
                }
                aVar.f195Sudif.getClass();
                String str2 = g0.e.Sudint;
                g0.b.f24923Suddo.Sudif(j10);
            }
        }
    }
}
