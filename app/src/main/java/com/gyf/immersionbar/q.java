package com.gyf.immersionbar;

import android.app.Activity;
import android.app.Dialog;
import android.app.Fragment;
import android.content.res.Configuration;
import android.os.Bundle;

/* JADX INFO: loaded from: classes5.dex */
public final class q extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f19414a;

    public i get(Object obj) {
        if (this.f19414a == null) {
            this.f19414a = new k(obj);
        }
        return this.f19414a.get();
    }

    @Override // android.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        k kVar = this.f19414a;
        if (kVar != null) {
            kVar.b(getResources().getConfiguration());
        }
    }

    @Override // android.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        k kVar = this.f19414a;
        if (kVar != null) {
            kVar.c(configuration);
        }
    }

    @Override // android.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        k kVar = this.f19414a;
        if (kVar != null) {
            kVar.d();
            this.f19414a = null;
        }
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        k kVar = this.f19414a;
        if (kVar != null) {
            kVar.e();
        }
    }

    public i get(Activity activity, Dialog dialog) {
        if (this.f19414a == null) {
            this.f19414a = new k(activity, dialog);
        }
        return this.f19414a.get();
    }
}
