package yi;

import androidx.appcompat.app.d0;
import cj.h;
import java.util.Iterator;
import org.junit.runner.Description;

/* JADX INFO: loaded from: classes7.dex */
public class b extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f47960a;

    public b(h hVar, Iterable<c> iterable, Description description) {
        this.f47960a = a(hVar, iterable, description);
    }

    public static h a(h hVar, Iterable iterable, Description description) {
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return hVar;
        }
        d0.a(it.next());
        throw null;
    }

    @Override // cj.h
    public void evaluate() throws Throwable {
        this.f47960a.evaluate();
    }
}
