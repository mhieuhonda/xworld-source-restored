package e3;

import androidx.camera.core.impl.w1;
import androidx.camera.core.p0;
import androidx.core.util.i;
import j$.util.Objects;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static final Map<Integer, Set<Integer>> DR_TO_VP_BIT_DEPTH_MAP;
    public static final Map<Integer, Set<Integer>> DR_TO_VP_FORMAT_MAP;
    public static final Map<Integer, Integer> VP_TO_DR_BIT_DEPTH;
    public static final Map<Integer, Integer> VP_TO_DR_FORMAT_MAP;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Map f24317a;

    static {
        HashMap map = new HashMap();
        DR_TO_VP_BIT_DEPTH_MAP = map;
        HashMap map2 = new HashMap();
        DR_TO_VP_FORMAT_MAP = map2;
        HashMap map3 = new HashMap();
        VP_TO_DR_BIT_DEPTH = map3;
        HashMap map4 = new HashMap();
        VP_TO_DR_FORMAT_MAP = map4;
        HashMap map5 = new HashMap();
        f24317a = map5;
        map.put(8, new HashSet(Collections.singletonList(8)));
        map.put(10, new HashSet(Collections.singletonList(10)));
        map.put(0, new HashSet(Arrays.asList(8, 10)));
        map2.put(0, new HashSet(Arrays.asList(0, 1, 2, 3, 4)));
        map2.put(1, new HashSet(Collections.singletonList(0)));
        map2.put(2, new HashSet(Arrays.asList(1, 2, 3, 4)));
        map2.put(3, new HashSet(Collections.singletonList(1)));
        map2.put(4, new HashSet(Collections.singletonList(2)));
        map2.put(5, new HashSet(Collections.singletonList(3)));
        map2.put(6, new HashSet(Collections.singletonList(4)));
        map3.put(8, 8);
        map3.put(10, 10);
        map4.put(0, 1);
        map4.put(1, 3);
        map4.put(2, 4);
        map4.put(3, 5);
        map4.put(4, 6);
        HashMap map6 = new HashMap();
        p0 p0Var = p0.SDR;
        map6.put(p0Var, 1);
        p0 p0Var2 = p0.HLG_10_BIT;
        map6.put(p0Var2, 2);
        p0 p0Var3 = p0.HDR10_10_BIT;
        map6.put(p0Var3, 4096);
        p0 p0Var4 = p0.HDR10_PLUS_10_BIT;
        map6.put(p0Var4, 8192);
        HashMap map7 = new HashMap();
        map7.put(p0Var, 1);
        map7.put(p0Var2, 2);
        map7.put(p0Var3, 4096);
        map7.put(p0Var4, 8192);
        HashMap map8 = new HashMap();
        map8.put(p0Var, 1);
        map8.put(p0Var2, 4);
        map8.put(p0Var3, 4096);
        map8.put(p0Var4, 16384);
        HashMap map9 = new HashMap();
        map9.put(p0.DOLBY_VISION_10_BIT, 256);
        map9.put(p0.DOLBY_VISION_8_BIT, 512);
        map5.put("video/hevc", map6);
        map5.put("video/av01", map7);
        map5.put("video/x-vnd.on2.vp9", map8);
        map5.put("video/dolby-vision", map9);
    }

    public static boolean a(int i10, p0 p0Var) {
        Set<Integer> set = DR_TO_VP_BIT_DEPTH_MAP.get(Integer.valueOf(p0Var.getBitDepth()));
        return set != null && set.contains(Integer.valueOf(i10));
    }

    public static boolean b(int i10, p0 p0Var) {
        Set<Integer> set = DR_TO_VP_FORMAT_MAP.get(Integer.valueOf(p0Var.getEncoding()));
        return set != null && set.contains(Integer.valueOf(i10));
    }

    public static int dynamicRangeToCodecProfileLevelForMime(String str, p0 p0Var) {
        Integer num;
        Map map = (Map) f24317a.get(str);
        if (map == null || (num = (Integer) map.get(p0Var)) == null) {
            return -1;
        }
        return num.intValue();
    }

    public static Set<Integer> dynamicRangeToVideoProfileBitDepth(p0 p0Var) {
        Set<Integer> set = DR_TO_VP_BIT_DEPTH_MAP.get(Integer.valueOf(p0Var.getBitDepth()));
        return set == null ? Collections.EMPTY_SET : set;
    }

    public static Set<Integer> dynamicRangeToVideoProfileHdrFormats(p0 p0Var) {
        Set<Integer> set = DR_TO_VP_FORMAT_MAP.get(Integer.valueOf(p0Var.getEncoding()));
        return set == null ? Collections.EMPTY_SET : set;
    }

    public static boolean isHdrSettingsMatched(w1.c cVar, p0 p0Var) {
        return a(cVar.getBitDepth(), p0Var) && b(cVar.getHdrFormat(), p0Var);
    }

    public static int videoProfileBitDepthToDynamicRangeBitDepth(int i10) {
        Map<Integer, Integer> map = VP_TO_DR_BIT_DEPTH;
        i.checkArgument(map.containsKey(Integer.valueOf(i10)));
        Integer num = map.get(Integer.valueOf(i10));
        Objects.requireNonNull(num);
        return num.intValue();
    }

    public static int videoProfileHdrFormatsToDynamicRangeEncoding(int i10) {
        Map<Integer, Integer> map = VP_TO_DR_FORMAT_MAP;
        i.checkArgument(map.containsKey(Integer.valueOf(i10)));
        Integer num = map.get(Integer.valueOf(i10));
        Objects.requireNonNull(num);
        return num.intValue();
    }
}
