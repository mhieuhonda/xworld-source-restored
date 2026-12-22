package u;

import android.os.Handler;
import android.os.SystemClock;
import j$.util.Objects;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class m implements k0.b {

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final Handler f46624Suddo;

    public m(Handler handler) {
        this.f46624Suddo = handler;
    }

    public final void Suddo(k0.e eVar, int i10, int i11, Map map) {
        int i12 = eVar.f29824Sudif;
        Objects.toString(map);
        if (eVar.Sudvoid) {
            this.f46624Suddo.post(new f(eVar, i10, i11, map));
        } else {
            eVar.Sudcatch.getClass();
        }
    }

    public final void Sudif(k0.e eVar, int i10, Map map) {
        int i11 = eVar.f29824Sudif;
        Objects.toString(map);
        if (eVar.Sudvoid) {
            this.f46624Suddo.post(new n(eVar, i10, map));
        } else {
            eVar.Sudcatch.getClass();
        }
    }

    public final void Suddo(k0.e eVar, int i10, Map map) {
        int i11 = eVar.f29824Sudif;
        Objects.toString(map);
        if (eVar.Sudvoid) {
            this.f46624Suddo.post(new d(eVar, i10, map));
        } else {
            eVar.Sudcatch.getClass();
        }
    }

    public final void Suddo(k0.e eVar, Map map) {
        int i10 = eVar.f29824Sudif;
        Objects.toString(map);
        if (eVar.Sudvoid) {
            this.f46624Suddo.post(new l(eVar, map));
        } else {
            eVar.Sudcatch.getClass();
        }
    }

    public final void Suddo(k0.e eVar, o0.g gVar, int i10) {
        int i11 = eVar.f29824Sudif;
        k0.f.Suddo().getClass();
        if (eVar.Sudvoid) {
            this.f46624Suddo.post(new b(eVar, gVar, i10));
        } else {
            eVar.Sudcatch.Suddo(eVar, gVar, i10);
        }
    }

    public final void Suddo(k0.e eVar, int i10, Exception exc) {
        if (i10 == 2) {
            int i11 = eVar.f29824Sudif;
            Objects.toString(exc);
        }
        k0.f.Suddo().getClass();
        if (eVar.Sudvoid) {
            this.f46624Suddo.post(new g(eVar, i10, exc));
        } else {
            eVar.Sudcatch.Sudif(eVar, i10, exc);
        }
    }

    @Override // k0.b
    public final void Suddo(k0.e eVar) {
        int i10 = eVar.f29824Sudif;
        k0.f.Suddo().getClass();
        if (eVar.Sudvoid) {
            this.f46624Suddo.post(new j(eVar));
        } else {
            eVar.Sudcatch.Suddo(eVar);
        }
    }

    public final void Suddo(k0.e eVar, int i10, long j10) {
        if (eVar.f29822Sudbreak > 0) {
            eVar.Sudclass.set(SystemClock.uptimeMillis());
        }
        if (eVar.Sudvoid) {
            this.f46624Suddo.post(new k(eVar, i10, j10));
        } else {
            eVar.Sudcatch.Sudif(eVar, i10, j10);
        }
    }
}
