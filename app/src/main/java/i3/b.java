package i3;

import androidx.camera.core.e2;
import androidx.camera.core.impl.c3;
import androidx.camera.core.impl.d3;
import androidx.camera.core.impl.e3;
import androidx.camera.core.impl.g3;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile g3 f25597a;

    static {
        e3.instance().observe(androidx.camera.core.impl.utils.executor.c.directExecutor(), new androidx.core.util.b() { // from class: i3.a
            @Override // androidx.core.util.b
            public final void accept(Object obj) {
                b.a((d3) obj);
            }
        });
    }

    public static /* synthetic */ void a(d3 d3Var) {
        f25597a = new g3(c.a(d3Var));
        e2.d("DeviceQuirks", "view DeviceQuirks = " + g3.toString(f25597a));
    }

    public static <T extends c3> T get(Class<T> cls) {
        return (T) f25597a.get(cls);
    }
}
