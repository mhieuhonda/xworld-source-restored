package o2;

import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.e2;
import androidx.camera.core.impl.b4;
import androidx.camera.core.impl.g2;
import androidx.camera.core.impl.j0;
import androidx.camera.core.impl.utils.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j0 f34010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34011b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f34012c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rational f34013d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o f34014e;

    public n(j0 j0Var, Size size) {
        this.f34010a = j0Var;
        this.f34011b = j0Var.getSensorRotationDegrees();
        this.f34012c = j0Var.getLensFacing();
        Rational rationalH = size != null ? h(size) : i(j0Var);
        this.f34013d = rationalH;
        this.f34014e = new o(j0Var, rationalH);
    }

    public static LinkedHashMap a(List list, u2.a aVar, Rational rational) {
        return b(n(list), aVar, rational);
    }

    public static LinkedHashMap b(Map map, u2.a aVar, Rational rational) {
        boolean z10 = true;
        if (rational != null && rational.getNumerator() < rational.getDenominator()) {
            z10 = false;
        }
        Rational rationalM = m(aVar.getPreferredAspectRatio(), z10);
        if (aVar.getFallbackRule() == 0) {
            Rational rationalM2 = m(aVar.getPreferredAspectRatio(), z10);
            for (Rational rational2 : new ArrayList(map.keySet())) {
                if (!rational2.equals(rationalM2)) {
                    map.remove(rational2);
                }
            }
        }
        ArrayList<Rational> arrayList = new ArrayList(map.keySet());
        Collections.sort(arrayList, new a.C0021a(rationalM, rational));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Rational rational3 : arrayList) {
            linkedHashMap.put(rational3, (List) map.get(rational3));
        }
        return linkedHashMap;
    }

    public static void d(LinkedHashMap linkedHashMap, Size size) {
        int area = s2.c.getArea(size);
        Iterator it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            List<Size> list = (List) linkedHashMap.get((Rational) it.next());
            ArrayList arrayList = new ArrayList();
            for (Size size2 : list) {
                if (s2.c.getArea(size2) <= area) {
                    arrayList.add(size2);
                }
            }
            list.clear();
            list.addAll(arrayList);
        }
    }

    public static List e(List list, u2.b bVar, int i10, int i11, int i12) {
        if (bVar == null) {
            return list;
        }
        List<Size> listFilter = bVar.filter(new ArrayList(list), androidx.camera.core.impl.utils.d.getRelativeImageRotation(androidx.camera.core.impl.utils.d.surfaceRotationToDegrees(i10), i11, i12 == 1));
        if (list.containsAll(listFilter)) {
            return listFilter;
        }
        throw new IllegalArgumentException("The returned sizes list of the resolution filter must be a subset of the provided sizes list.");
    }

    public static void f(LinkedHashMap linkedHashMap, u2.d dVar) {
        if (dVar == null) {
            return;
        }
        Iterator it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            g((List) linkedHashMap.get((Rational) it.next()), dVar);
        }
    }

    public static void g(List list, u2.d dVar) {
        if (list.isEmpty()) {
            return;
        }
        int fallbackRule = dVar.getFallbackRule();
        if (dVar.equals(u2.d.HIGHEST_AVAILABLE_STRATEGY)) {
            return;
        }
        Size boundSize = dVar.getBoundSize();
        if (fallbackRule == 0) {
            q(list, boundSize);
            return;
        }
        if (fallbackRule == 1) {
            o(list, boundSize, true);
            return;
        }
        if (fallbackRule == 2) {
            o(list, boundSize, false);
        } else if (fallbackRule == 3) {
            p(list, boundSize, true);
        } else {
            if (fallbackRule != 4) {
                return;
            }
            p(list, boundSize, false);
        }
    }

    public static List k(List list) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(androidx.camera.core.impl.utils.a.ASPECT_RATIO_4_3);
        arrayList.add(androidx.camera.core.impl.utils.a.ASPECT_RATIO_16_9);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Size size = (Size) it.next();
            Rational rational = new Rational(size.getWidth(), size.getHeight());
            if (!arrayList.contains(rational)) {
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        arrayList.add(rational);
                        break;
                    }
                    if (androidx.camera.core.impl.utils.a.hasMatchingAspectRatio(size, (Rational) it2.next())) {
                        break;
                    }
                }
            }
        }
        return arrayList;
    }

    public static Rational m(int i10, boolean z10) {
        if (i10 == -1) {
            return null;
        }
        if (i10 == 0) {
            return z10 ? androidx.camera.core.impl.utils.a.ASPECT_RATIO_4_3 : androidx.camera.core.impl.utils.a.ASPECT_RATIO_3_4;
        }
        if (i10 == 1) {
            return z10 ? androidx.camera.core.impl.utils.a.ASPECT_RATIO_16_9 : androidx.camera.core.impl.utils.a.ASPECT_RATIO_9_16;
        }
        e2.e("SupportedOutputSizesCollector", "Undefined target aspect ratio: " + i10);
        return null;
    }

    public static Map n(List list) {
        HashMap map = new HashMap();
        Iterator it = k(list).iterator();
        while (it.hasNext()) {
            map.put((Rational) it.next(), new ArrayList());
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Size size = (Size) it2.next();
            for (Rational rational : map.keySet()) {
                if (androidx.camera.core.impl.utils.a.hasMatchingAspectRatio(size, rational)) {
                    ((List) map.get(rational)).add(size);
                }
            }
        }
        return map;
    }

    public static void o(List list, Size size, boolean z10) {
        ArrayList arrayList = new ArrayList();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            Size size3 = (Size) list.get(size2);
            if (size3.getWidth() >= size.getWidth() && size3.getHeight() >= size.getHeight()) {
                break;
            }
            arrayList.add(0, size3);
        }
        list.removeAll(arrayList);
        Collections.reverse(list);
        if (z10) {
            list.addAll(arrayList);
        }
    }

    public static void p(List list, Size size, boolean z10) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            Size size2 = (Size) list.get(i10);
            if (size2.getWidth() <= size.getWidth() && size2.getHeight() <= size.getHeight()) {
                break;
            }
            arrayList.add(0, size2);
        }
        list.removeAll(arrayList);
        if (z10) {
            list.addAll(arrayList);
        }
    }

    public static void q(List list, Size size) {
        boolean zContains = list.contains(size);
        list.clear();
        if (zContains) {
            list.add(size);
        }
    }

    public static List<Size> sortSupportedOutputSizesByResolutionSelector(u2.c cVar, List<Size> list, Size size, int i10, Rational rational, int i11, int i12) {
        LinkedHashMap linkedHashMapA = a(list, cVar.getAspectRatioStrategy(), rational);
        if (size != null) {
            d(linkedHashMapA, size);
        }
        f(linkedHashMapA, cVar.getResolutionStrategy());
        ArrayList arrayList = new ArrayList();
        Iterator it = linkedHashMapA.values().iterator();
        while (it.hasNext()) {
            for (Size size2 : (List) it.next()) {
                if (!arrayList.contains(size2)) {
                    arrayList.add(size2);
                }
            }
        }
        return e(arrayList, cVar.getResolutionFilter(), i10, i11, i12);
    }

    public final List c(List list, u2.c cVar, int i10) {
        if (cVar.getAllowedResolutionMode() != 1) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        arrayList.addAll(this.f34010a.getSupportedHighResolutions(i10));
        Collections.sort(arrayList, new androidx.camera.core.impl.utils.f(true));
        return arrayList;
    }

    public List<Size> getSortedSupportedOutputSizes(b4 b4Var) {
        g2 g2Var = (g2) b4Var;
        List<Size> customOrderedResolutions = g2Var.getCustomOrderedResolutions(null);
        if (customOrderedResolutions != null) {
            return customOrderedResolutions;
        }
        u2.c resolutionSelector = g2Var.getResolutionSelector(null);
        List listJ = j(g2Var.getSupportedResolutions(null), b4Var.getInputFormat());
        if (resolutionSelector == null) {
            return this.f34014e.f(listJ, b4Var);
        }
        Size maxResolution = ((g2) b4Var).getMaxResolution(null);
        int targetRotation = g2Var.getTargetRotation(0);
        if (!b4Var.isHighResolutionDisabled(false)) {
            listJ = c(listJ, resolutionSelector, b4Var.getInputFormat());
        }
        List list = listJ;
        e2.d("SupportedOutputSizesCollector", "useCaseConfig = " + b4Var + ", candidateSizes = " + list);
        return sortSupportedOutputSizesByResolutionSelector(g2Var.getResolutionSelector(), list, maxResolution, targetRotation, this.f34013d, this.f34011b, this.f34012c);
    }

    public final Rational h(Size size) {
        return new Rational(size.getWidth(), size.getHeight());
    }

    public final Rational i(j0 j0Var) {
        List<Size> supportedResolutions = j0Var.getSupportedResolutions(256);
        if (supportedResolutions.isEmpty()) {
            return null;
        }
        Size size = (Size) Collections.max(supportedResolutions, new androidx.camera.core.impl.utils.f());
        return new Rational(size.getWidth(), size.getHeight());
    }

    public final List j(List list, int i10) {
        List<Size> listL = l(list, i10);
        if (listL == null) {
            listL = this.f34010a.getSupportedResolutions(i10);
        }
        ArrayList arrayList = new ArrayList(listL);
        Collections.sort(arrayList, new androidx.camera.core.impl.utils.f(true));
        if (arrayList.isEmpty()) {
            e2.w("SupportedOutputSizesCollector", "The retrieved supported resolutions from camera info internal is empty. Format is " + i10 + v8.a.JWT_DELIMITER);
        }
        return arrayList;
    }

    public final List l(List list, int i10) {
        Size[] sizeArr;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                if (((Integer) pair.first).intValue() == i10) {
                    sizeArr = (Size[]) pair.second;
                    break;
                }
            }
            sizeArr = null;
        } else {
            sizeArr = null;
        }
        if (sizeArr == null) {
            return null;
        }
        return Arrays.asList(sizeArr);
    }
}
