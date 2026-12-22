package d3;

import android.util.Range;
import android.util.Size;
import androidx.camera.core.e2;
import androidx.camera.core.impl.Timebase;
import androidx.camera.core.p0;
import androidx.camera.video.b2;
import androidx.camera.video.internal.encoder.o1;
import androidx.core.util.q;

/* JADX INFO: loaded from: classes.dex */
public class e implements q {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Size f23846g = new Size(1280, 720);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Timebase f23848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b2 f23849c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Size f23850d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p0 f23851e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Range f23852f;

    public e(String str, Timebase timebase, b2 b2Var, Size size, p0 p0Var, Range<Integer> range) {
        this.f23847a = str;
        this.f23848b = timebase;
        this.f23849c = b2Var;
        this.f23850d = size;
        this.f23851e = p0Var;
        this.f23852f = range;
    }

    @Override // androidx.core.util.q
    public o1 get() {
        b bVarB = d.b(this.f23849c, this.f23852f);
        e2.d("VidEncCfgDefaultRslvr", "Resolved VIDEO frame rates: Capture frame rate = " + bVarB.getCaptureRate() + "fps. Encode frame rate = " + bVarB.getEncodeRate() + "fps.");
        Range<Integer> bitrate = this.f23849c.getBitrate();
        e2.d("VidEncCfgDefaultRslvr", "Using fallback VIDEO bitrate");
        int bitDepth = this.f23851e.getBitDepth();
        int encodeRate = bVarB.getEncodeRate();
        int width = this.f23850d.getWidth();
        Size size = f23846g;
        int iScaleAndClampBitrate = d.scaleAndClampBitrate(14000000, bitDepth, 8, encodeRate, 30, width, size.getWidth(), this.f23850d.getHeight(), size.getHeight(), bitrate);
        int iDynamicRangeToCodecProfileLevelForMime = e3.b.dynamicRangeToCodecProfileLevelForMime(this.f23847a, this.f23851e);
        return o1.builder().setMimeType(this.f23847a).setInputTimebase(this.f23848b).setResolution(this.f23850d).setBitrate(iScaleAndClampBitrate).setCaptureFrameRate(bVarB.getCaptureRate()).setEncodeFrameRate(bVarB.getEncodeRate()).setProfile(iDynamicRangeToCodecProfileLevelForMime).setDataSpace(d.mimeAndProfileToEncoderDataSpace(this.f23847a, iDynamicRangeToCodecProfileLevelForMime)).build();
    }
}
