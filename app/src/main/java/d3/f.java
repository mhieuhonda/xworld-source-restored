package d3;

import android.util.Range;
import android.util.Size;
import androidx.camera.core.e2;
import androidx.camera.core.impl.Timebase;
import androidx.camera.core.impl.w1;
import androidx.camera.core.p0;
import androidx.camera.video.b2;
import androidx.camera.video.internal.encoder.o1;
import androidx.core.util.q;

/* JADX INFO: loaded from: classes.dex */
public class f implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Timebase f23854b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b2 f23855c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Size f23856d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w1.c f23857e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p0 f23858f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Range f23859g;

    public f(String str, Timebase timebase, b2 b2Var, Size size, w1.c cVar, p0 p0Var, Range<Integer> range) {
        this.f23853a = str;
        this.f23854b = timebase;
        this.f23855c = b2Var;
        this.f23856d = size;
        this.f23857e = cVar;
        this.f23858f = p0Var;
        this.f23859g = range;
    }

    @Override // androidx.core.util.q
    public o1 get() {
        b bVarB = d.b(this.f23855c, this.f23859g);
        e2.d("VidEncVdPrflRslvr", "Resolved VIDEO frame rates: Capture frame rate = " + bVarB.getCaptureRate() + "fps. Encode frame rate = " + bVarB.getEncodeRate() + "fps.");
        Range<Integer> bitrate = this.f23855c.getBitrate();
        e2.d("VidEncVdPrflRslvr", "Using resolved VIDEO bitrate from EncoderProfiles");
        int iScaleAndClampBitrate = d.scaleAndClampBitrate(this.f23857e.getBitrate(), this.f23858f.getBitDepth(), this.f23857e.getBitDepth(), bVarB.getEncodeRate(), this.f23857e.getFrameRate(), this.f23856d.getWidth(), this.f23857e.getWidth(), this.f23856d.getHeight(), this.f23857e.getHeight(), bitrate);
        int profile = this.f23857e.getProfile();
        return o1.builder().setMimeType(this.f23853a).setInputTimebase(this.f23854b).setResolution(this.f23856d).setBitrate(iScaleAndClampBitrate).setCaptureFrameRate(bVarB.getCaptureRate()).setEncodeFrameRate(bVarB.getEncodeRate()).setProfile(profile).setDataSpace(d.mimeAndProfileToEncoderDataSpace(this.f23853a, profile)).build();
    }
}
