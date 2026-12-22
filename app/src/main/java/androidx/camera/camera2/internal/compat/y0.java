package androidx.camera.camera2.internal.compat;

import android.graphics.SurfaceTexture;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Range;
import android.util.Size;
import androidx.camera.camera2.internal.compat.w0;
import androidx.camera.core.e2;

/* JADX INFO: loaded from: classes.dex */
public abstract class y0 implements w0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final StreamConfigurationMap f1901a;

    public static class a {
        public static Size[] a(StreamConfigurationMap streamConfigurationMap, int i10) {
            return streamConfigurationMap.getHighResolutionOutputSizes(i10);
        }
    }

    public y0(StreamConfigurationMap streamConfigurationMap) {
        this.f1901a = streamConfigurationMap;
    }

    @Override // androidx.camera.camera2.internal.compat.w0.a
    public Size[] getHighResolutionOutputSizes(int i10) {
        return a.a(this.f1901a, i10);
    }

    @Override // androidx.camera.camera2.internal.compat.w0.a
    public Range<Integer>[] getHighSpeedVideoFpsRanges() {
        return this.f1901a.getHighSpeedVideoFpsRanges();
    }

    @Override // androidx.camera.camera2.internal.compat.w0.a
    public Range<Integer>[] getHighSpeedVideoFpsRangesFor(Size size) throws IllegalArgumentException {
        return this.f1901a.getHighSpeedVideoFpsRangesFor(size);
    }

    @Override // androidx.camera.camera2.internal.compat.w0.a
    public Size[] getHighSpeedVideoSizes() {
        return this.f1901a.getHighSpeedVideoSizes();
    }

    @Override // androidx.camera.camera2.internal.compat.w0.a
    public Size[] getHighSpeedVideoSizesFor(Range<Integer> range) throws IllegalArgumentException {
        return this.f1901a.getHighSpeedVideoSizesFor(range);
    }

    @Override // androidx.camera.camera2.internal.compat.w0.a
    public int[] getOutputFormats() {
        try {
            return this.f1901a.getOutputFormats();
        } catch (IllegalArgumentException | NullPointerException e10) {
            e2.w("StreamConfigurationMapCompatBaseImpl", "Failed to get output formats from StreamConfigurationMap", e10);
            return null;
        }
    }

    @Override // androidx.camera.camera2.internal.compat.w0.a
    public long getOutputMinFrameDuration(int i10, Size size) {
        return i10 == 34 ? this.f1901a.getOutputMinFrameDuration(SurfaceTexture.class, size) : this.f1901a.getOutputMinFrameDuration(i10, size);
    }

    @Override // androidx.camera.camera2.internal.compat.w0.a
    public Size[] getOutputSizes(int i10) {
        return i10 == 34 ? this.f1901a.getOutputSizes(SurfaceTexture.class) : this.f1901a.getOutputSizes(i10);
    }

    @Override // androidx.camera.camera2.internal.compat.w0.a
    public StreamConfigurationMap unwrap() {
        return this.f1901a;
    }

    @Override // androidx.camera.camera2.internal.compat.w0.a
    public <T> Size[] getOutputSizes(Class<T> cls) {
        return this.f1901a.getOutputSizes(cls);
    }
}
