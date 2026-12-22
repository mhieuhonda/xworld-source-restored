package o2;

import android.util.Rational;
import android.util.Size;
import androidx.camera.core.impl.b4;
import androidx.camera.core.impl.g2;
import androidx.camera.core.impl.j0;
import androidx.camera.core.impl.utils.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f34015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rational f34017c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f34018d;

    public o(j0 j0Var, Rational rational) {
        this.f34015a = j0Var.getSensorRotationDegrees();
        this.f34016b = j0Var.getLensFacing();
        this.f34017c = rational;
        boolean z10 = true;
        if (rational != null && rational.getNumerator() < rational.getDenominator()) {
            z10 = false;
        }
        this.f34018d = z10;
    }

    public static Size a(Size size, int i10, int i11, int i12) {
        return (size == null || !e(i10, i11, i12)) ? size : new Size(size.getHeight(), size.getWidth());
    }

    public static Rational b(Size size, List list) {
        if (size == null) {
            return null;
        }
        for (Rational rational : n.k(list)) {
            if (androidx.camera.core.impl.utils.a.hasMatchingAspectRatio(size, rational)) {
                return rational;
            }
        }
        return new Rational(size.getWidth(), size.getHeight());
    }

    public static boolean e(int i10, int i11, int i12) {
        int relativeImageRotation = androidx.camera.core.impl.utils.d.getRelativeImageRotation(androidx.camera.core.impl.utils.d.surfaceRotationToDegrees(i10), i12, 1 == i11);
        return relativeImageRotation == 90 || relativeImageRotation == 270;
    }

    public final Rational c(g2 g2Var, List list) {
        if (g2Var.hasTargetAspectRatio()) {
            return n.m(g2Var.getTargetAspectRatio(), this.f34018d);
        }
        Size sizeD = d(g2Var);
        if (sizeD != null) {
            return b(sizeD, list);
        }
        return null;
    }

    public final Size d(g2 g2Var) {
        return a(g2Var.getTargetResolution(null), g2Var.getTargetRotation(0), this.f34016b, this.f34015a);
    }

    public List f(List list, b4 b4Var) {
        if (list.isEmpty()) {
            return list;
        }
        ArrayList<Size> arrayList = new ArrayList(list);
        Collections.sort(arrayList, new androidx.camera.core.impl.utils.f(true));
        ArrayList arrayList2 = new ArrayList();
        g2 g2Var = (g2) b4Var;
        Size maxResolution = g2Var.getMaxResolution(null);
        Size size = (Size) arrayList.get(0);
        if (maxResolution == null || s2.c.getArea(size) < s2.c.getArea(maxResolution)) {
            maxResolution = size;
        }
        Size sizeD = d(g2Var);
        Size size2 = s2.c.RESOLUTION_VGA;
        int area = s2.c.getArea(size2);
        if (s2.c.getArea(maxResolution) < area) {
            size2 = s2.c.RESOLUTION_ZERO;
        } else if (sizeD != null && s2.c.getArea(sizeD) < area) {
            size2 = sizeD;
        }
        for (Size size3 : arrayList) {
            if (s2.c.getArea(size3) <= s2.c.getArea(maxResolution) && s2.c.getArea(size3) >= s2.c.getArea(size2) && !arrayList2.contains(size3)) {
                arrayList2.add(size3);
            }
        }
        if (arrayList2.isEmpty()) {
            throw new IllegalArgumentException("All supported output sizes are filtered out according to current resolution selection settings. \nminSize = " + size2 + "\nmaxSize = " + maxResolution + "\ninitial size list: " + arrayList);
        }
        Rational rationalC = c(g2Var, arrayList2);
        if (sizeD == null) {
            sizeD = g2Var.getDefaultResolution(null);
        }
        ArrayList arrayList3 = new ArrayList();
        new HashMap();
        if (rationalC == null) {
            arrayList3.addAll(arrayList2);
            if (sizeD != null) {
                n.o(arrayList3, sizeD, true);
                return arrayList3;
            }
        } else {
            Map mapN = n.n(arrayList2);
            if (sizeD != null) {
                Iterator it = mapN.keySet().iterator();
                while (it.hasNext()) {
                    n.o((List) mapN.get((Rational) it.next()), sizeD, true);
                }
            }
            ArrayList arrayList4 = new ArrayList(mapN.keySet());
            Collections.sort(arrayList4, new a.C0021a(rationalC, this.f34017c));
            Iterator it2 = arrayList4.iterator();
            while (it2.hasNext()) {
                for (Size size4 : (List) mapN.get((Rational) it2.next())) {
                    if (!arrayList3.contains(size4)) {
                        arrayList3.add(size4);
                    }
                }
            }
        }
        return arrayList3;
    }
}
