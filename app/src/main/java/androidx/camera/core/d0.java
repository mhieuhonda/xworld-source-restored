package androidx.camera.core;

import androidx.camera.core.impl.CameraInternal;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class d0 {
    public static final int LENS_FACING_BACK = 1;
    public static final int LENS_FACING_EXTERNAL = 2;
    public static final int LENS_FACING_FRONT = 0;
    public static final int LENS_FACING_UNKNOWN = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f2500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2501b;
    public static final d0 DEFAULT_FRONT_CAMERA = new a().requireLensFacing(0).build();
    public static final d0 DEFAULT_BACK_CAMERA = new a().requireLensFacing(1).build();

    public d0(LinkedHashSet linkedHashSet, String str) {
        this.f2500a = linkedHashSet;
        this.f2501b = str;
    }

    public static /* synthetic */ List a(w[] wVarArr, List list) {
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        for (w wVar : wVarArr) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    y yVar = (y) it.next();
                    if (Objects.equals(yVar.getCameraIdentifier(), wVar) && !hashSet.contains(wVar)) {
                        arrayList.add(yVar);
                        hashSet.add(wVar);
                        break;
                    }
                }
            }
        }
        return arrayList;
    }

    public static d0 of(final w... wVarArr) {
        if (wVarArr == null || wVarArr.length == 0) {
            throw new IllegalArgumentException("At least one CameraIdentifier must be provided.");
        }
        a aVar = new a();
        aVar.addCameraFilter(new v() { // from class: androidx.camera.core.c0
            @Override // androidx.camera.core.v
            public final List filter(List list) {
                return d0.a(wVarArr, list);
            }

            @Override // androidx.camera.core.v
            public /* synthetic */ androidx.camera.core.impl.a2 getIdentifier() {
                return u.a(this);
            }
        });
        return aVar.build();
    }

    public final String b(Set set) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Cams:");
        sb2.append(set.size());
        Iterator it = set.iterator();
        while (it.hasNext()) {
            androidx.camera.core.impl.j0 cameraInfoInternal = ((CameraInternal) it.next()).getCameraInfoInternal();
            sb2.append(String.format(" Id:%s  Lens:%s", cameraInfoInternal.getCameraId(), Integer.valueOf(cameraInfoInternal.getLensFacing())));
        }
        return sb2.toString();
    }

    public final String c() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.format("PhyId:%s  Filters:%s", this.f2501b, Integer.valueOf(this.f2500a.size())));
        for (v vVar : this.f2500a) {
            sb2.append(" Id:");
            sb2.append(vVar.getIdentifier());
            if (vVar instanceof androidx.camera.core.impl.k2) {
                sb2.append(" LensFilter:");
                sb2.append(((androidx.camera.core.impl.k2) vVar).getLensFacing());
            }
        }
        return sb2.toString();
    }

    public List<y> filter(List<y> list) {
        List<y> arrayList = new ArrayList<>(list);
        Iterator it = this.f2500a.iterator();
        while (it.hasNext()) {
            arrayList = ((v) it.next()).filter(DesugarCollections.unmodifiableList(arrayList));
        }
        arrayList.retainAll(list);
        return arrayList;
    }

    public LinkedHashSet<v> getCameraFilterSet() {
        return this.f2500a;
    }

    public Integer getLensFacing() {
        Integer num = null;
        for (v vVar : this.f2500a) {
            if (vVar instanceof androidx.camera.core.impl.k2) {
                Integer numValueOf = Integer.valueOf(((androidx.camera.core.impl.k2) vVar).getLensFacing());
                if (num == null) {
                    num = numValueOf;
                } else if (!num.equals(numValueOf)) {
                    throw new IllegalStateException("Multiple conflicting lens facing requirements exist.");
                }
            }
        }
        return num;
    }

    public String getPhysicalCameraId() {
        return this.f2501b;
    }

    public CameraInternal select(LinkedHashSet<CameraInternal> linkedHashSet) {
        Iterator<CameraInternal> it = filter(linkedHashSet).iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new IllegalArgumentException(String.format("No available camera can be found. %s %s", b(linkedHashSet), c()));
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final LinkedHashSet f2502a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f2503b;

        public a() {
            this.f2502a = new LinkedHashSet();
        }

        public static a fromSelector(d0 d0Var) {
            return new a(d0Var.getCameraFilterSet());
        }

        public a addCameraFilter(v vVar) {
            this.f2502a.add(vVar);
            return this;
        }

        public d0 build() {
            return new d0(this.f2502a, this.f2503b);
        }

        public a requireLensFacing(int i10) {
            androidx.core.util.i.checkState(i10 != -1, "The specified lens facing is invalid.");
            this.f2502a.add(new androidx.camera.core.impl.k2(i10));
            return this;
        }

        public a setPhysicalCameraId(String str) {
            this.f2503b = str;
            return this;
        }

        public a(LinkedHashSet linkedHashSet) {
            this.f2502a = new LinkedHashSet(linkedHashSet);
        }
    }

    public LinkedHashSet<CameraInternal> filter(LinkedHashSet<CameraInternal> linkedHashSet) {
        ArrayList arrayList = new ArrayList();
        Iterator<CameraInternal> it = linkedHashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getCameraInfo());
        }
        List<y> listFilter = filter(arrayList);
        LinkedHashSet<CameraInternal> linkedHashSet2 = new LinkedHashSet<>();
        for (CameraInternal cameraInternal : linkedHashSet) {
            if (listFilter.contains(cameraInternal.getCameraInfo())) {
                linkedHashSet2.add(cameraInternal);
            }
        }
        return linkedHashSet2;
    }
}
