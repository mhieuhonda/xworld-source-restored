package net.mikaelzero.mojito.view.sketch.core.request;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes7.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f33681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public RequestLevel f33682b;

    public i() {
        reset();
    }

    public void copy(i iVar) {
        if (iVar == null) {
            return;
        }
        this.f33681a = iVar.f33681a;
        this.f33682b = iVar.f33682b;
    }

    public RequestLevel getRequestLevel() {
        return this.f33682b;
    }

    public boolean isCacheInDiskDisabled() {
        return this.f33681a;
    }

    @NonNull
    public String makeKey() {
        return "";
    }

    @NonNull
    public String makeStateImageKey() {
        return "";
    }

    public void reset() {
        this.f33681a = false;
        this.f33682b = null;
    }

    @NonNull
    public i setCacheInDiskDisabled(boolean z10) {
        this.f33681a = z10;
        return this;
    }

    @NonNull
    public i setRequestLevel(RequestLevel requestLevel) {
        this.f33682b = requestLevel;
        return this;
    }

    public i(@NonNull i iVar) {
        copy(iVar);
    }
}
