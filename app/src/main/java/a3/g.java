package a3;

import android.util.Size;
import androidx.camera.core.impl.u1;
import androidx.camera.core.impl.w1;
import androidx.camera.core.p0;
import androidx.camera.video.internal.encoder.r1;
import androidx.camera.video.n;
import androidx.camera.video.w;
import androidx.core.util.i;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class g implements u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u1 f132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f135d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final r1.a f136e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map f137f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Map f138g = new HashMap();

    public g(u1 u1Var, Collection<w> collection, Collection<p0> collection2, Collection<Size> collection3, r1.a aVar) {
        a(collection2);
        this.f132a = u1Var;
        this.f133b = new HashSet(collection);
        this.f135d = new HashSet(collection2);
        this.f134c = new HashSet(collection3);
        this.f136e = aVar;
    }

    public static void a(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            p0 p0Var = (p0) it.next();
            if (!p0Var.isFullySpecified()) {
                throw new IllegalArgumentException("Contains non-fully specified DynamicRange: " + p0Var);
            }
        }
    }

    private w1 e(int i10) {
        if (this.f137f.containsKey(Integer.valueOf(i10))) {
            return (w1) this.f137f.get(Integer.valueOf(i10));
        }
        w1 all = this.f132a.getAll(i10);
        w.b bVarC = c(i10);
        if (bVarC != null && !f(all)) {
            all = h(all, b(bVarC));
        }
        this.f137f.put(Integer.valueOf(i10), all);
        return all;
    }

    public static boolean g(w1 w1Var, p0 p0Var) {
        if (w1Var == null) {
            return false;
        }
        Iterator<w1.c> it = w1Var.getVideoProfiles().iterator();
        while (it.hasNext()) {
            if (e3.b.isHdrSettingsMatched(it.next(), p0Var)) {
                return true;
            }
        }
        return false;
    }

    public static w1 h(w1 w1Var, w1 w1Var2) {
        if (w1Var == null && w1Var2 == null) {
            return null;
        }
        int defaultDurationSeconds = w1Var != null ? w1Var.getDefaultDurationSeconds() : w1Var2.getDefaultDurationSeconds();
        int recommendedFileFormat = w1Var != null ? w1Var.getRecommendedFileFormat() : w1Var2.getRecommendedFileFormat();
        List<w1.a> audioProfiles = w1Var != null ? w1Var.getAudioProfiles() : w1Var2.getAudioProfiles();
        ArrayList arrayList = new ArrayList();
        if (w1Var != null) {
            arrayList.addAll(w1Var.getVideoProfiles());
        }
        if (w1Var2 != null) {
            arrayList.addAll(w1Var2.getVideoProfiles());
        }
        return w1.b.create(defaultDurationSeconds, recommendedFileFormat, audioProfiles, arrayList);
    }

    public final w1 b(w.b bVar) {
        h hVarFindNearestHigherSupportedEncoderProfilesFor;
        i.checkArgument(this.f133b.contains(bVar));
        w1 all = this.f132a.getAll(bVar.getQualityValue(1));
        for (Size size : bVar.getTypicalSizes()) {
            if (this.f134c.contains(size)) {
                TreeMap treeMap = new TreeMap(new androidx.camera.core.impl.utils.f());
                ArrayList arrayList = new ArrayList();
                for (p0 p0Var : this.f135d) {
                    if (!g(all, p0Var) && (hVarFindNearestHigherSupportedEncoderProfilesFor = d(p0Var).findNearestHigherSupportedEncoderProfilesFor(size)) != null) {
                        w1.c defaultVideoProfile = hVarFindNearestHigherSupportedEncoderProfilesFor.getDefaultVideoProfile();
                        r1 r1VarFind = this.f136e.find(defaultVideoProfile.getMediaType());
                        if (r1VarFind != null && r1VarFind.isSizeSupportedAllowSwapping(size.getWidth(), size.getHeight())) {
                            treeMap.put(defaultVideoProfile.getResolution(), hVarFindNearestHigherSupportedEncoderProfilesFor);
                            arrayList.add(e3.c.deriveVideoProfile(defaultVideoProfile, size, r1VarFind.getSupportedBitrateRange()));
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    w1 w1Var = (w1) s2.c.findNearestHigherFor(size, treeMap);
                    Objects.requireNonNull(w1Var);
                    w1 w1Var2 = w1Var;
                    return w1.b.create(w1Var2.getDefaultDurationSeconds(), w1Var2.getRecommendedFileFormat(), w1Var2.getAudioProfiles(), arrayList);
                }
            }
        }
        return null;
    }

    public final w.b c(int i10) {
        Iterator it = this.f133b.iterator();
        while (it.hasNext()) {
            w.b bVar = (w.b) ((w) it.next());
            if (bVar.getQualityValue(1) == i10) {
                return bVar;
            }
        }
        return null;
    }

    public final n d(p0 p0Var) {
        if (this.f138g.containsKey(p0Var)) {
            n nVar = (n) this.f138g.get(p0Var);
            Objects.requireNonNull(nVar);
            return nVar;
        }
        n nVar2 = new n(new d(this.f132a, p0Var), 1);
        this.f138g.put(p0Var, nVar2);
        return nVar2;
    }

    public final boolean f(w1 w1Var) {
        if (w1Var == null) {
            return false;
        }
        Iterator it = this.f135d.iterator();
        while (it.hasNext()) {
            if (!g(w1Var, (p0) it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.camera.core.impl.u1
    public w1 getAll(int i10) {
        return e(i10);
    }

    @Override // androidx.camera.core.impl.u1
    public boolean hasProfile(int i10) {
        return e(i10) != null;
    }
}
