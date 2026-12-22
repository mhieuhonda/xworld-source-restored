package f3;

import androidx.camera.core.impl.c3;
import androidx.camera.core.impl.g3;
import androidx.camera.core.impl.j0;
import androidx.camera.core.impl.u1;
import androidx.camera.core.impl.w1;
import androidx.camera.core.internal.compat.quirk.SurfaceProcessingQuirk;
import androidx.camera.video.internal.compat.quirk.VideoQualityQuirk;
import androidx.camera.video.w;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class e implements u1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Map f24648d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u1 f24649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j0 f24650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g3 f24651c;

    static {
        HashMap map = new HashMap();
        f24648d = map;
        map.put(1, w.HIGHEST);
        map.put(8, w.UHD);
        map.put(6, w.FHD);
        map.put(5, w.HD);
        map.put(4, w.SD);
        map.put(0, w.LOWEST);
    }

    public e(u1 u1Var, j0 j0Var, g3 g3Var) {
        this.f24649a = u1Var;
        this.f24650b = j0Var;
        this.f24651c = g3Var;
    }

    public static boolean b(c3 c3Var) {
        return (c3Var instanceof SurfaceProcessingQuirk) && ((SurfaceProcessingQuirk) c3Var).workaroundBySurfaceProcessing();
    }

    public final boolean a(int i10) {
        w wVar = (w) f24648d.get(Integer.valueOf(i10));
        if (wVar == null) {
            return true;
        }
        for (VideoQualityQuirk videoQualityQuirk : this.f24651c.getAll(VideoQualityQuirk.class)) {
            if (videoQualityQuirk != null && videoQualityQuirk.isProblematicVideoQuality(this.f24650b, wVar) && !b(videoQualityQuirk)) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.camera.core.impl.u1
    public w1 getAll(int i10) {
        if (hasProfile(i10)) {
            return this.f24649a.getAll(i10);
        }
        return null;
    }

    @Override // androidx.camera.core.impl.u1
    public boolean hasProfile(int i10) {
        return this.f24649a.hasProfile(i10) && a(i10);
    }
}
