package androidx.camera.video;

import android.util.Range;
import android.util.Rational;
import android.util.Size;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map f4041b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Map f4042c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f4043a = new HashMap();

    public static abstract class a {
        public static a c(w wVar, int i10) {
            return new h(wVar, i10);
        }

        public abstract int a();

        public abstract w b();
    }

    static {
        HashMap map = new HashMap();
        f4041b = map;
        map.put(w.UHD, Range.create(2160, 4319));
        map.put(w.FHD, Range.create(1080, 1439));
        map.put(w.HD, Range.create(720, 1079));
        map.put(w.SD, Range.create(241, 719));
        HashMap map2 = new HashMap();
        f4042c = map2;
        map2.put(0, androidx.camera.core.impl.utils.a.ASPECT_RATIO_4_3);
        map2.put(1, androidx.camera.core.impl.utils.a.ASPECT_RATIO_16_9);
    }

    public y(List list, Map map) {
        for (w wVar : f4041b.keySet()) {
            this.f4043a.put(a.c(wVar, -1), new ArrayList());
            Iterator it = f4042c.keySet().iterator();
            while (it.hasNext()) {
                this.f4043a.put(a.c(wVar, ((Integer) it.next()).intValue()), new ArrayList());
            }
        }
        b(map);
        c(list);
        h(map);
    }

    public static /* synthetic */ int a(int i10, Size size, Size size2) {
        return Math.abs(s2.c.getArea(size) - i10) - Math.abs(s2.c.getArea(size2) - i10);
    }

    public static Integer d(Size size) {
        for (Map.Entry entry : f4042c.entrySet()) {
            if (androidx.camera.core.impl.utils.a.hasMatchingAspectRatio(size, (Rational) entry.getValue(), s2.c.RESOLUTION_QVGA)) {
                return (Integer) entry.getKey();
            }
        }
        return null;
    }

    public static w e(Size size) {
        for (Map.Entry entry : f4041b.entrySet()) {
            if (((Range) entry.getValue()).contains(Integer.valueOf(size.getHeight()))) {
                return (w) entry.getKey();
            }
        }
        return null;
    }

    public final void b(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            List listF = f((w) entry.getKey(), -1);
            Objects.requireNonNull(listF);
            listF.add((Size) entry.getValue());
        }
    }

    public final void c(List list) {
        Integer numD;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Size size = (Size) it.next();
            w wVarE = e(size);
            if (wVarE != null && (numD = d(size)) != null) {
                List listF = f(wVarE, numD.intValue());
                Objects.requireNonNull(listF);
                listF.add(size);
            }
        }
    }

    public final List f(w wVar, int i10) {
        return (List) this.f4043a.get(a.c(wVar, i10));
    }

    public List g(w wVar, int i10) {
        List listF = f(wVar, i10);
        return listF != null ? new ArrayList(listF) : new ArrayList(0);
    }

    public final void h(Map map) {
        for (Map.Entry entry : this.f4043a.entrySet()) {
            Size size = (Size) map.get(((a) entry.getKey()).b());
            if (size != null) {
                final int area = s2.c.getArea(size);
                Collections.sort((List) entry.getValue(), new Comparator() { // from class: androidx.camera.video.x
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        return y.a(area, (Size) obj, (Size) obj2);
                    }
                });
            }
        }
    }
}
