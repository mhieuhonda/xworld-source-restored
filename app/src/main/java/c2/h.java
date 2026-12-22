package c2;

import androidx.camera.camera2.internal.compat.quirk.CaptureSessionOnClosedNotCalledQuirk;
import androidx.camera.camera2.internal.p5;
import androidx.camera.core.impl.g3;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CaptureSessionOnClosedNotCalledQuirk f16386a;

    public interface a {
        void run(p5 p5Var);
    }

    public h(g3 g3Var) {
        this.f16386a = (CaptureSessionOnClosedNotCalledQuirk) g3Var.get(CaptureSessionOnClosedNotCalledQuirk.class);
    }

    public final void a(Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            p5 p5Var = (p5) it.next();
            p5Var.getStateCallback().onClosed(p5Var);
        }
    }

    public final void b(Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            p5 p5Var = (p5) it.next();
            p5Var.getStateCallback().onConfigureFailed(p5Var);
        }
    }

    public void onSessionConfigured(p5 p5Var, List<p5> list, List<p5> list2, a aVar) {
        p5 next;
        p5 next2;
        if (shouldForceClose()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<p5> it = list.iterator();
            while (it.hasNext() && (next2 = it.next()) != p5Var) {
                linkedHashSet.add(next2);
            }
            b(linkedHashSet);
        }
        aVar.run(p5Var);
        if (shouldForceClose()) {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            Iterator<p5> it2 = list2.iterator();
            while (it2.hasNext() && (next = it2.next()) != p5Var) {
                linkedHashSet2.add(next);
            }
            a(linkedHashSet2);
        }
    }

    public boolean shouldForceClose() {
        return this.f16386a != null;
    }
}
