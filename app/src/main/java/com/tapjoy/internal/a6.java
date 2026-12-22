package com.tapjoy.internal;

import com.tapjoy.internal.c6;
import com.tapjoy.internal.c6.b;
import java.util.Observable;
import java.util.Observer;

/* JADX INFO: loaded from: classes6.dex */
public class a6 implements Observer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c6 f22341a;

    public a6(c6 c6Var) {
        this.f22341a = c6Var;
    }

    @Override // java.util.Observer
    public void update(Observable observable, Object obj) {
        c6 c6Var;
        c6.a aVar;
        s5.f23172b.deleteObserver(this);
        if (Boolean.TRUE.equals(obj) || (aVar = (c6Var = this.f22341a).f22474g) == null || aVar.f22476a == null) {
            return;
        }
        c6Var.f22472e = c6Var.new b(null);
        new Thread(this.f22341a.f22472e).start();
    }
}
