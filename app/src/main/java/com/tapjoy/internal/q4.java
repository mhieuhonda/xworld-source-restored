package com.tapjoy.internal;

import android.content.Context;
import com.tapjoy.TJConnectListener;
import com.tapjoy.internal.c6;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes6.dex */
public class q4 extends p4 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c6 f23100i = new a();

    public class a extends c6 {
        public a() {
        }

        @Override // com.tapjoy.internal.c6
        public boolean a(Context context, String str, Hashtable<String, ?> hashtable, TJConnectListener tJConnectListener) {
            return q4.super.a(context, str, hashtable, tJConnectListener);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tapjoy.internal.p4, com.tapjoy.internal.o4
    public boolean a(Context context, String str, Hashtable<String, ?> hashtable, TJConnectListener tJConnectListener) {
        c6 c6Var = this.f23100i;
        c6Var.f22468a.lock();
        if (tJConnectListener != null) {
            try {
                c6Var.f22471d.addLast(com.tapjoy.internal.a.a(tJConnectListener, (Class<TJConnectListener>) TJConnectListener.class));
            } catch (Throwable th2) {
                c6Var.f22468a.unlock();
                throw th2;
            }
        }
        c6.a aVar = new c6.a(c6Var, context, str, hashtable);
        int iOrdinal = c6Var.f22470c.ordinal();
        if (iOrdinal == 0) {
            c6Var.f22474g = aVar;
            s5.f23172b.addObserver(new a6(c6Var));
            if (c6Var.a(aVar.f22476a, aVar.f22477b, aVar.f22478c, new b6(c6Var))) {
                c6Var.a(c6.c.TRYING);
                c6Var.f22468a.unlock();
                return true;
            }
            c6Var.f22471d.clear();
            c6Var.f22468a.unlock();
            return false;
        }
        if (iOrdinal == 1 || iOrdinal == 2) {
            c6Var.f22475h = aVar;
        } else if (iOrdinal == 3) {
            c6Var.f22475h = aVar;
            c6Var.a();
        } else {
            if (iOrdinal != 4) {
                c6Var.a(c6.c.STOPPED);
                c6Var.f22468a.unlock();
                return false;
            }
            c6Var.a(true);
        }
        c6Var.f22468a.unlock();
        return true;
    }
}
