package b0;

import Suddo.Sudvoid;
import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public final LinkedHashSet Sudbyte;
    public final b0 Sudcase;

    /* JADX INFO: renamed from: Sudchar, reason: collision with root package name */
    public final Handler f16026Sudchar;

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final Context f16027Suddo;
    public final s Sudelse;
    public final h0 Sudfor;
    public final q0 Sudgoto;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public final r f16028Sudif;
    public final LinkedHashMap Sudint;
    public final ArrayList Sudlong;
    public final WeakHashMap Sudnew;
    public final boolean Sudthis;
    public final WeakHashMap Sudtry;

    public c(Context context, r rVar, Handler handler, h0 h0Var, s sVar, q0 q0Var) {
        o0 o0Var = new o0();
        o0Var.start();
        Looper looper = o0Var.getLooper();
        StringBuilder sb2 = u0.f16066Suddo;
        x xVar = new x(looper);
        xVar.sendMessageDelayed(xVar.obtainMessage(), 1000L);
        this.f16027Suddo = context;
        this.f16028Sudif = rVar;
        this.Sudint = new LinkedHashMap();
        this.Sudnew = new WeakHashMap();
        this.Sudtry = new WeakHashMap();
        this.Sudbyte = new LinkedHashSet();
        this.Sudcase = new b0(o0Var.getLooper(), this);
        this.Sudfor = h0Var;
        this.f16026Sudchar = handler;
        this.Sudelse = sVar;
        this.Sudgoto = q0Var;
        this.Sudlong = new ArrayList(4);
        u0.Sudif(context);
        this.Sudthis = context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0;
        Sudvoid sudvoid = new Sudvoid(this);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.AIRPLANE_MODE");
        if (sudvoid.f75Suddo.Sudthis) {
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        }
        sudvoid.f75Suddo.f16027Suddo.registerReceiver(sudvoid, intentFilter);
    }

    public final void Suddo(v vVar, boolean z10) {
        d dVar;
        c cVar;
        v vVar2;
        if (this.Sudbyte.contains(vVar.Sudtry)) {
            this.Sudtry.put(vVar.Sudif(), vVar);
            return;
        }
        d dVar2 = (d) this.Sudint.get(vVar.Sudnew);
        if (dVar2 != null) {
            dVar2.f16035Sudif.getClass();
            if (dVar2.Sudgoto == null) {
                dVar2.Sudgoto = vVar;
                return;
            }
            if (dVar2.Sudlong == null) {
                dVar2.Sudlong = new ArrayList(3);
            }
            dVar2.Sudlong.add(vVar);
            int i10 = vVar.f16069Sudif.Sudfor;
            if (i0.Suddo(i10) > i0.Suddo(dVar2.Sudfinal)) {
                dVar2.Sudfinal = i10;
            }
        } else if (!this.f16028Sudif.isShutdown()) {
            b bVar = vVar.f16068Suddo;
            s sVar = this.Sudelse;
            q0 q0Var = this.Sudgoto;
            Object obj = d.Sudfloat;
            f0 f0Var = vVar.f16069Sudif;
            List list = bVar.f16023Suddo;
            int size = list.size();
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    cVar = this;
                    vVar2 = vVar;
                    dVar = new d(bVar, cVar, sVar, q0Var, vVar2, d.f16031Sudthrow);
                    break;
                } else {
                    k0 k0Var = (k0) list.get(i11);
                    if (k0Var.Suddo(f0Var)) {
                        cVar = this;
                        vVar2 = vVar;
                        dVar = new d(bVar, cVar, sVar, q0Var, vVar2, k0Var);
                        break;
                    }
                    i11++;
                }
            }
            r rVar = cVar.f16028Sudif;
            rVar.getClass();
            o oVar = new o(dVar);
            rVar.execute(oVar);
            dVar.Sudvoid = oVar;
            cVar.Sudint.put(vVar2.Sudnew, dVar);
            if (z10) {
                cVar.Sudnew.remove(vVar2.Sudif());
            }
        }
    }

    public final void Sudfor(d dVar) {
        b0 b0Var = this.Sudcase;
        b0Var.sendMessage(b0Var.obtainMessage(6, dVar));
    }

    public final void Sudif(d dVar) {
        b0 b0Var = this.Sudcase;
        b0Var.sendMessage(b0Var.obtainMessage(4, dVar));
    }

    public final void Suddo(d dVar) {
        Future future = dVar.Sudvoid;
        if (future == null || !future.isCancelled()) {
            Bitmap bitmap = dVar.Sudthis;
            if (bitmap != null) {
                bitmap.prepareToDraw();
            }
            this.Sudlong.add(dVar);
            if (this.Sudcase.hasMessages(7)) {
                return;
            }
            this.Sudcase.sendEmptyMessageDelayed(7, 200L);
        }
    }
}
