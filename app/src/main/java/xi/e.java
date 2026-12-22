package xi;

import cj.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.junit.runners.model.MultipleFailureException;

/* JADX INFO: loaded from: classes7.dex */
public class e extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f47748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f47749b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f47750c;

    public e(h hVar, List<cj.d> list, Object obj) {
        this.f47748a = hVar;
        this.f47750c = list;
        this.f47749b = obj;
    }

    @Override // cj.h
    public void evaluate() throws Exception {
        ArrayList arrayList = new ArrayList();
        try {
            this.f47748a.evaluate();
            Iterator it = this.f47750c.iterator();
            while (it.hasNext()) {
                try {
                    ((cj.d) it.next()).invokeExplosively(this.f47749b, new Object[0]);
                } catch (Throwable th2) {
                    arrayList.add(th2);
                }
            }
        } catch (Throwable th3) {
            try {
                arrayList.add(th3);
                Iterator it2 = this.f47750c.iterator();
                while (it2.hasNext()) {
                    try {
                        ((cj.d) it2.next()).invokeExplosively(this.f47749b, new Object[0]);
                    } catch (Throwable th4) {
                        arrayList.add(th4);
                    }
                }
            } catch (Throwable th5) {
                Iterator it3 = this.f47750c.iterator();
                while (it3.hasNext()) {
                    try {
                        ((cj.d) it3.next()).invokeExplosively(this.f47749b, new Object[0]);
                    } catch (Throwable th6) {
                        arrayList.add(th6);
                    }
                }
                throw th5;
            }
        }
        MultipleFailureException.assertEmpty(arrayList);
    }
}
