package a2;

import a2.f;
import android.hardware.camera2.params.DynamicRangeProfiles;
import androidx.camera.core.p0;
import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class g implements f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DynamicRangeProfiles f87a;

    public g(Object obj) {
        this.f87a = (DynamicRangeProfiles) obj;
    }

    public static Set b(Set set) {
        if (set.isEmpty()) {
            return Collections.EMPTY_SET;
        }
        HashSet hashSet = new HashSet(set.size());
        Iterator it = set.iterator();
        while (it.hasNext()) {
            hashSet.add(c(((Long) it.next()).longValue()));
        }
        return DesugarCollections.unmodifiableSet(hashSet);
    }

    public static p0 c(long j10) {
        return (p0) androidx.core.util.i.checkNotNull(d.profileToDynamicRange(j10), "Dynamic range profile cannot be converted to a DynamicRange object: " + j10);
    }

    public final Long a(p0 p0Var) {
        return d.dynamicRangeToFirstSupportedProfile(p0Var, this.f87a);
    }

    @Override // a2.f.a
    public Set<p0> getDynamicRangeCaptureRequestConstraints(p0 p0Var) {
        Long lA = a(p0Var);
        androidx.core.util.i.checkArgument(lA != null, "DynamicRange is not supported: " + p0Var);
        return b(this.f87a.getProfileCaptureRequestConstraints(lA.longValue()));
    }

    @Override // a2.f.a
    public Set<p0> getSupportedDynamicRanges() {
        return b(this.f87a.getSupportedProfiles());
    }

    @Override // a2.f.a
    public boolean isExtraLatencyPresent(p0 p0Var) {
        Long lA = a(p0Var);
        androidx.core.util.i.checkArgument(lA != null, "DynamicRange is not supported: " + p0Var);
        return this.f87a.isExtraLatencyPresent(lA.longValue());
    }

    @Override // a2.f.a
    public DynamicRangeProfiles unwrap() {
        return this.f87a;
    }
}
