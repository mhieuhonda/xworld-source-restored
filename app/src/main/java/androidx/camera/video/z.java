package androidx.camera.video;

import android.annotation.SuppressLint;
import android.util.Size;
import androidx.camera.core.e2;
import androidx.camera.video.o;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f4047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f4048b;

    public z(List list, o oVar) {
        androidx.core.util.i.checkArgument((list.isEmpty() && oVar == o.f3975a) ? false : true, "No preferred quality and fallback strategy.");
        this.f4047a = DesugarCollections.unmodifiableList(new ArrayList(list));
        this.f4048b = oVar;
    }

    public static void b(w wVar) {
        androidx.core.util.i.checkArgument(w.a(wVar), "Invalid quality: " + wVar);
    }

    public static void c(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            w wVar = (w) it.next();
            androidx.core.util.i.checkArgument(w.a(wVar), "qualities contain invalid quality: " + wVar);
        }
    }

    public static Size d(a3.h hVar) {
        return hVar.getDefaultVideoProfile().getResolution();
    }

    public static z from(w wVar) {
        return from(wVar, o.f3975a);
    }

    public static z fromOrderedList(List<w> list) {
        return fromOrderedList(list, o.f3975a);
    }

    public static Map<w, Size> getQualityToResolutionMap(h1 h1Var, androidx.camera.core.p0 p0Var) {
        HashMap map = new HashMap();
        for (w wVar : h1Var.getSupportedQualities(p0Var)) {
            a3.h profiles = h1Var.getProfiles(wVar, p0Var);
            Objects.requireNonNull(profiles);
            map.put(wVar, d(profiles));
        }
        return map;
    }

    public static Size getResolution(androidx.camera.core.y yVar, w wVar) {
        b(wVar);
        a3.h profiles = Recorder.getVideoCapabilities(yVar).getProfiles(wVar, androidx.camera.core.p0.SDR);
        if (profiles != null) {
            return d(profiles);
        }
        return null;
    }

    @Deprecated
    public static List<w> getSupportedQualities(androidx.camera.core.y yVar) {
        return Recorder.getVideoCapabilities(yVar).getSupportedQualities(androidx.camera.core.p0.SDR);
    }

    @Deprecated
    public static boolean isQualitySupported(androidx.camera.core.y yVar, w wVar) {
        return Recorder.getVideoCapabilities(yVar).isQualitySupported(wVar, androidx.camera.core.p0.SDR);
    }

    public final void a(List list, Set set) {
        if (list.isEmpty() || set.containsAll(list)) {
            return;
        }
        e2.d("QualitySelector", "Select quality by fallbackStrategy = " + this.f4048b);
        o oVar = this.f4048b;
        if (oVar == o.f3975a) {
            return;
        }
        androidx.core.util.i.checkState(oVar instanceof o.b, "Currently only support type RuleStrategy");
        o.b bVar = (o.b) this.f4048b;
        List<w> sortedQualities = w.getSortedQualities();
        w wVarA = bVar.a() == w.HIGHEST ? sortedQualities.get(0) : bVar.a() == w.LOWEST ? sortedQualities.get(sortedQualities.size() - 1) : bVar.a();
        int iIndexOf = sortedQualities.indexOf(wVarA);
        androidx.core.util.i.checkState(iIndexOf != -1);
        ArrayList arrayList = new ArrayList();
        for (int i10 = iIndexOf - 1; i10 >= 0; i10--) {
            w wVar = sortedQualities.get(i10);
            if (list.contains(wVar)) {
                arrayList.add(wVar);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i11 = iIndexOf + 1; i11 < sortedQualities.size(); i11++) {
            w wVar2 = sortedQualities.get(i11);
            if (list.contains(wVar2)) {
                arrayList2.add(wVar2);
            }
        }
        e2.d("QualitySelector", "sizeSortedQualities = " + sortedQualities + ", fallback quality = " + wVarA + ", largerQualities = " + arrayList + ", smallerQualities = " + arrayList2);
        int iB = bVar.b();
        if (iB != 0) {
            if (iB == 1) {
                set.addAll(arrayList);
                set.addAll(arrayList2);
                return;
            }
            if (iB == 2) {
                set.addAll(arrayList);
                return;
            }
            if (iB != 3) {
                if (iB == 4) {
                    set.addAll(arrayList2);
                    return;
                }
                throw new AssertionError("Unhandled fallback strategy: " + this.f4048b);
            }
            set.addAll(arrayList2);
            set.addAll(arrayList);
        }
    }

    @SuppressLint({"UsesNonDefaultVisibleForTesting"})
    public List<w> getPrioritizedQualities(List<w> list) {
        if (list.isEmpty()) {
            e2.w("QualitySelector", "No supported quality on the device.");
            return new ArrayList();
        }
        e2.d("QualitySelector", "supportedQualities = " + list);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = this.f4047a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            w wVar = (w) it.next();
            if (wVar == w.HIGHEST) {
                linkedHashSet.addAll(list);
                break;
            }
            if (wVar == w.LOWEST) {
                ArrayList arrayList = new ArrayList(list);
                Collections.reverse(arrayList);
                linkedHashSet.addAll(arrayList);
                break;
            }
            if (list.contains(wVar)) {
                linkedHashSet.add(wVar);
            } else {
                e2.w("QualitySelector", "quality is not supported and will be ignored: " + wVar);
            }
        }
        a(list, linkedHashSet);
        return new ArrayList(linkedHashSet);
    }

    public String toString() {
        return "QualitySelector{preferredQualities=" + this.f4047a + ", fallbackStrategy=" + this.f4048b + "}";
    }

    public static z from(w wVar, o oVar) {
        androidx.core.util.i.checkNotNull(wVar, "quality cannot be null");
        androidx.core.util.i.checkNotNull(oVar, "fallbackStrategy cannot be null");
        b(wVar);
        return new z(Collections.singletonList(wVar), oVar);
    }

    public static z fromOrderedList(List<w> list, o oVar) {
        androidx.core.util.i.checkNotNull(list, "qualities cannot be null");
        androidx.core.util.i.checkNotNull(oVar, "fallbackStrategy cannot be null");
        androidx.core.util.i.checkArgument(!list.isEmpty(), "qualities cannot be empty");
        c(list);
        return new z(list, oVar);
    }
}
