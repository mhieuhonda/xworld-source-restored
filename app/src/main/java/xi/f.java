package xi;

import cj.h;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class f extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f47751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f47752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f47753c;

    public f(h hVar, List<cj.d> list, Object obj) {
        this.f47751a = hVar;
        this.f47753c = list;
        this.f47752b = obj;
    }

    @Override // cj.h
    public void evaluate() throws Throwable {
        Iterator it = this.f47753c.iterator();
        while (it.hasNext()) {
            ((cj.d) it.next()).invokeExplosively(this.f47752b, new Object[0]);
        }
        this.f47751a.evaluate();
    }
}
