package f3;

import androidx.camera.core.impl.g3;
import androidx.camera.core.impl.j0;
import androidx.camera.core.impl.u1;
import androidx.camera.core.impl.w1;
import androidx.camera.video.internal.compat.quirk.ExtraSupportedQualityQuirk;
import androidx.camera.video.internal.encoder.r1;
import androidx.core.util.i;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class c implements u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u1 f24643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map f24644b;

    public c(u1 u1Var, g3 g3Var, j0 j0Var, r1.a aVar) {
        this.f24643a = u1Var;
        List all = g3Var.getAll(ExtraSupportedQualityQuirk.class);
        if (all.isEmpty()) {
            return;
        }
        i.checkState(all.size() == 1);
        Map<Integer, w1> extraEncoderProfiles = ((ExtraSupportedQualityQuirk) all.get(0)).getExtraEncoderProfiles(j0Var, u1Var, aVar);
        if (extraEncoderProfiles != null) {
            this.f24644b = new HashMap(extraEncoderProfiles);
        }
    }

    private w1 a(int i10) {
        Map map = this.f24644b;
        return (map == null || !map.containsKey(Integer.valueOf(i10))) ? this.f24643a.getAll(i10) : (w1) this.f24644b.get(Integer.valueOf(i10));
    }

    @Override // androidx.camera.core.impl.u1
    public w1 getAll(int i10) {
        return a(i10);
    }

    @Override // androidx.camera.core.impl.u1
    public boolean hasProfile(int i10) {
        return a(i10) != null;
    }
}
