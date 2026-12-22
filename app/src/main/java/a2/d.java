package a2;

import android.hardware.camera2.params.DynamicRangeProfiles;
import androidx.camera.core.p0;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Map f84a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map f85b;

    static {
        HashMap map = new HashMap();
        f84a = map;
        HashMap map2 = new HashMap();
        f85b = map2;
        p0 p0Var = p0.SDR;
        map.put(1L, p0Var);
        map2.put(p0Var, Collections.singletonList(1L));
        map.put(2L, p0.HLG_10_BIT);
        map2.put((p0) map.get(2L), Collections.singletonList(2L));
        p0 p0Var2 = p0.HDR10_10_BIT;
        map.put(4L, p0Var2);
        map2.put(p0Var2, Collections.singletonList(4L));
        p0 p0Var3 = p0.HDR10_PLUS_10_BIT;
        map.put(8L, p0Var3);
        map2.put(p0Var3, Collections.singletonList(8L));
        List listAsList = Arrays.asList(64L, 128L, 16L, 32L);
        Iterator it = listAsList.iterator();
        while (it.hasNext()) {
            f84a.put((Long) it.next(), p0.DOLBY_VISION_10_BIT);
        }
        f85b.put(p0.DOLBY_VISION_10_BIT, listAsList);
        List listAsList2 = Arrays.asList(1024L, 2048L, 256L, 512L);
        Iterator it2 = listAsList2.iterator();
        while (it2.hasNext()) {
            f84a.put((Long) it2.next(), p0.DOLBY_VISION_8_BIT);
        }
        f85b.put(p0.DOLBY_VISION_8_BIT, listAsList2);
    }

    public static Long dynamicRangeToFirstSupportedProfile(p0 p0Var, DynamicRangeProfiles dynamicRangeProfiles) {
        List<Long> list = (List) f85b.get(p0Var);
        if (list == null) {
            return null;
        }
        Set supportedProfiles = dynamicRangeProfiles.getSupportedProfiles();
        for (Long l10 : list) {
            if (supportedProfiles.contains(l10)) {
                return l10;
            }
        }
        return null;
    }

    public static p0 profileToDynamicRange(long j10) {
        return (p0) f84a.get(Long.valueOf(j10));
    }
}
