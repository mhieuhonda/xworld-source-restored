package v;

import Sudchar.Sudfor;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.Response;
import okhttp3.ResponseBody;
import u.m;
import u.o;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Runnable {
    public static final ThreadPoolExecutor Sudclass = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), new i0.b("OkDownload Cancel Block"));

    /* JADX INFO: renamed from: Sudchar, reason: collision with root package name */
    public long f46912Sudchar;

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final int f46913Suddo;
    public volatile h1.d Sudelse;
    public final o0.g Sudfor;
    public long Sudgoto;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final k0.e f46914Sudif;
    public final i Sudint;
    public volatile Thread Sudlong;
    public final o0.d Sudvoid;
    public final ArrayList Sudnew = new ArrayList();
    public final ArrayList Sudtry = new ArrayList();
    public int Sudbyte = 0;
    public int Sudcase = 0;

    /* JADX INFO: renamed from: Sudbreak, reason: collision with root package name */
    public final AtomicBoolean f46911Sudbreak = new AtomicBoolean(false);
    public final a Sudcatch = new a(this);
    public final o Sudthis = k0.f.Suddo().f29828Sudif;

    public b(int i10, k0.e eVar, o0.g gVar, i iVar, o0.d dVar) {
        this.f46913Suddo = i10;
        this.f46914Sudif = eVar;
        this.Sudint = iVar;
        this.Sudfor = gVar;
        this.Sudvoid = dVar;
    }

    public final synchronized h1.c Suddo() {
        try {
            if (this.Sudint.Sudif()) {
                throw Sudfor.f73Suddo;
            }
            if (this.Sudelse == null) {
                String str = this.Sudint.f46925Suddo;
                if (str == null) {
                    str = this.Sudfor.f33987Sudif;
                }
                this.Sudelse = k0.f.Suddo().Sudint.Suddo(str);
                this.Sudelse.Suddo(this.f46914Sudif.Sudwhile);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.Sudelse;
    }

    public final long Sudfor() throws Sudfor {
        if (this.Sudint.Sudif()) {
            throw Sudfor.f73Suddo;
        }
        ArrayList arrayList = this.Sudtry;
        int i10 = this.Sudcase;
        this.Sudcase = i10 + 1;
        return ((j0.d) arrayList.get(i10)).Sudif(this);
    }

    public final h1.a Sudif() {
        if (this.Sudint.Sudif()) {
            throw Sudfor.f73Suddo;
        }
        ArrayList arrayList = this.Sudnew;
        int i10 = this.Sudbyte;
        this.Sudbyte = i10 + 1;
        return ((j0.b) arrayList.get(i10)).Suddo(this);
    }

    public final void Sudint() throws IOException {
        o oVar = k0.f.Suddo().f29828Sudif;
        j0.e eVar = new j0.e();
        j0.a aVar = new j0.a();
        this.Sudnew.add(eVar);
        this.Sudnew.add(aVar);
        this.Sudnew.add(new q0.b());
        this.Sudnew.add(new q0.a());
        this.Sudbyte = 0;
        h1.a aVarSudif = Sudif();
        if (this.Sudint.Sudif()) {
            throw Sudfor.f73Suddo;
        }
        m mVar = oVar.f46626Suddo;
        k0.e eVar2 = this.f46914Sudif;
        int i10 = this.f46913Suddo;
        long j10 = this.f46912Sudchar;
        mVar.getClass();
        int i11 = eVar2.f29824Sudif;
        if (eVar2.Sudvoid) {
            mVar.f46624Suddo.post(new u.h(eVar2, i10, j10));
        } else {
            eVar2.Sudcatch.getClass();
        }
        int i12 = this.f46913Suddo;
        Response response = ((h1.d) aVarSudif).Sudint;
        if (response == null) {
            throw new IOException("Please invoke execute first!");
        }
        ResponseBody responseBodyBody = response.body();
        if (responseBodyBody == null) {
            throw new IOException("no body found on response!");
        }
        j0.c cVar = new j0.c(i12, responseBodyBody.byteStream(), this.Sudint.Suddo(), this.f46914Sudif);
        this.Sudtry.add(eVar);
        this.Sudtry.add(aVar);
        this.Sudtry.add(cVar);
        this.Sudcase = 0;
        long jSudfor = Sudfor();
        m mVar2 = oVar.f46626Suddo;
        k0.e eVar3 = this.f46914Sudif;
        int i13 = this.f46913Suddo;
        mVar2.getClass();
        int i14 = eVar3.f29824Sudif;
        if (eVar3.Sudvoid) {
            mVar2.f46624Suddo.post(new u.i(eVar3, i13, jSudfor));
        } else {
            eVar3.Sudcatch.Suddo(eVar3, i13, jSudfor);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f46911Sudbreak.get()) {
            throw new IllegalAccessError("The chain has been finished!");
        }
        this.Sudlong = Thread.currentThread();
        try {
            Sudint();
        } catch (IOException unused) {
        } finally {
            this.f46911Sudbreak.set(true);
            Sudclass.execute(this.Sudcatch);
        }
    }
}
