package androidx.camera.core.impl;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class k2 implements androidx.camera.core.v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2759a;

    public k2(int i10) {
        this.f2759a = i10;
    }

    @Override // androidx.camera.core.v
    public List<androidx.camera.core.y> filter(List<androidx.camera.core.y> list) {
        ArrayList arrayList = new ArrayList();
        for (androidx.camera.core.y yVar : list) {
            androidx.core.util.i.checkArgument(yVar instanceof j0, "The camera info doesn't contain internal implementation.");
            if (yVar.getLensFacing() == this.f2759a) {
                arrayList.add(yVar);
            }
        }
        return arrayList;
    }

    @Override // androidx.camera.core.v
    public /* bridge */ /* synthetic */ a2 getIdentifier() {
        return androidx.camera.core.u.a(this);
    }

    public int getLensFacing() {
        return this.f2759a;
    }
}
