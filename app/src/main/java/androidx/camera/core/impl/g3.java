package androidx.camera.core.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class g3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f2738a;

    public g3(List<c3> list) {
        this.f2738a = new ArrayList(list);
    }

    public static String toString(g3 g3Var) {
        ArrayList arrayList = new ArrayList();
        Iterator it = g3Var.f2738a.iterator();
        while (it.hasNext()) {
            arrayList.add(((c3) it.next()).getClass().getSimpleName());
        }
        return f3.a(" | ", arrayList);
    }

    public void addQuirkForTesting(c3 c3Var) {
        this.f2738a.add(c3Var);
    }

    public boolean contains(Class<? extends c3> cls) {
        Iterator it = this.f2738a.iterator();
        while (it.hasNext()) {
            if (cls.isAssignableFrom(((c3) it.next()).getClass())) {
                return true;
            }
        }
        return false;
    }

    public <T extends c3> T get(Class<T> cls) {
        for (T t10 : this.f2738a) {
            if (t10.getClass() == cls) {
                return t10;
            }
        }
        return null;
    }

    public <T extends c3> List<T> getAll(Class<T> cls) {
        ArrayList arrayList = new ArrayList();
        for (c3 c3Var : this.f2738a) {
            if (cls.isAssignableFrom(c3Var.getClass())) {
                arrayList.add(c3Var);
            }
        }
        return arrayList;
    }
}
