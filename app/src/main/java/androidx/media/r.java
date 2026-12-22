package androidx.media;

import androidx.media.s;

/* JADX INFO: loaded from: classes3.dex */
public abstract class r {
    public static final int VOLUME_CONTROL_ABSOLUTE = 2;
    public static final int VOLUME_CONTROL_FIXED = 0;
    public static final int VOLUME_CONTROL_RELATIVE = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f14398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f14399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14400c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b f14401d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f14402e;

    public class a implements s.b {
        public a() {
        }

        @Override // androidx.media.s.b
        public void onAdjustVolume(int i10) {
            r.this.onAdjustVolume(i10);
        }

        @Override // androidx.media.s.b
        public void onSetVolumeTo(int i10) {
            r.this.onSetVolumeTo(i10);
        }
    }

    public static abstract class b {
        public abstract void onVolumeChanged(r rVar);
    }

    public r(int i10, int i11, int i12) {
        this.f14398a = i10;
        this.f14399b = i11;
        this.f14400c = i12;
    }

    public final int getCurrentVolume() {
        return this.f14400c;
    }

    public final int getMaxVolume() {
        return this.f14399b;
    }

    public final int getVolumeControl() {
        return this.f14398a;
    }

    public Object getVolumeProvider() {
        if (this.f14402e == null) {
            this.f14402e = s.createVolumeProvider(this.f14398a, this.f14399b, this.f14400c, new a());
        }
        return this.f14402e;
    }

    public void onAdjustVolume(int i10) {
    }

    public void onSetVolumeTo(int i10) {
    }

    public void setCallback(b bVar) {
        this.f14401d = bVar;
    }

    public final void setCurrentVolume(int i10) {
        this.f14400c = i10;
        Object volumeProvider = getVolumeProvider();
        if (volumeProvider != null) {
            s.setCurrentVolume(volumeProvider, i10);
        }
        b bVar = this.f14401d;
        if (bVar != null) {
            bVar.onVolumeChanged(this);
        }
    }
}
