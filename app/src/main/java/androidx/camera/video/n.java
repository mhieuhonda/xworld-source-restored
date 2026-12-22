package androidx.camera.video;

import android.util.Size;
import androidx.camera.core.e2;
import androidx.camera.video.w;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f3964a = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TreeMap f3965b = new TreeMap(new androidx.camera.core.impl.utils.f());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a3.h f3966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a3.h f3967d;

    public n(androidx.camera.core.impl.u1 u1Var, int i10) {
        for (w wVar : w.getSortedQualities()) {
            androidx.camera.core.impl.w1 w1VarB = b(wVar, u1Var, i10);
            if (w1VarB != null) {
                e2.d("CapabilitiesByQuality", "profiles = " + w1VarB);
                a3.h hVarC = c(w1VarB);
                if (hVarC == null) {
                    e2.w("CapabilitiesByQuality", "EncoderProfiles of quality " + wVar + " has no video validated profiles.");
                } else {
                    this.f3965b.put(hVarC.getDefaultVideoProfile().getResolution(), wVar);
                    this.f3964a.put(wVar, hVarC);
                }
            }
        }
        if (this.f3964a.isEmpty()) {
            e2.e("CapabilitiesByQuality", "No supported EncoderProfiles");
            this.f3967d = null;
            this.f3966c = null;
        } else {
            ArrayDeque arrayDeque = new ArrayDeque(this.f3964a.values());
            this.f3966c = (a3.h) arrayDeque.peekFirst();
            this.f3967d = (a3.h) arrayDeque.peekLast();
        }
    }

    public static void a(w wVar) {
        androidx.core.util.i.checkArgument(w.a(wVar), "Unknown quality: " + wVar);
    }

    public static boolean containsSupportedQuality(androidx.camera.core.impl.u1 u1Var, int i10) {
        return !new n(u1Var, i10).getSupportedQualities().isEmpty();
    }

    public final androidx.camera.core.impl.w1 b(w wVar, androidx.camera.core.impl.u1 u1Var, int i10) {
        androidx.core.util.i.checkState(wVar instanceof w.b, "Currently only support ConstantQuality");
        return u1Var.getAll(((w.b) wVar).getQualityValue(i10));
    }

    public final a3.h c(androidx.camera.core.impl.w1 w1Var) {
        if (w1Var.getVideoProfiles().isEmpty()) {
            return null;
        }
        return a3.h.from(w1Var);
    }

    public a3.h findNearestHigherSupportedEncoderProfilesFor(Size size) {
        w wVarFindNearestHigherSupportedQualityFor = findNearestHigherSupportedQualityFor(size);
        e2.d("CapabilitiesByQuality", "Using supported quality of " + wVarFindNearestHigherSupportedQualityFor + " for size " + size);
        if (wVarFindNearestHigherSupportedQualityFor == w.f4031a) {
            return null;
        }
        a3.h profiles = getProfiles(wVarFindNearestHigherSupportedQualityFor);
        if (profiles != null) {
            return profiles;
        }
        throw new AssertionError("Camera advertised available quality but did not produce EncoderProfiles for advertised quality.");
    }

    public w findNearestHigherSupportedQualityFor(Size size) {
        w wVar = (w) s2.c.findNearestHigherFor(size, this.f3965b);
        return wVar != null ? wVar : w.f4031a;
    }

    public a3.h getProfiles(w wVar) {
        a(wVar);
        return wVar == w.HIGHEST ? this.f3966c : wVar == w.LOWEST ? this.f3967d : (a3.h) this.f3964a.get(wVar);
    }

    public List<w> getSupportedQualities() {
        return new ArrayList(this.f3964a.keySet());
    }

    public boolean isQualitySupported(w wVar) {
        a(wVar);
        return getProfiles(wVar) != null;
    }
}
