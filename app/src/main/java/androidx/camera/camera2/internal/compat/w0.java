package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Range;
import android.util.Size;
import androidx.camera.core.e2;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f1893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c2.n f1894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f1895c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f1896d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f1897e = new HashMap();

    public interface a {
        Size[] getHighResolutionOutputSizes(int i10);

        Range<Integer>[] getHighSpeedVideoFpsRanges();

        Range<Integer>[] getHighSpeedVideoFpsRangesFor(Size size) throws IllegalArgumentException;

        Size[] getHighSpeedVideoSizes();

        Size[] getHighSpeedVideoSizesFor(Range<Integer> range) throws IllegalArgumentException;

        int[] getOutputFormats();

        long getOutputMinFrameDuration(int i10, Size size);

        Size[] getOutputSizes(int i10);

        <T> Size[] getOutputSizes(Class<T> cls);

        StreamConfigurationMap unwrap();
    }

    public w0(StreamConfigurationMap streamConfigurationMap, c2.n nVar) {
        this.f1893a = new x0(streamConfigurationMap);
        this.f1894b = nVar;
    }

    public static w0 a(StreamConfigurationMap streamConfigurationMap, c2.n nVar) {
        return new w0(streamConfigurationMap, nVar);
    }

    public Size[] getHighResolutionOutputSizes(int i10) {
        if (this.f1896d.containsKey(Integer.valueOf(i10))) {
            if (((Size[]) this.f1896d.get(Integer.valueOf(i10))) == null) {
                return null;
            }
            return (Size[]) ((Size[]) this.f1896d.get(Integer.valueOf(i10))).clone();
        }
        Size[] highResolutionOutputSizes = this.f1893a.getHighResolutionOutputSizes(i10);
        if (highResolutionOutputSizes != null && highResolutionOutputSizes.length > 0) {
            highResolutionOutputSizes = this.f1894b.applyQuirks(highResolutionOutputSizes, i10);
        }
        this.f1896d.put(Integer.valueOf(i10), highResolutionOutputSizes);
        if (highResolutionOutputSizes != null) {
            return (Size[]) highResolutionOutputSizes.clone();
        }
        return null;
    }

    public Range<Integer>[] getHighSpeedVideoFpsRanges() {
        return this.f1893a.getHighSpeedVideoFpsRanges();
    }

    public Range<Integer>[] getHighSpeedVideoFpsRangesFor(Size size) throws IllegalArgumentException {
        return this.f1893a.getHighSpeedVideoFpsRangesFor(size);
    }

    public Size[] getHighSpeedVideoSizes() {
        return this.f1893a.getHighSpeedVideoSizes();
    }

    public Size[] getHighSpeedVideoSizesFor(Range<Integer> range) throws IllegalArgumentException {
        return this.f1893a.getHighSpeedVideoSizesFor(range);
    }

    public int[] getOutputFormats() {
        int[] outputFormats = this.f1893a.getOutputFormats();
        if (outputFormats == null) {
            return null;
        }
        return (int[]) outputFormats.clone();
    }

    public long getOutputMinFrameDuration(int i10, Size size) {
        try {
            return this.f1893a.getOutputMinFrameDuration(i10, size);
        } catch (RuntimeException e10) {
            e2.w("StreamConfigurationMapCompat", "Failed to get min frame duration for format = " + i10 + " and size = " + size, e10);
            return 0L;
        }
    }

    public Size[] getOutputSizes(int i10) {
        Size[] outputSizes = null;
        if (this.f1895c.containsKey(Integer.valueOf(i10))) {
            if (((Size[]) this.f1895c.get(Integer.valueOf(i10))) == null) {
                return null;
            }
            return (Size[]) ((Size[]) this.f1895c.get(Integer.valueOf(i10))).clone();
        }
        try {
            outputSizes = this.f1893a.getOutputSizes(i10);
        } catch (Throwable th2) {
            e2.w("StreamConfigurationMapCompat", "Failed to get output sizes for " + i10, th2);
        }
        if (outputSizes != null && outputSizes.length != 0) {
            Size[] sizeArrApplyQuirks = this.f1894b.applyQuirks(outputSizes, i10);
            this.f1895c.put(Integer.valueOf(i10), sizeArrApplyQuirks);
            return (Size[]) sizeArrApplyQuirks.clone();
        }
        e2.w("StreamConfigurationMapCompat", "Retrieved output sizes array is null or empty for format " + i10);
        return outputSizes;
    }

    public StreamConfigurationMap toStreamConfigurationMap() {
        return this.f1893a.unwrap();
    }

    public <T> Size[] getOutputSizes(Class<T> cls) {
        Size[] outputSizes = null;
        if (this.f1897e.containsKey(cls)) {
            if (((Size[]) this.f1897e.get(cls)) == null) {
                return null;
            }
            return (Size[]) ((Size[]) this.f1897e.get(cls)).clone();
        }
        try {
            outputSizes = this.f1893a.getOutputSizes(cls);
        } catch (Throwable th2) {
            e2.w("StreamConfigurationMapCompat", "Fail to get output sizes for " + cls, th2);
        }
        if (outputSizes != null && outputSizes.length != 0) {
            Size[] sizeArrApplyQuirks = this.f1894b.applyQuirks(outputSizes, cls);
            this.f1897e.put(cls, sizeArrApplyQuirks);
            return (Size[]) sizeArrApplyQuirks.clone();
        }
        e2.w("StreamConfigurationMapCompat", "Retrieved output sizes array is null or empty for class " + cls);
        return outputSizes;
    }
}
