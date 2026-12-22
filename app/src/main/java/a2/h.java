package a2;

import a2.f;
import android.hardware.camera2.params.DynamicRangeProfiles;
import androidx.camera.core.p0;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class h implements f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f88a = new f(new h());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set f89b = Collections.singleton(p0.SDR);

    @Override // a2.f.a
    public Set<p0> getDynamicRangeCaptureRequestConstraints(p0 p0Var) {
        androidx.core.util.i.checkArgument(p0.SDR.equals(p0Var), "DynamicRange is not supported: " + p0Var);
        return f89b;
    }

    @Override // a2.f.a
    public Set<p0> getSupportedDynamicRanges() {
        return f89b;
    }

    @Override // a2.f.a
    public boolean isExtraLatencyPresent(p0 p0Var) {
        androidx.core.util.i.checkArgument(p0.SDR.equals(p0Var), "DynamicRange is not supported: " + p0Var);
        return false;
    }

    @Override // a2.f.a
    public DynamicRangeProfiles unwrap() {
        return null;
    }
}
