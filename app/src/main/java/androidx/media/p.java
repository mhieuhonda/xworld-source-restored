package androidx.media;

import android.media.session.MediaSessionManager;

/* JADX INFO: loaded from: classes3.dex */
public final class p implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediaSessionManager.RemoteUserInfo f14394a;

    public p(String str, int i10, int i11) {
        this.f14394a = o.a(str, i10, i11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof p) {
            return this.f14394a.equals(((p) obj).f14394a);
        }
        return false;
    }

    @Override // androidx.media.j
    public String getPackageName() {
        return this.f14394a.getPackageName();
    }

    @Override // androidx.media.j
    public int getPid() {
        return this.f14394a.getPid();
    }

    @Override // androidx.media.j
    public int getUid() {
        return this.f14394a.getUid();
    }

    public int hashCode() {
        return androidx.core.util.d.hash(this.f14394a);
    }

    public p(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
        this.f14394a = remoteUserInfo;
    }
}
