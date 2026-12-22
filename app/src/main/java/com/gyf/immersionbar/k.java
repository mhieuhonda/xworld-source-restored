package com.gyf.immersionbar;

import android.app.Activity;
import android.app.Dialog;
import android.content.res.Configuration;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: classes5.dex */
public class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f19407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f19408b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19409c;

    public k(Object obj) {
        if (obj instanceof Activity) {
            if (this.f19407a == null) {
                this.f19407a = new i((Activity) obj);
                return;
            }
            return;
        }
        if (obj instanceof Fragment) {
            if (this.f19407a == null) {
                if (obj instanceof DialogFragment) {
                    this.f19407a = new i((DialogFragment) obj);
                    return;
                } else {
                    this.f19407a = new i((Fragment) obj);
                    return;
                }
            }
            return;
        }
        if ((obj instanceof android.app.Fragment) && this.f19407a == null) {
            if (obj instanceof android.app.DialogFragment) {
                this.f19407a = new i((android.app.DialogFragment) obj);
            } else {
                this.f19407a = new i((android.app.Fragment) obj);
            }
        }
    }

    public final void a(Configuration configuration) {
        i iVar = this.f19407a;
        if (iVar == null || !iVar.C()) {
            return;
        }
        this.f19407a.getBarParams().getClass();
    }

    public void b(Configuration configuration) {
        a(configuration);
    }

    public void c(Configuration configuration) {
        i iVar = this.f19407a;
        if (iVar != null) {
            iVar.F(configuration);
            a(configuration);
        }
    }

    public void d() {
        this.f19408b = null;
        i iVar = this.f19407a;
        if (iVar != null) {
            iVar.G();
            this.f19407a = null;
        }
    }

    public void e() {
        i iVar = this.f19407a;
        if (iVar != null) {
            iVar.H();
        }
    }

    public i get() {
        return this.f19407a;
    }

    @Override // java.lang.Runnable
    public void run() {
        i iVar = this.f19407a;
        if (iVar == null || iVar.n() == null) {
            return;
        }
        Activity activityN = this.f19407a.n();
        a aVar = new a(activityN);
        this.f19408b.g(aVar.k());
        this.f19408b.b(aVar.m());
        this.f19408b.c(aVar.d());
        this.f19408b.d(aVar.g());
        this.f19408b.a(aVar.a());
        boolean zHasNotchScreen = NotchUtils.hasNotchScreen(activityN);
        this.f19408b.f(zHasNotchScreen);
        if (zHasNotchScreen && this.f19409c == 0) {
            int notchHeight = NotchUtils.getNotchHeight(activityN);
            this.f19409c = notchHeight;
            this.f19408b.e(notchHeight);
        }
        throw null;
    }

    public k(Activity activity, Dialog dialog) {
        if (this.f19407a == null) {
            this.f19407a = new i(activity, dialog);
        }
    }
}
