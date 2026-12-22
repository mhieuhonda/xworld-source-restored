package com.gyf.immersionbar;

import android.app.Application;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f19361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Application f19362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Boolean f19363c;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f19364a = new e();
    }

    public static e b() {
        return b.f19364a;
    }

    public void a(j jVar) {
        if (jVar == null) {
            return;
        }
        if (this.f19361a == null) {
            this.f19361a = new ArrayList();
        }
        if (this.f19361a.contains(jVar)) {
            return;
        }
        this.f19361a.add(jVar);
    }

    public void c(Application application) {
        Uri uriFor;
        this.f19362b = application;
        if (application == null || application.getContentResolver() == null || this.f19363c.booleanValue() || (uriFor = Settings.System.getUriFor("navigationbar_is_min")) == null) {
            return;
        }
        this.f19362b.getContentResolver().registerContentObserver(uriFor, true, this);
        this.f19363c = Boolean.TRUE;
    }

    public void d(j jVar) {
        ArrayList arrayList;
        if (jVar == null || (arrayList = this.f19361a) == null) {
            return;
        }
        arrayList.remove(jVar);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z10) {
        ArrayList arrayList;
        super.onChange(z10);
        Application application = this.f19362b;
        if (application == null || application.getContentResolver() == null || (arrayList = this.f19361a) == null || arrayList.isEmpty()) {
            return;
        }
        int i10 = Settings.System.getInt(this.f19362b.getContentResolver(), "navigationbar_is_min", 0);
        NavigationBarType navigationBarType = NavigationBarType.CLASSIC;
        if (i10 == 1) {
            navigationBarType = NavigationBarType.GESTURES;
        }
        Iterator it = this.f19361a.iterator();
        while (it.hasNext()) {
            ((j) it.next()).onNavigationBarChange(i10 == 0, navigationBarType);
        }
    }

    public e() {
        super(new Handler(Looper.getMainLooper()));
        this.f19363c = Boolean.FALSE;
    }
}
