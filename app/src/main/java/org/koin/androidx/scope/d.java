package org.koin.androidx.scope;

import androidx.lifecycle.m1;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public yj.b f36388a;

    public final yj.b getScope() {
        return this.f36388a;
    }

    @Override // androidx.lifecycle.m1
    public void onCleared() {
        super.onCleared();
        yj.b bVar = this.f36388a;
        if (bVar != null && !bVar.getClosed()) {
            bVar.getLogger().debug("Closing scope " + this.f36388a);
            bVar.close();
        }
        this.f36388a = null;
    }

    public final void setScope(yj.b bVar) {
        this.f36388a = bVar;
    }
}
