package f3;

import android.util.Range;
import android.util.Size;
import androidx.camera.core.e2;
import androidx.camera.video.internal.compat.quirk.MediaCodecInfoReportIncorrectInfoQuirk;
import androidx.camera.video.internal.encoder.q1;
import androidx.camera.video.internal.encoder.r1;
import androidx.core.util.i;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class f implements r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r1 f24652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Range f24653b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Range f24654c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f24655d;

    public f(r1 r1Var) {
        HashSet hashSet = new HashSet();
        this.f24655d = hashSet;
        this.f24652a = r1Var;
        int widthAlignment = r1Var.getWidthAlignment();
        this.f24653b = Range.create(Integer.valueOf(widthAlignment), Integer.valueOf(((int) Math.ceil(4096.0d / ((double) widthAlignment))) * widthAlignment));
        int heightAlignment = r1Var.getHeightAlignment();
        this.f24654c = Range.create(Integer.valueOf(heightAlignment), Integer.valueOf(((int) Math.ceil(2160.0d / ((double) heightAlignment))) * heightAlignment));
        hashSet.addAll(MediaCodecInfoReportIncorrectInfoQuirk.getExtraSupportedSizes());
    }

    public static r1 from(r1 r1Var, Size size) {
        if (!(r1Var instanceof f)) {
            if (c3.c.get(MediaCodecInfoReportIncorrectInfoQuirk.class) != null) {
                r1Var = new f(r1Var);
            } else if (size != null && !r1Var.isSizeSupportedAllowSwapping(size.getWidth(), size.getHeight())) {
                e2.w("VideoEncoderInfoWrapper", String.format("Detected that the device does not support a size %s that should be valid in widths/heights = %s/%s", size, r1Var.getSupportedWidths(), r1Var.getSupportedHeights()));
                r1Var = new f(r1Var);
            }
        }
        if (size != null && (r1Var instanceof f)) {
            ((f) r1Var).a(size);
        }
        return r1Var;
    }

    public final void a(Size size) {
        this.f24655d.add(size);
    }

    @Override // androidx.camera.video.internal.encoder.r1
    public boolean canSwapWidthHeight() {
        return this.f24652a.canSwapWidthHeight();
    }

    @Override // androidx.camera.video.internal.encoder.r1
    public int getHeightAlignment() {
        return this.f24652a.getHeightAlignment();
    }

    @Override // androidx.camera.video.internal.encoder.r1, androidx.camera.video.internal.encoder.f1
    public String getName() {
        return this.f24652a.getName();
    }

    @Override // androidx.camera.video.internal.encoder.r1
    public Range<Integer> getSupportedBitrateRange() {
        return this.f24652a.getSupportedBitrateRange();
    }

    @Override // androidx.camera.video.internal.encoder.r1
    public Range<Integer> getSupportedHeights() {
        return this.f24654c;
    }

    @Override // androidx.camera.video.internal.encoder.r1
    public Range<Integer> getSupportedHeightsFor(int i10) {
        i.checkArgument(this.f24653b.contains(Integer.valueOf(i10)) && i10 % this.f24652a.getWidthAlignment() == 0, "Not supported width: " + i10 + " which is not in " + this.f24653b + " or can not be divided by alignment " + this.f24652a.getWidthAlignment());
        return this.f24654c;
    }

    @Override // androidx.camera.video.internal.encoder.r1
    public Range<Integer> getSupportedWidths() {
        return this.f24653b;
    }

    @Override // androidx.camera.video.internal.encoder.r1
    public Range<Integer> getSupportedWidthsFor(int i10) {
        i.checkArgument(this.f24654c.contains(Integer.valueOf(i10)) && i10 % this.f24652a.getHeightAlignment() == 0, "Not supported height: " + i10 + " which is not in " + this.f24654c + " or can not be divided by alignment " + this.f24652a.getHeightAlignment());
        return this.f24653b;
    }

    @Override // androidx.camera.video.internal.encoder.r1
    public int getWidthAlignment() {
        return this.f24652a.getWidthAlignment();
    }

    @Override // androidx.camera.video.internal.encoder.r1
    public boolean isSizeSupported(int i10, int i11) {
        if (this.f24652a.isSizeSupported(i10, i11)) {
            return true;
        }
        for (Size size : this.f24655d) {
            if (size.getWidth() == i10 && size.getHeight() == i11) {
                return true;
            }
        }
        return this.f24653b.contains(Integer.valueOf(i10)) && this.f24654c.contains(Integer.valueOf(i11)) && i10 % this.f24652a.getWidthAlignment() == 0 && i11 % this.f24652a.getHeightAlignment() == 0;
    }

    @Override // androidx.camera.video.internal.encoder.r1
    public /* bridge */ /* synthetic */ boolean isSizeSupportedAllowSwapping(int i10, int i11) {
        return q1.a(this, i10, i11);
    }
}
