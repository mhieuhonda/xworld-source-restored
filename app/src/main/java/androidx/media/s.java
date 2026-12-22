package androidx.media;

import android.media.VolumeProvider;

/* JADX INFO: loaded from: classes3.dex */
public abstract class s {

    public static class a extends VolumeProvider {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b f14404a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i10, int i11, int i12, b bVar) {
            super(i10, i11, i12);
            this.f14404a = bVar;
        }

        @Override // android.media.VolumeProvider
        public void onAdjustVolume(int i10) {
            this.f14404a.onAdjustVolume(i10);
        }

        @Override // android.media.VolumeProvider
        public void onSetVolumeTo(int i10) {
            this.f14404a.onSetVolumeTo(i10);
        }
    }

    public interface b {
        void onAdjustVolume(int i10);

        void onSetVolumeTo(int i10);
    }

    public static Object createVolumeProvider(int i10, int i11, int i12, b bVar) {
        return new a(i10, i11, i12, bVar);
    }

    public static void setCurrentVolume(Object obj, int i10) {
        ((VolumeProvider) obj).setCurrentVolume(i10);
    }
}
