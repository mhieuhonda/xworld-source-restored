package com.gyf.immersionbar;

import android.app.Application;
import android.database.ContentObserver;
import android.os.Handler;
import android.os.Looper;
import com.gyf.immersionbar.g;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public final class l extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f19410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Application f19411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f19412c;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final l f19413a = new l();
    }

    public static l b() {
        return b.f19413a;
    }

    public void a(p pVar) {
        if (pVar == null) {
            return;
        }
        if (this.f19410a == null) {
            this.f19410a = new ArrayList();
        }
        if (this.f19410a.contains(pVar)) {
            return;
        }
        this.f19410a.add(pVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void c(android.app.Application r6) {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gyf.immersionbar.l.c(android.app.Application):void");
    }

    public void d(p pVar) {
        ArrayList arrayList;
        if (pVar == null || (arrayList = this.f19410a) == null) {
            return;
        }
        arrayList.remove(pVar);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z10) {
        super.onChange(z10);
        ArrayList arrayList = this.f19410a;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        g.a gestureBean = g.getGestureBean(this.f19411b);
        boolean z11 = true;
        if (gestureBean.isGesture && (!gestureBean.checkNavigation || com.gyf.immersionbar.a.f(this.f19411b) <= 0)) {
            z11 = false;
        }
        Iterator it = this.f19410a.iterator();
        while (it.hasNext()) {
            ((p) it.next()).onNavigationBarChange(z11, gestureBean.type);
        }
    }

    public l() {
        super(new Handler(Looper.getMainLooper()));
        this.f19412c = false;
    }
}
