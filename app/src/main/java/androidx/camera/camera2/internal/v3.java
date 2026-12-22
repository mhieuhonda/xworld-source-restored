package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.text.TextUtils;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class v3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.camera.camera2.internal.compat.d0 f2296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a2.f f2297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f2298c;

    public static final class a {
        public static androidx.camera.core.p0 a(androidx.camera.camera2.internal.compat.d0 d0Var) {
            Long l10 = (Long) d0Var.get(CameraCharacteristics.REQUEST_RECOMMENDED_TEN_BIT_DYNAMIC_RANGE_PROFILE);
            if (l10 != null) {
                return a2.d.profileToDynamicRange(l10.longValue());
            }
            return null;
        }
    }

    public v3(androidx.camera.camera2.internal.compat.d0 d0Var) {
        this.f2296a = d0Var;
        this.f2297b = a2.f.fromCameraCharacteristics(d0Var);
        int[] iArr = (int[]) d0Var.get(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        boolean z10 = false;
        if (iArr != null) {
            int length = iArr.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    break;
                }
                if (iArr[i10] == 18) {
                    z10 = true;
                    break;
                }
                i10++;
            }
        }
        this.f2298c = z10;
    }

    public static boolean a(androidx.camera.core.p0 p0Var, androidx.camera.core.p0 p0Var2) {
        androidx.core.util.i.checkState(p0Var2.isFullySpecified(), "Fully specified range is not actually fully specified.");
        if (p0Var.getEncoding() == 2 && p0Var2.getEncoding() == 1) {
            return false;
        }
        if (p0Var.getEncoding() == 2 || p0Var.getEncoding() == 0 || p0Var.getEncoding() == p0Var2.getEncoding()) {
            return p0Var.getBitDepth() == 0 || p0Var.getBitDepth() == p0Var2.getBitDepth();
        }
        return false;
    }

    public static boolean b(androidx.camera.core.p0 p0Var, androidx.camera.core.p0 p0Var2, Set set) {
        if (set.contains(p0Var2)) {
            return a(p0Var, p0Var2);
        }
        androidx.camera.core.e2.d("DynamicRangeResolver", String.format("Candidate Dynamic range is not within constraints.\nDynamic range to resolve:\n  %s\nCandidate dynamic range:\n  %s", p0Var, p0Var2));
        return false;
    }

    public static androidx.camera.core.p0 c(androidx.camera.core.p0 p0Var, Collection collection, Set set) {
        if (p0Var.getEncoding() == 1) {
            return null;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            androidx.camera.core.p0 p0Var2 = (androidx.camera.core.p0) it.next();
            androidx.core.util.i.checkNotNull(p0Var2, "Fully specified DynamicRange cannot be null.");
            int encoding = p0Var2.getEncoding();
            androidx.core.util.i.checkState(p0Var2.isFullySpecified(), "Fully specified DynamicRange must have fully defined encoding.");
            if (encoding != 1 && b(p0Var, p0Var2, set)) {
                return p0Var2;
            }
        }
        return null;
    }

    public static boolean e(androidx.camera.core.p0 p0Var) {
        return Objects.equals(p0Var, androidx.camera.core.p0.UNSPECIFIED);
    }

    public static boolean f(androidx.camera.core.p0 p0Var) {
        if (p0Var.getEncoding() == 2) {
            return true;
        }
        if (p0Var.getEncoding() == 0 || p0Var.getBitDepth() != 0) {
            return p0Var.getEncoding() == 0 && p0Var.getBitDepth() != 0;
        }
        return true;
    }

    public static void j(Set set, androidx.camera.core.p0 p0Var, a2.f fVar) {
        androidx.core.util.i.checkState(!set.isEmpty(), "Cannot update already-empty constraints.");
        Set<androidx.camera.core.p0> dynamicRangeCaptureRequestConstraints = fVar.getDynamicRangeCaptureRequestConstraints(p0Var);
        if (dynamicRangeCaptureRequestConstraints.isEmpty()) {
            return;
        }
        HashSet hashSet = new HashSet(set);
        set.retainAll(dynamicRangeCaptureRequestConstraints);
        if (set.isEmpty()) {
            throw new IllegalArgumentException(String.format("Constraints of dynamic range cannot be combined with existing constraints.\nDynamic range:\n  %s\nConstraints:\n  %s\nExisting constraints:\n  %s", p0Var, TextUtils.join("\n  ", dynamicRangeCaptureRequestConstraints), TextUtils.join("\n  ", hashSet)));
        }
    }

    public boolean d() {
        return this.f2298c;
    }

    public Map g(List list, List list2, List list3) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(((androidx.camera.core.impl.f) it.next()).getDynamicRange());
        }
        Set<androidx.camera.core.p0> supportedDynamicRanges = this.f2297b.getSupportedDynamicRanges();
        HashSet hashSet = new HashSet(supportedDynamicRanges);
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            j(hashSet, (androidx.camera.core.p0) it2.next(), this.f2297b);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = list3.iterator();
        while (it3.hasNext()) {
            androidx.camera.core.impl.b4 b4Var = (androidx.camera.core.impl.b4) list2.get(((Integer) it3.next()).intValue());
            androidx.camera.core.p0 dynamicRange = b4Var.getDynamicRange();
            if (e(dynamicRange)) {
                arrayList3.add(b4Var);
            } else if (f(dynamicRange)) {
                arrayList2.add(b4Var);
            } else {
                arrayList.add(b4Var);
            }
        }
        HashMap map = new HashMap();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        ArrayList<androidx.camera.core.impl.b4> arrayList4 = new ArrayList();
        arrayList4.addAll(arrayList);
        arrayList4.addAll(arrayList2);
        arrayList4.addAll(arrayList3);
        for (androidx.camera.core.impl.b4 b4Var2 : arrayList4) {
            androidx.camera.core.p0 p0VarI = i(supportedDynamicRanges, linkedHashSet, linkedHashSet2, b4Var2, hashSet);
            map.put(b4Var2, p0VarI);
            if (!linkedHashSet.contains(p0VarI)) {
                linkedHashSet2.add(p0VarI);
            }
        }
        return map;
    }

    public final androidx.camera.core.p0 h(androidx.camera.core.p0 p0Var, Set set, Set set2, Set set3, String str) {
        androidx.camera.core.p0 p0VarA;
        if (p0Var.isFullySpecified()) {
            if (set.contains(p0Var)) {
                return p0Var;
            }
            return null;
        }
        int encoding = p0Var.getEncoding();
        int bitDepth = p0Var.getBitDepth();
        if (encoding == 1 && bitDepth == 0) {
            androidx.camera.core.p0 p0Var2 = androidx.camera.core.p0.SDR;
            if (set.contains(p0Var2)) {
                return p0Var2;
            }
            return null;
        }
        androidx.camera.core.p0 p0VarC = c(p0Var, set2, set);
        if (p0VarC != null) {
            androidx.camera.core.e2.d("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from existing attached surface.\n%s\n->\n%s", str, p0Var, p0VarC));
            return p0VarC;
        }
        androidx.camera.core.p0 p0VarC2 = c(p0Var, set3, set);
        if (p0VarC2 != null) {
            androidx.camera.core.e2.d("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from concurrently bound use case.\n%s\n->\n%s", str, p0Var, p0VarC2));
            return p0VarC2;
        }
        androidx.camera.core.p0 p0Var3 = androidx.camera.core.p0.SDR;
        if (b(p0Var, p0Var3, set)) {
            androidx.camera.core.e2.d("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s to no compatible HDR dynamic ranges.\n%s\n->\n%s", str, p0Var, p0Var3));
            return p0Var3;
        }
        if (encoding == 2 && (bitDepth == 10 || bitDepth == 0)) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            if (Build.VERSION.SDK_INT >= 33) {
                p0VarA = a.a(this.f2296a);
                if (p0VarA != null) {
                    linkedHashSet.add(p0VarA);
                }
            } else {
                p0VarA = null;
            }
            linkedHashSet.add(androidx.camera.core.p0.HLG_10_BIT);
            androidx.camera.core.p0 p0VarC3 = c(p0Var, linkedHashSet, set);
            if (p0VarC3 != null) {
                androidx.camera.core.e2.d("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from %s 10-bit supported dynamic range.\n%s\n->\n%s", str, p0VarC3.equals(p0VarA) ? "recommended" : "required", p0Var, p0VarC3));
                return p0VarC3;
            }
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            androidx.camera.core.p0 p0Var4 = (androidx.camera.core.p0) it.next();
            androidx.core.util.i.checkState(p0Var4.isFullySpecified(), "Candidate dynamic range must be fully specified.");
            if (!p0Var4.equals(androidx.camera.core.p0.SDR) && a(p0Var, p0Var4)) {
                androidx.camera.core.e2.d("DynamicRangeResolver", String.format("Resolved dynamic range for use case %s from validated dynamic range constraints or supported HDR dynamic ranges.\n%s\n->\n%s", str, p0Var, p0Var4));
                return p0Var4;
            }
        }
        return null;
    }

    public final androidx.camera.core.p0 i(Set set, Set set2, Set set3, androidx.camera.core.impl.b4 b4Var, Set set4) {
        androidx.camera.core.p0 dynamicRange = b4Var.getDynamicRange();
        androidx.camera.core.p0 p0VarH = h(dynamicRange, set4, set2, set3, b4Var.getTargetName());
        if (p0VarH == null) {
            throw new IllegalArgumentException(String.format("Unable to resolve supported dynamic range. The dynamic range may not be supported on the device or may not be allowed concurrently with other attached use cases.\nUse case:\n  %s\nRequested dynamic range:\n  %s\nSupported dynamic ranges:\n  %s\nConstrained set of concurrent dynamic ranges:\n  %s", b4Var.getTargetName(), dynamicRange, TextUtils.join("\n  ", set), TextUtils.join("\n  ", set4)));
        }
        j(set4, p0VarH, this.f2297b);
        return p0VarH;
    }
}
