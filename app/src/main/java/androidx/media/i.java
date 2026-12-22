package androidx.media;

import android.media.session.MediaSessionManager;
import android.os.Build;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class i {
    public static final String LEGACY_CONTROLLER = "android.media.session.MediaController";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f14393a;

    public i(@NonNull String str, int i10, int i11) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f14393a = new p(str, i10, i11);
        } else {
            this.f14393a = new q(str, i10, i11);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof i) {
            return this.f14393a.equals(((i) obj).f14393a);
        }
        return false;
    }

    @NonNull
    public String getPackageName() {
        return this.f14393a.getPackageName();
    }

    public int getPid() {
        return this.f14393a.getPid();
    }

    public int getUid() {
        return this.f14393a.getUid();
    }

    public int hashCode() {
        return this.f14393a.hashCode();
    }

    public i(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
        this.f14393a = new p(remoteUserInfo);
    }
}
