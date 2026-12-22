package androidx.camera.core.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class p3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f2837a;

    public p3() {
        this.f2837a = new ArrayList();
    }

    public static void a(List list, int i10, int[] iArr, int i11) {
        if (i11 >= iArr.length) {
            list.add((int[]) iArr.clone());
            return;
        }
        for (int i12 = 0; i12 < i10; i12++) {
            int i13 = 0;
            while (true) {
                if (i13 >= i11) {
                    iArr[i11] = i12;
                    a(list, i10, iArr, i11 + 1);
                    break;
                } else if (i12 == iArr[i13]) {
                    break;
                } else {
                    i13++;
                }
            }
        }
    }

    public boolean addSurfaceConfig(SurfaceConfig surfaceConfig) {
        return this.f2837a.add(surfaceConfig);
    }

    public final List b(int i10) {
        ArrayList arrayList = new ArrayList();
        a(arrayList, i10, new int[i10], 0);
        return arrayList;
    }

    public List<SurfaceConfig> getOrderedSupportedSurfaceConfigList(List<SurfaceConfig> list) {
        int i10;
        if (list.isEmpty()) {
            return new ArrayList();
        }
        if (list.size() != this.f2837a.size()) {
            return null;
        }
        List listB = b(this.f2837a.size());
        SurfaceConfig[] surfaceConfigArr = new SurfaceConfig[list.size()];
        Iterator it = listB.iterator();
        while (true) {
            i10 = 0;
            if (!it.hasNext()) {
                break;
            }
            int[] iArr = (int[]) it.next();
            boolean zIsSupported = true;
            while (i10 < this.f2837a.size()) {
                if (iArr[i10] < list.size()) {
                    zIsSupported &= ((SurfaceConfig) this.f2837a.get(i10)).isSupported(list.get(iArr[i10]));
                    if (!zIsSupported) {
                        break;
                    }
                    surfaceConfigArr[iArr[i10]] = (SurfaceConfig) this.f2837a.get(i10);
                }
                i10++;
            }
            if (zIsSupported) {
                i10 = 1;
                break;
            }
        }
        if (i10 != 0) {
            return Arrays.asList(surfaceConfigArr);
        }
        return null;
    }

    public List<SurfaceConfig> getSurfaceConfigList() {
        return this.f2837a;
    }

    public boolean removeSurfaceConfig(SurfaceConfig surfaceConfig) {
        return this.f2837a.remove(surfaceConfig);
    }

    public p3(SurfaceConfig... surfaceConfigArr) {
        ArrayList arrayList = new ArrayList();
        this.f2837a = arrayList;
        Collections.addAll(arrayList, surfaceConfigArr);
    }
}
