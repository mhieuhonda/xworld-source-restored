package androidx.camera.video.internal.compat.quirk;

import android.os.Build;
import android.util.Range;
import android.util.Size;
import androidx.camera.core.impl.c3;
import androidx.camera.core.impl.j0;
import androidx.camera.core.impl.u1;
import androidx.camera.core.impl.w1;
import androidx.camera.video.b2;
import androidx.camera.video.internal.encoder.r1;
import e3.c;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ExtraSupportedQualityQuirk implements c3 {
    public static Range b(w1.c cVar, r1.a aVar) {
        r1 r1VarFind = aVar.find(cVar.getMediaType());
        return r1VarFind != null ? r1VarFind.getSupportedBitrateRange() : b2.BITRATE_RANGE_AUTO;
    }

    private static boolean c() {
        return "motorola".equalsIgnoreCase(Build.BRAND) && "moto c".equalsIgnoreCase(Build.MODEL);
    }

    public static boolean d() {
        return c();
    }

    public final Map a(j0 j0Var, u1 u1Var, r1.a aVar) {
        w1 all;
        w1.c firstVideoProfile;
        if (!"1".equals(j0Var.getCameraId()) || u1Var.hasProfile(4) || (firstVideoProfile = c.getFirstVideoProfile((all = u1Var.getAll(1)))) == null) {
            return null;
        }
        Range rangeB = b(firstVideoProfile, aVar);
        Size size = s2.c.RESOLUTION_480P;
        w1.b bVarCreate = w1.b.create(all.getDefaultDurationSeconds(), all.getRecommendedFileFormat(), all.getAudioProfiles(), Collections.singletonList(c.deriveVideoProfile(firstVideoProfile, size, rangeB)));
        HashMap map = new HashMap();
        map.put(4, bVarCreate);
        if (s2.c.getArea(size) > s2.c.getArea(firstVideoProfile.getResolution())) {
            map.put(1, bVarCreate);
        }
        return map;
    }

    public Map<Integer, w1> getExtraEncoderProfiles(j0 j0Var, u1 u1Var, r1.a aVar) {
        return c() ? a(j0Var, u1Var, aVar) : Collections.EMPTY_MAP;
    }
}
