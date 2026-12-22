package androidx.camera.camera2.internal;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.CamcorderProfile;
import android.media.MediaRecorder;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.StreamUseCase;
import androidx.camera.core.impl.SurfaceConfig;
import androidx.camera.core.impl.o3;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.UnsafeLazyImpl;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final class SupportedSurfaceCombination {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final v3 f1673B;
    public final w4 C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final androidx.camera.core.featuregroup.impl.a f1674D;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f1685k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final g f1686l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final androidx.camera.camera2.internal.compat.d0 f1687m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final c2.f f1688n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f1689o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f1690p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f1691q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f1692r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f1693s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f1694t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f1695u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f1696v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public androidx.camera.core.impl.q3 f1697w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final u3 f1699y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f1675a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f1676b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f1677c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f1678d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f1679e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f1680f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Map f1681g = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f1682h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f1683i = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f1684j = new ArrayList();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public List f1698x = new ArrayList();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final c2.y f1700z = new c2.y();
    public final c2.u A = new c2.u();

    public enum CheckingMethod {
        WITHOUT_FEATURE_COMBO,
        WITH_FEATURE_COMBO,
        WITHOUT_FEATURE_COMBO_FIRST_AND_THEN_WITH_IT
    }

    public static class a {
        public static Size[] a(StreamConfigurationMap streamConfigurationMap, int i10) {
            return streamConfigurationMap.getHighResolutionOutputSizes(i10);
        }
    }

    public static abstract class b {
        public static b f(List list, List list2, int i10, int i11, int i12) {
            return new e(list, list2, i10, i11, i12);
        }

        public abstract List a();

        public abstract List b();

        public abstract int c();

        public abstract int d();

        public abstract int e();
    }

    public static abstract class c {
        public static c j(int i10, boolean z10, int i11, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, Range range, boolean z16) {
            return new f(i10, z10, i11, z11, z12, z13, z14, z15, range, z16);
        }

        public abstract int a();

        public abstract int b();

        public abstract Range c();

        public abstract boolean d();

        public abstract boolean e();

        public abstract boolean f();

        public abstract boolean g();

        public abstract boolean h();

        public abstract boolean i();

        public abstract boolean k();
    }

    public SupportedSurfaceCombination(Context context, String str, androidx.camera.camera2.internal.compat.q0 q0Var, g gVar, androidx.camera.core.featuregroup.impl.a aVar) throws CameraUnavailableException {
        this.f1690p = false;
        this.f1691q = false;
        this.f1694t = false;
        this.f1695u = false;
        String str2 = (String) androidx.core.util.i.checkNotNull(str);
        this.f1685k = str2;
        this.f1686l = (g) androidx.core.util.i.checkNotNull(gVar);
        this.f1688n = new c2.f();
        this.f1699y = u3.getInstance(context);
        try {
            androidx.camera.camera2.internal.compat.d0 cameraCharacteristicsCompat = q0Var.getCameraCharacteristicsCompat(str2);
            this.f1687m = cameraCharacteristicsCompat;
            Integer num = (Integer) cameraCharacteristicsCompat.get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
            this.f1689o = num != null ? num.intValue() : 2;
            int[] iArr = (int[]) cameraCharacteristicsCompat.get(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
            if (iArr != null) {
                for (int i10 : iArr) {
                    if (i10 == 3) {
                        this.f1690p = true;
                    } else if (i10 == 6) {
                        this.f1691q = true;
                    } else if (Build.VERSION.SDK_INT >= 31 && i10 == 16) {
                        this.f1694t = true;
                    } else if (i10 == 1) {
                        this.f1695u = true;
                    }
                }
            }
            v3 v3Var = new v3(this.f1687m);
            this.f1673B = v3Var;
            this.C = new w4(this.f1687m);
            q();
            if (this.f1694t) {
                t();
            }
            boolean zHasSystemFeature = context.getPackageManager().hasSystemFeature("android.hardware.camera.concurrent");
            this.f1692r = zHasSystemFeature;
            if (zHasSystemFeature) {
                l();
            }
            if (v3Var.d()) {
                k();
            }
            boolean zIsStreamUseCaseSupported = l5.isStreamUseCaseSupported(this.f1687m);
            this.f1693s = zIsStreamUseCaseSupported;
            if (zIsStreamUseCaseSupported) {
                p();
            }
            boolean zIsPreviewStabilizationSupported = j6.isPreviewStabilizationSupported(this.f1687m);
            this.f1696v = zIsPreviewStabilizationSupported;
            if (zIsPreviewStabilizationSupported) {
                o();
            }
            r();
            d();
            this.f1674D = aVar;
        } catch (CameraAccessExceptionCompat e10) {
            throw c3.createFrom(e10);
        }
    }

    public static Size[] D(StreamConfigurationMap streamConfigurationMap, int i10, Rational rational) {
        Size[] outputSizes;
        try {
            outputSizes = i10 == 34 ? streamConfigurationMap.getOutputSizes(SurfaceTexture.class) : streamConfigurationMap.getOutputSizes(i10);
        } catch (Throwable unused) {
            outputSizes = null;
        }
        if (outputSizes == null || outputSizes.length == 0) {
            return null;
        }
        if (rational == null) {
            return outputSizes;
        }
        ArrayList arrayList = new ArrayList();
        for (Size size : outputSizes) {
            if (androidx.camera.core.impl.utils.a.hasMatchingAspectRatio(size, rational)) {
                arrayList.add(size);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return (Size[]) arrayList.toArray(new Size[0]);
    }

    public static int E(Range range, Range range2) {
        androidx.core.util.i.checkState((range.contains((Integer) range2.getUpper()) || range.contains((Integer) range2.getLower())) ? false : true, "Ranges must not intersect");
        return ((Integer) range.getLower()).intValue() > ((Integer) range2.getUpper()).intValue() ? ((Integer) range.getLower()).intValue() - ((Integer) range2.getUpper()).intValue() : ((Integer) range2.getLower()).intValue() - ((Integer) range.getUpper()).intValue();
    }

    public static int F(Range range) {
        return (((Integer) range.getUpper()).intValue() - ((Integer) range.getLower()).intValue()) + 1;
    }

    public static int J(Map map) {
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            if (((androidx.camera.core.p0) it.next()).getBitDepth() == 10) {
                return 10;
            }
        }
        return 8;
    }

    public static List R(List list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int surfaceOccupancyPriority = ((androidx.camera.core.impl.b4) it.next()).getSurfaceOccupancyPriority(0);
            if (!arrayList2.contains(Integer.valueOf(surfaceOccupancyPriority))) {
                arrayList2.add(Integer.valueOf(surfaceOccupancyPriority));
            }
        }
        Collections.sort(arrayList2);
        Collections.reverse(arrayList2);
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            int iIntValue = ((Integer) it2.next()).intValue();
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                androidx.camera.core.impl.b4 b4Var = (androidx.camera.core.impl.b4) it3.next();
                if (iIntValue == b4Var.getSurfaceOccupancyPriority(0)) {
                    arrayList.add(Integer.valueOf(list.indexOf(b4Var)));
                }
            }
        }
        return arrayList;
    }

    public static boolean S(int i10, Range range, int i11) {
        return androidx.camera.core.impl.o3.FRAME_RATE_RANGE_UNSPECIFIED.equals(range) || i11 >= i10 || i11 >= ((Integer) range.getUpper()).intValue();
    }

    public static boolean U(List list, Map map) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((androidx.camera.core.impl.f) it.next()).getImageFormat() == 4101) {
                return true;
            }
        }
        Iterator it2 = map.keySet().iterator();
        while (it2.hasNext()) {
            if (((androidx.camera.core.impl.b4) it2.next()).getInputFormat() == 4101) {
                return true;
            }
        }
        return false;
    }

    public static Range f(Range range, Range range2, Range range3) {
        double dF = F(range2.intersect(range));
        double dF2 = F(range3.intersect(range));
        double dF3 = dF2 / ((double) F(range3));
        double dF4 = dF / ((double) F(range2));
        return (dF2 <= dF ? dF2 != dF ? dF4 >= 0.5d || dF3 <= dF4 : dF3 <= dF4 && (dF3 != dF4 || ((Integer) range3.getLower()).intValue() <= ((Integer) range2.getLower()).intValue()) : dF3 < 0.5d && dF3 < dF4) ? range2 : range3;
    }

    public final Size A(StreamConfigurationMap streamConfigurationMap, int i10, boolean z10, Rational rational) {
        Size[] sizeArrA;
        Size[] sizeArrD = D(streamConfigurationMap, i10, rational);
        if (sizeArrD == null || sizeArrD.length == 0) {
            return null;
        }
        androidx.camera.core.impl.utils.f fVar = new androidx.camera.core.impl.utils.f();
        Size size = (Size) Collections.max(Arrays.asList(sizeArrD), fVar);
        Size size2 = s2.c.RESOLUTION_ZERO;
        if (z10 && (sizeArrA = a.a(streamConfigurationMap, i10)) != null && sizeArrA.length > 0) {
            size2 = (Size) Collections.max(Arrays.asList(sizeArrA), fVar);
        }
        return (Size) Collections.max(Arrays.asList(size, size2), fVar);
    }

    public final int B(List list, boolean z10) {
        Iterator it = list.iterator();
        int iO = Integer.MAX_VALUE;
        while (it.hasNext()) {
            androidx.camera.core.impl.f fVar = (androidx.camera.core.impl.f) it.next();
            iO = O(iO, fVar.getImageFormat(), fVar.getSize(), z10);
        }
        return iO;
    }

    public List C(c cVar, List list, Map map, Map map2) {
        if (!l5.shouldUseStreamUseCase(cVar)) {
            return null;
        }
        Iterator it = this.f1684j.iterator();
        while (it.hasNext()) {
            final List<SurfaceConfig> orderedSupportedSurfaceConfigList = ((androidx.camera.core.impl.p3) it.next()).getOrderedSupportedSurfaceConfigList(list);
            if (orderedSupportedSurfaceConfigList != null) {
                boolean zAreCaptureTypesEligible = l5.areCaptureTypesEligible(map, map2, orderedSupportedSurfaceConfigList);
                UnsafeLazyImpl unsafeLazyImpl = new UnsafeLazyImpl(new Function0() { // from class: androidx.camera.camera2.internal.n5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(l5.areStreamUseCasesAvailableForSurfaceConfigs(this.f2119a.f1687m, orderedSupportedSurfaceConfigList));
                    }
                });
                if (zAreCaptureTypesEligible && ((Boolean) unsafeLazyImpl.getValue()).booleanValue()) {
                    return orderedSupportedSurfaceConfigList;
                }
            }
        }
        return null;
    }

    public final Size G() {
        try {
            Size sizeH = H(Integer.parseInt(this.f1685k));
            if (sizeH != null) {
                return sizeH;
            }
        } catch (NumberFormatException unused) {
        }
        Size sizeI = I();
        return sizeI != null ? sizeI : s2.c.RESOLUTION_480P;
    }

    public final Size H(int i10) {
        CamcorderProfile camcorderProfile;
        int[] iArr = {1, 13, 10, 8, 12, 6, 5, 4};
        for (int i11 = 0; i11 < 8; i11++) {
            int i12 = iArr[i11];
            if (this.f1686l.hasProfile(i10, i12) && (camcorderProfile = this.f1686l.get(i10, i12)) != null) {
                return new Size(camcorderProfile.videoFrameWidth, camcorderProfile.videoFrameHeight);
            }
        }
        return null;
    }

    public final Size I() {
        Size[] outputSizes;
        try {
            outputSizes = this.f1687m.getStreamConfigurationMapCompat().toStreamConfigurationMap().getOutputSizes(MediaRecorder.class);
        } catch (Throwable unused) {
            outputSizes = null;
        }
        if (outputSizes == null) {
            return null;
        }
        Arrays.sort(outputSizes, new androidx.camera.core.impl.utils.f(true));
        for (Size size : outputSizes) {
            int width = size.getWidth();
            Size size2 = s2.c.RESOLUTION_1080P;
            if (width <= size2.getWidth() && size.getHeight() <= size2.getHeight()) {
                return size;
            }
        }
        return null;
    }

    public androidx.camera.core.impl.r3 K(int i10, List list, Map map, boolean z10, boolean z11, boolean z12, boolean z13) {
        boolean zT;
        Range<Integer> rangeN;
        X();
        boolean zIsHighSpeedOn = w4.isHighSpeedOn(list, map.keySet());
        Map mapFilterCommonSupportedSizes = zIsHighSpeedOn ? this.C.filterCommonSupportedSizes(map) : map;
        ArrayList arrayList = new ArrayList(mapFilterCommonSupportedSizes.keySet());
        List listR = R(arrayList);
        Map mapG = this.f1673B.g(list, arrayList, listR);
        androidx.camera.core.e2.d("SupportedSurfaceCombination", "resolvedDynamicRanges = " + mapG);
        boolean zU = U(list, mapFilterCommonSupportedSizes);
        if (z13) {
            rangeN = androidx.camera.core.impl.o3.FRAME_RATE_RANGE_UNSPECIFIED;
            zT = false;
        } else {
            zT = T(list, arrayList);
            rangeN = N(list, arrayList, listR, zT);
        }
        Range<Integer> range = rangeN;
        boolean z14 = zT;
        if (z10 && !this.f1696v && z12) {
            throw new IllegalArgumentException("Preview stabilization is not supported by the camera.");
        }
        return Y(w(mapG.values(), range, z10, zU, z12), h(i10, z11, mapG, z10, zU, zIsHighSpeedOn, z12, false, range, z14), list, mapFilterCommonSupportedSizes, arrayList, listR, mapG, z13);
    }

    public final List L(c cVar) {
        if (this.f1681g.containsKey(cVar)) {
            return (List) this.f1681g.get(cVar);
        }
        List arrayList = new ArrayList();
        if (cVar.k()) {
            if (this.f1680f.isEmpty()) {
                m();
            }
            arrayList.addAll(this.f1680f);
        } else if (cVar.i()) {
            if (this.f1683i.isEmpty()) {
                s();
            }
            if (cVar.a() == 0) {
                arrayList.addAll(this.f1683i);
            }
        } else if (cVar.f()) {
            if (this.f1679e.isEmpty()) {
                n();
            }
            arrayList.addAll(this.f1679e);
        } else if (cVar.b() == 8) {
            int iA = cVar.a();
            if (iA == 1) {
                arrayList = this.f1677c;
            } else if (iA != 2) {
                arrayList.addAll(cVar.g() ? this.f1678d : this.f1675a);
            } else {
                arrayList.addAll(this.f1676b);
                arrayList.addAll(this.f1675a);
            }
        } else if (cVar.b() == 10 && cVar.a() == 0) {
            arrayList.addAll(this.f1682h);
        }
        this.f1681g.put(cVar, arrayList);
        return arrayList;
    }

    public final Pair M(c cVar, List list, List list2, List list3, List list4, int i10, Map map, Map map2) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            androidx.camera.core.impl.f fVar = (androidx.camera.core.impl.f) it.next();
            arrayList.add(fVar.getSurfaceConfig());
            if (map != null) {
                map.put(Integer.valueOf(arrayList.size() - 1), fVar);
            }
        }
        for (int i11 = 0; i11 < list2.size(); i11++) {
            Size size = (Size) list2.get(i11);
            androidx.camera.core.impl.b4 b4Var = (androidx.camera.core.impl.b4) list3.get(((Integer) list4.get(i11)).intValue());
            int inputFormat = b4Var.getInputFormat();
            arrayList.add(SurfaceConfig.transformSurfaceConfig(inputFormat, size, P(inputFormat), cVar.a(), cVar.k() ? SurfaceConfig.ConfigSource.FEATURE_COMBINATION_TABLE : SurfaceConfig.ConfigSource.CAPTURE_SESSION_TABLES, b4Var.getStreamUseCase()));
            if (map2 != null) {
                map2.put(Integer.valueOf(arrayList.size() - 1), b4Var);
            }
            i10 = O(i10, b4Var.getInputFormat(), size, cVar.f());
        }
        return new Pair(arrayList, Integer.valueOf(i10));
    }

    public final Range N(List list, List list2, List list3, boolean z10) {
        Range<Integer> rangeQ = androidx.camera.core.impl.o3.FRAME_RATE_RANGE_UNSPECIFIED;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            rangeQ = Q(((androidx.camera.core.impl.f) it.next()).getTargetFrameRate(), rangeQ, z10);
        }
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            Range<Integer> targetFrameRate = ((androidx.camera.core.impl.b4) list2.get(((Integer) it2.next()).intValue())).getTargetFrameRate(androidx.camera.core.impl.o3.FRAME_RATE_RANGE_UNSPECIFIED);
            Objects.requireNonNull(targetFrameRate);
            rangeQ = Q(targetFrameRate, rangeQ, z10);
        }
        return rangeQ;
    }

    public final int O(int i10, int i11, Size size, boolean z10) {
        return Math.min(i10, y(i11, size, z10));
    }

    public androidx.camera.core.impl.q3 P(int i10) {
        if (!this.f1698x.contains(Integer.valueOf(i10))) {
            c0(this.f1697w.getS720pSizeMap(), s2.c.RESOLUTION_720P, i10);
            c0(this.f1697w.getS1440pSizeMap(), s2.c.RESOLUTION_1440P, i10);
            b0(this.f1697w.getMaximumSizeMap(), i10, null);
            b0(this.f1697w.getMaximum4x3SizeMap(), i10, androidx.camera.core.impl.utils.a.ASPECT_RATIO_4_3);
            b0(this.f1697w.getMaximum16x9SizeMap(), i10, androidx.camera.core.impl.utils.a.ASPECT_RATIO_16_9);
            d0(this.f1697w.getUltraMaximumSizeMap(), i10);
            this.f1698x.add(Integer.valueOf(i10));
        }
        return this.f1697w;
    }

    public final Range Q(Range range, Range range2, boolean z10) {
        Range<Integer> range3 = androidx.camera.core.impl.o3.FRAME_RATE_RANGE_UNSPECIFIED;
        if (range3.equals(range2) && range3.equals(range)) {
            return range3;
        }
        if (range3.equals(range2)) {
            return range;
        }
        if (range3.equals(range)) {
            return range2;
        }
        if (z10) {
            androidx.core.util.i.checkState(range == range2, "All targetFrameRate should be the same if strict fps is required");
            return range;
        }
        try {
            return range2.intersect(range);
        } catch (IllegalArgumentException unused) {
            return range2;
        }
    }

    public final boolean T(List list, List list2) {
        Iterator it = list.iterator();
        Boolean boolValueOf = null;
        while (it.hasNext()) {
            boolValueOf = Boolean.valueOf(v(((androidx.camera.core.impl.f) it.next()).isStrictFrameRateRequired(), boolValueOf));
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            boolValueOf = Boolean.valueOf(v(((androidx.camera.core.impl.b4) it2.next()).isStrictFrameRateRequired(), boolValueOf));
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    public final boolean V(c cVar, List list, Map map) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((androidx.camera.core.impl.f) it.next()).getSurfaceConfig());
        }
        androidx.camera.core.impl.utils.f fVar = new androidx.camera.core.impl.utils.f();
        for (androidx.camera.core.impl.b4 b4Var : map.keySet()) {
            List list2 = (List) map.get(b4Var);
            androidx.core.util.i.checkArgument((list2 == null || list2.isEmpty()) ? false : true, "No available output size is found for " + b4Var + v8.a.JWT_DELIMITER);
            Size size = (Size) Collections.min(list2, fVar);
            int inputFormat = b4Var.getInputFormat();
            arrayList.add(SurfaceConfig.transformSurfaceConfig(inputFormat, size, P(inputFormat), cVar.a(), SurfaceConfig.ConfigSource.CAPTURE_SESSION_TABLES, b4Var.getStreamUseCase()));
        }
        Map map2 = Collections.EMPTY_MAP;
        List list3 = Collections.EMPTY_LIST;
        return e(cVar, arrayList, map2, list3, list3);
    }

    public final void W(c cVar, Range range, Size size, int i10, StreamUseCase streamUseCase, boolean z10, Map map, List list) {
        SurfaceConfig.ConfigSize configSize = SurfaceConfig.transformSurfaceConfig(i10, size, P(i10), cVar.a(), cVar.k() ? SurfaceConfig.ConfigSource.FEATURE_COMBINATION_TABLE : SurfaceConfig.ConfigSource.CAPTURE_SESSION_TABLES, streamUseCase).getConfigSize();
        Range<Integer> range2 = androidx.camera.core.impl.o3.FRAME_RATE_RANGE_UNSPECIFIED;
        int iY = (!range2.equals(range) || z10) ? y(i10, size, cVar.f()) : Integer.MAX_VALUE;
        if (cVar.e()) {
            if (configSize == SurfaceConfig.ConfigSize.NOT_SUPPORT) {
                return;
            }
            if (!range2.equals(range) && iY < ((Integer) range.getUpper()).intValue()) {
                return;
            }
        }
        Set hashSet = (Set) map.get(configSize);
        if (hashSet == null) {
            hashSet = new HashSet();
            map.put(configSize, hashSet);
        }
        if (hashSet.contains(Integer.valueOf(iY))) {
            return;
        }
        list.add(size);
        hashSet.add(Integer.valueOf(iY));
    }

    public final void X() {
        this.f1699y.e();
        if (this.f1697w == null) {
            r();
        } else {
            this.f1697w = androidx.camera.core.impl.q3.create(this.f1697w.getAnalysisSize(), this.f1697w.getS720pSizeMap(), this.f1699y.d(), this.f1697w.getS1440pSizeMap(), this.f1697w.getRecordSize(), this.f1697w.getMaximumSizeMap(), this.f1697w.getMaximum4x3SizeMap(), this.f1697w.getMaximum16x9SizeMap(), this.f1697w.getUltraMaximumSizeMap());
        }
    }

    public final androidx.camera.core.impl.r3 Y(CheckingMethod checkingMethod, c cVar, List list, Map map, List list2, List list3, Map map2, boolean z10) {
        androidx.camera.core.e2.d("SupportedSurfaceCombination", "resolveSpecsByCheckingMethod: checkingMethod = " + checkingMethod);
        int iOrdinal = checkingMethod.ordinal();
        if (iOrdinal == 1) {
            return Z(h(cVar.a(), cVar.d(), map2, cVar.g(), cVar.i(), cVar.f(), cVar.e(), true, cVar.c(), cVar.h()), list, map, list2, list3, map2, z10);
        }
        if (iOrdinal != 2) {
            return Z(cVar, list, map, list2, list3, map2, z10);
        }
        try {
            return Z(cVar, list, map, list2, list3, map2, z10);
        } catch (IllegalArgumentException e10) {
            androidx.camera.core.e2.d("SupportedSurfaceCombination", "Failed to find a supported combination without feature combo, trying again with feature combo", e10);
            return Z(h(cVar.a(), cVar.d(), map2, cVar.g(), cVar.i(), cVar.f(), cVar.e(), true, cVar.c(), cVar.h()), list, map, list2, list3, map2, z10);
        }
    }

    public final androidx.camera.core.impl.r3 Z(c cVar, List list, Map map, List list2, List list3, Map map2, boolean z10) {
        HashMap map3;
        HashMap map4;
        int i10;
        int i11;
        List list4 = list;
        List list5 = list2;
        androidx.camera.core.e2.d("SupportedSurfaceCombination", "resolveSpecsBySettings: featureSettings = " + cVar);
        if (!cVar.k() && !V(cVar, list, map)) {
            throw new IllegalArgumentException("No supported surface combination is found for camera device - Id : " + this.f1685k + ".  May be attempting to bind too many use cases. Existing surfaces: " + list4 + ". New configs: " + list5 + ". GroupableFeature settings: " + cVar);
        }
        Map mapI = i(map, cVar, z10);
        ArrayList arrayList = new ArrayList();
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            androidx.camera.core.impl.b4 b4Var = (androidx.camera.core.impl.b4) list5.get(((Integer) it.next()).intValue());
            List list6 = (List) mapI.get(b4Var);
            if (list6 == null) {
                list6 = Collections.EMPTY_LIST;
            }
            arrayList.add(c(list6, b4Var.getInputFormat()));
        }
        List<List<Size>> sizeArrangements = cVar.f() ? this.C.getSizeArrangements(arrayList) : u(arrayList);
        HashMap map5 = new HashMap();
        HashMap map6 = new HashMap();
        HashMap map7 = new HashMap();
        HashMap map8 = new HashMap();
        boolean zContainsZslUseCase = l5.containsZslUseCase(list4, list5);
        int iB = B(list4, cVar.f());
        List listC = null;
        if (!this.f1693s || zContainsZslUseCase) {
            map3 = map7;
            map4 = map8;
            i10 = iB;
        } else {
            Iterator<List<Size>> it2 = sizeArrangements.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    map3 = map7;
                    map4 = map8;
                    i10 = iB;
                    break;
                }
                Pair pairM = M(cVar, list4, it2.next(), list5, list3, iB, map7, map8);
                map3 = map7;
                map4 = map8;
                i10 = iB;
                listC = C(cVar, (List) pairM.first, map3, map4);
                if (listC != null) {
                    break;
                }
                map3.clear();
                map4.clear();
                list5 = list2;
                map7 = map3;
                iB = i10;
                list4 = list;
                map8 = map4;
            }
            androidx.camera.core.e2.d("SupportedSurfaceCombination", "orderedSurfaceConfigListForStreamUseCase = " + listC);
        }
        List list7 = listC;
        HashMap map9 = map3;
        HashMap map10 = map4;
        b bVarJ = j(cVar, list, list2, list3, sizeArrangements, list7, map2, i10, z10);
        androidx.camera.core.e2.d("SupportedSurfaceCombination", "resolveSpecsBySettings: bestSizesAndFps = " + bVarJ);
        List<Size> listA = bVarJ.a();
        int iD = bVarJ.d();
        List listB = bVarJ.b();
        int iE = bVarJ.e();
        int iC = bVarJ.c();
        if (listA == null) {
            throw new IllegalArgumentException("No supported surface combination is found for camera device - Id : " + this.f1685k + " and Hardware level: " + this.f1689o + ". May be the specified resolution is too large and not supported. Existing surfaces: " + list + " New configs: " + list2);
        }
        Range<Integer> rangeX = androidx.camera.core.impl.o3.FRAME_RATE_RANGE_UNSPECIFIED;
        if (rangeX.equals(cVar.c())) {
            i11 = iC;
            if (cVar.f()) {
                rangeX = x(w4.DEFAULT_FPS, iD, this.C.getFrameRateRangesFor(listA));
            }
        } else {
            Range<Integer>[] frameRateRangesFor = cVar.f() ? this.C.getFrameRateRangesFor(listA) : (Range[]) this.f1687m.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
            Range<Integer> rangeX2 = x(cVar.c(), iD, frameRateRangesFor);
            if (cVar.e() || cVar.h()) {
                boolean zEquals = rangeX2.equals(cVar.c());
                Range<Integer>[] rangeArr = frameRateRangesFor;
                StringBuilder sb2 = new StringBuilder();
                i11 = iC;
                sb2.append("Target FPS range ");
                sb2.append(cVar.c());
                sb2.append(" is not supported. Max FPS supported by the calculated best combination: ");
                sb2.append(iD);
                sb2.append(". Calculated best FPS range for device: ");
                sb2.append(rangeX2);
                sb2.append(". Device supported FPS ranges: ");
                sb2.append(Arrays.toString(rangeArr));
                androidx.core.util.i.checkArgument(zEquals, sb2.toString());
            } else {
                i11 = iC;
            }
            rangeX = rangeX2;
        }
        Iterator it3 = list2.iterator();
        while (it3.hasNext()) {
            androidx.camera.core.impl.b4 b4Var2 = (androidx.camera.core.impl.b4) it3.next();
            Iterator it4 = it3;
            o3.a zslDisabled = androidx.camera.core.impl.o3.builder(listA.get(list3.indexOf(Integer.valueOf(list2.indexOf(b4Var2))))).setSessionType(cVar.f() ? 1 : 0).setDynamicRange((androidx.camera.core.p0) androidx.core.util.i.checkNotNull((androidx.camera.core.p0) map2.get(b4Var2))).setImplementationOptions(l5.getStreamSpecImplementationOptions(b4Var2)).setZslDisabled(cVar.d());
            if (!androidx.camera.core.impl.o3.FRAME_RATE_RANGE_UNSPECIFIED.equals(rangeX)) {
                zslDisabled.setExpectedFrameRateRange(rangeX);
            }
            map6.put(b4Var2, zslDisabled.build());
            it3 = it4;
        }
        if (list7 != null && iD == iE && listA.size() == listB.size()) {
            int i12 = 0;
            while (true) {
                if (i12 < listA.size()) {
                    if (!listA.get(i12).equals(listB.get(i12))) {
                        break;
                    }
                    i12++;
                } else if (!l5.populateStreamUseCaseStreamSpecOptionWithInteropOverride(this.f1687m, list, map6, map5)) {
                    l5.populateStreamUseCaseStreamSpecOptionWithSupportedSurfaceConfigs(map6, map5, map9, map10, list7);
                }
            }
        }
        return new androidx.camera.core.impl.r3(map6, map5, i11);
    }

    public SurfaceConfig a0(int i10, int i11, Size size, StreamUseCase streamUseCase) {
        return SurfaceConfig.transformSurfaceConfig(i11, size, P(i11), i10, SurfaceConfig.ConfigSource.CAPTURE_SESSION_TABLES, streamUseCase);
    }

    public final void b0(Map map, int i10, Rational rational) {
        Size sizeA = A(this.f1687m.getStreamConfigurationMapCompat().toStreamConfigurationMap(), i10, true, rational);
        if (sizeA != null) {
            map.put(Integer.valueOf(i10), sizeA);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public List c(List list, int i10) {
        Rational rational;
        int i11 = this.f1700z.get(this.f1685k, this.f1687m);
        if (i11 == 0) {
            rational = androidx.camera.core.impl.utils.a.ASPECT_RATIO_4_3;
        } else if (i11 != 1) {
            rational = null;
            if (i11 == 2) {
                Size maximumSize = P(256).getMaximumSize(256);
                if (maximumSize != null) {
                    rational = new Rational(maximumSize.getWidth(), maximumSize.getHeight());
                }
            } else if (i11 != 3) {
                throw new AssertionError("Undefined targetAspectRatio: " + i11);
            }
        } else {
            rational = androidx.camera.core.impl.utils.a.ASPECT_RATIO_16_9;
        }
        if (rational != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Size size = (Size) it.next();
                if (androidx.camera.core.impl.utils.a.hasMatchingAspectRatio(size, rational)) {
                    arrayList.add(size);
                } else {
                    arrayList2.add(size);
                }
            }
            arrayList2.addAll(0, arrayList);
            list = arrayList2;
        }
        return this.A.insertOrPrioritize(SurfaceConfig.getConfigType(i10), list);
    }

    public final void c0(Map map, Size size, int i10) {
        if (this.f1692r) {
            Size sizeA = A(this.f1687m.getStreamConfigurationMapCompat().toStreamConfigurationMap(), i10, false, null);
            Integer numValueOf = Integer.valueOf(i10);
            if (sizeA != null) {
                size = (Size) Collections.min(Arrays.asList(size, sizeA), new androidx.camera.core.impl.utils.f());
            }
            map.put(numValueOf, size);
        }
    }

    public final void d() {
    }

    public final void d0(Map map, int i10) {
        StreamConfigurationMap streamConfigurationMap;
        if (Build.VERSION.SDK_INT < 31 || !this.f1694t || (streamConfigurationMap = (StreamConfigurationMap) this.f1687m.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP_MAXIMUM_RESOLUTION)) == null) {
            return;
        }
        map.put(Integer.valueOf(i10), A(streamConfigurationMap, i10, true, null));
    }

    public boolean e(c cVar, List list, Map map, List list2, List list3) {
        Iterator it = L(cVar).iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            z10 = ((androidx.camera.core.impl.p3) it.next()).getOrderedSupportedSurfaceConfigList(list) != null;
            if (z10) {
                break;
            }
        }
        if (!z10 || !cVar.k()) {
            return z10;
        }
        SessionConfig sessionConfigG = g(cVar, list, map, list2, list3);
        boolean zIsSupported = this.f1674D.isSupported(sessionConfigG);
        Iterator<DeferrableSurface> it2 = sessionConfigG.getSurfaces().iterator();
        while (it2.hasNext()) {
            it2.next().close();
        }
        return zIsSupported;
    }

    public final SessionConfig g(c cVar, List list, Map map, List list2, List list3) {
        Range<Integer> rangeC = cVar.c();
        SessionConfig.g gVar = new SessionConfig.g();
        for (int i10 = 0; i10 < list.size(); i10++) {
            SurfaceConfig surfaceConfig = (SurfaceConfig) list.get(i10);
            Size resolution = surfaceConfig.getResolution(P(surfaceConfig.getImageFormat()));
            androidx.camera.core.impl.b4 b4Var = (androidx.camera.core.impl.b4) list2.get(((Integer) list3.get(i10)).intValue());
            androidx.camera.core.p0 p0Var = (androidx.camera.core.p0) map.get(surfaceConfig);
            Objects.requireNonNull(p0Var);
            SessionConfig.b bVarA = h2.a.a(b4Var, resolution, p0Var);
            bVarA.setExpectedFrameRateRange(androidx.camera.core.impl.o3.FRAME_RATE_RANGE_UNSPECIFIED.equals(rangeC) ? i2.b.DEFAULT_FPS_RANGE : rangeC);
            if (cVar.g()) {
                bVarA.setPreviewStabilization(2);
            }
            gVar.add(bVarA.build());
            androidx.core.util.i.checkState(gVar.isValid(), "Cannot create a combined SessionConfig for feature combo after adding " + b4Var + " with " + surfaceConfig + " due to [" + gVar.getInvalidReason() + "]; surfaceConfigList = " + list + ", featureSettings = " + cVar + ", newUseCaseConfigs = " + list2);
        }
        return gVar.build();
    }

    public final c h(int i10, boolean z10, Map map, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, Range range, boolean z16) {
        int iJ = J(map);
        if (i10 != 0 && z12) {
            throw new IllegalArgumentException(String.format("Camera device id is %s. Ultra HDR is not currently supported in %s camera mode.", this.f1685k, androidx.camera.core.impl.l0.toLabelString(i10)));
        }
        if (i10 != 0 && iJ == 10) {
            throw new IllegalArgumentException(String.format("Camera device id is %s. 10 bit dynamic range is not currently supported in %s camera mode.", this.f1685k, androidx.camera.core.impl.l0.toLabelString(i10)));
        }
        if (i10 != 0 && z14) {
            throw new IllegalArgumentException(String.format("Camera device id is %s. Feature combination query is not currently supported in %s camera mode.", this.f1685k, androidx.camera.core.impl.l0.toLabelString(i10)));
        }
        if (z13 && z14) {
            throw new IllegalArgumentException("High-speed session is not supported with feature combination");
        }
        if (z13 && !this.C.isHighSpeedSupported()) {
            throw new IllegalArgumentException("High-speed session is not supported on this device.");
        }
        if (z14 && range == androidx.camera.core.impl.o3.FRAME_RATE_RANGE_UNSPECIFIED && z15) {
            range = i2.b.DEFAULT_FPS_RANGE;
        }
        return c.j(i10, z10, iJ, z11, z12, z13, z14, z15, range, z16);
    }

    public Map i(Map map, c cVar, boolean z10) {
        HashMap map2 = new HashMap();
        for (androidx.camera.core.impl.b4 b4Var : map.keySet()) {
            ArrayList arrayList = new ArrayList();
            HashMap map3 = new HashMap();
            List list = (List) map.get(b4Var);
            Objects.requireNonNull(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                W(cVar, cVar.c(), (Size) it.next(), b4Var.getInputFormat(), b4Var.getStreamUseCase(), z10, map3, arrayList);
            }
            map2.put(b4Var, arrayList);
        }
        return map2;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0112 A[PHI: r6 r7 r10
      0x0112: PHI (r6v2 boolean) = (r6v1 boolean), (r6v1 boolean), (r6v1 boolean), (r6v3 boolean) binds: [B:27:0x00e7, B:29:0x00f3, B:35:0x0100, B:39:0x010e] A[DONT_GENERATE, DONT_INLINE]
      0x0112: PHI (r7v3 int) = (r7v1 int), (r7v1 int), (r7v5 int), (r7v6 int) binds: [B:27:0x00e7, B:29:0x00f3, B:35:0x0100, B:39:0x010e] A[DONT_GENERATE, DONT_INLINE]
      0x0112: PHI (r10v3 java.util.List) = (r10v1 java.util.List), (r10v1 java.util.List), (r10v5 java.util.List), (r10v6 java.util.List) binds: [B:27:0x00e7, B:29:0x00f3, B:35:0x0100, B:39:0x010e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x013a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.camera.camera2.internal.SupportedSurfaceCombination.b j(final androidx.camera.camera2.internal.SupportedSurfaceCombination.c r30, java.util.List r31, final java.util.List r32, final java.util.List r33, java.util.List r34, java.util.List r35, java.util.Map r36, int r37, boolean r38) {
        /*
            Method dump skipped, instruction units count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.internal.SupportedSurfaceCombination.j(androidx.camera.camera2.internal.SupportedSurfaceCombination$c, java.util.List, java.util.List, java.util.List, java.util.List, java.util.List, java.util.Map, int, boolean):androidx.camera.camera2.internal.SupportedSurfaceCombination$b");
    }

    public final void k() {
        this.f1682h.addAll(s4.get10BitSupportedCombinationList());
    }

    public final void l() {
        this.f1677c.addAll(s4.getConcurrentSupportedCombinationList());
    }

    public final void m() {
        this.f1680f.addAll(s4.generateQueryableFcqCombinations());
    }

    public final void n() {
        if (this.C.isHighSpeedSupported()) {
            this.f1679e.clear();
            Size maxSize = this.C.getMaxSize();
            if (maxSize != null) {
                this.f1679e.addAll(s4.generateHighSpeedSupportedCombinationList(maxSize, P(34)));
            }
        }
    }

    public final void o() {
        if (Build.VERSION.SDK_INT >= 33) {
            this.f1678d.addAll(s4.getPreviewStabilizationSupportedCombinationList());
        }
    }

    public final void p() {
        if (Build.VERSION.SDK_INT >= 33) {
            this.f1684j.addAll(s4.getStreamUseCaseSupportedCombinationList());
        }
    }

    public final void q() {
        this.f1675a.addAll(s4.generateSupportedCombinationList(this.f1689o, this.f1690p, this.f1691q));
        this.f1675a.addAll(this.f1688n.get(this.f1685k));
    }

    public final void r() {
        this.f1697w = androidx.camera.core.impl.q3.create(s2.c.RESOLUTION_VGA, new HashMap(), this.f1699y.d(), new HashMap(), G(), new HashMap(), new HashMap(), new HashMap(), new HashMap());
    }

    public final void s() {
        this.f1683i.addAll(s4.getUltraHdrSupportedCombinationList());
    }

    public final void t() {
        this.f1676b.addAll(s4.getUltraHighResolutionSupportedCombinationList());
    }

    public final List u(List list) {
        Iterator it = list.iterator();
        int size = 1;
        while (it.hasNext()) {
            size *= ((List) it.next()).size();
        }
        if (size == 0) {
            throw new IllegalArgumentException("Failed to find supported resolutions.");
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(new ArrayList());
        }
        int size2 = size / ((List) list.get(0)).size();
        int i11 = size;
        for (int i12 = 0; i12 < list.size(); i12++) {
            List list2 = (List) list.get(i12);
            for (int i13 = 0; i13 < size; i13++) {
                ((List) arrayList.get(i13)).add((Size) list2.get((i13 % i11) / size2));
            }
            if (i12 < list.size() - 1) {
                i11 = size2;
                size2 /= ((List) list.get(i12 + 1)).size();
            }
        }
        return arrayList;
    }

    public final boolean v(boolean z10, Boolean bool) {
        if (bool == null || bool.booleanValue() == z10) {
            return z10;
        }
        throw new IllegalStateException("All isStrictFpsRequired should be the same");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean, int] */
    public final CheckingMethod w(Collection collection, Range range, boolean z10, boolean z11, boolean z12) {
        if (!z12) {
            return CheckingMethod.WITHOUT_FEATURE_COMBO;
        }
        ?? Contains = collection.contains(androidx.camera.core.p0.HLG_10_BIT);
        int i10 = Contains;
        if (range != null) {
            i10 = Contains;
            if (((Integer) range.getUpper()).intValue() == 60) {
                i10 = Contains + 1;
            }
        }
        if (z10) {
            i10++;
        }
        if (z11) {
            i10++;
        }
        return i10 > 1 ? CheckingMethod.WITH_FEATURE_COMBO : i10 == 1 ? CheckingMethod.WITHOUT_FEATURE_COMBO_FIRST_AND_THEN_WITH_IT : CheckingMethod.WITHOUT_FEATURE_COMBO;
    }

    public final Range x(Range range, int i10, Range[] rangeArr) {
        Range rangeF = androidx.camera.core.impl.o3.FRAME_RATE_RANGE_UNSPECIFIED;
        if (rangeF.equals(range) || rangeArr == null) {
            return rangeF;
        }
        Range range2 = new Range(Integer.valueOf(Math.min(((Integer) range.getLower()).intValue(), i10)), Integer.valueOf(Math.min(((Integer) range.getUpper()).intValue(), i10)));
        int iF = 0;
        for (Range range3 : rangeArr) {
            Objects.requireNonNull(range3);
            if (i10 >= ((Integer) range3.getLower()).intValue()) {
                if (rangeF.equals(androidx.camera.core.impl.o3.FRAME_RATE_RANGE_UNSPECIFIED)) {
                    rangeF = range3;
                }
                if (range3.equals(range2)) {
                    return range3;
                }
                try {
                    int iF2 = F(range3.intersect(range2));
                    if (iF == 0) {
                        iF = iF2;
                    } else {
                        if (iF2 >= iF) {
                            rangeF = f(range2, rangeF, range3);
                            iF = F(range2.intersect(rangeF));
                        }
                        range3 = rangeF;
                    }
                } catch (IllegalArgumentException unused) {
                    if (iF != 0 || (E(range3, range2) >= E(rangeF, range2) && (E(range3, range2) != E(rangeF, range2) || (((Integer) range3.getLower()).intValue() <= ((Integer) rangeF.getUpper()).intValue() && F(range3) >= F(rangeF))))) {
                    }
                }
                rangeF = range3;
            }
        }
        return rangeF;
    }

    public final int y(int i10, Size size, boolean z10) {
        androidx.core.util.i.checkState(!z10 || i10 == 34);
        return z10 ? this.C.getMaxFrameRate(size) : z(this.f1687m, i10, size);
    }

    public final int z(androidx.camera.camera2.internal.compat.d0 d0Var, int i10, Size size) {
        androidx.camera.camera2.internal.compat.w0 streamConfigurationMapCompat = d0Var.getStreamConfigurationMapCompat();
        Objects.requireNonNull(streamConfigurationMapCompat);
        long outputMinFrameDuration = streamConfigurationMapCompat.getOutputMinFrameDuration(i10, size);
        if (outputMinFrameDuration > 0) {
            return (int) (1.0E9d / outputMinFrameDuration);
        }
        if (!this.f1695u) {
            return Integer.MAX_VALUE;
        }
        androidx.camera.core.e2.w("SupportedSurfaceCombination", "minFrameDuration: " + outputMinFrameDuration + " is invalid for imageFormat = " + i10 + ", size = " + size);
        return 0;
    }
}
