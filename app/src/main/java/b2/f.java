package b2;

import androidx.camera.core.e2;
import androidx.camera.core.impl.c3;
import androidx.camera.core.impl.d3;
import androidx.camera.core.impl.e3;
import androidx.camera.core.impl.g3;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile g3 f16077a;

    static {
        e3.instance().observe(androidx.camera.core.impl.utils.executor.c.directExecutor(), new androidx.core.util.b() { // from class: b2.e
            @Override // androidx.core.util.b
            public final void accept(Object obj) {
                f.a((d3) obj);
            }
        });
    }

    public static /* synthetic */ void a(d3 d3Var) {
        f16077a = new g3(g.a(d3Var));
        e2.d("DeviceQuirks", "camera2 DeviceQuirks = " + g3.toString(f16077a));
    }

    public static <T extends c3> T get(Class<T> cls) {
        return (T) f16077a.get(cls);
    }

    public static g3 getAll() {
        return f16077a;
    }
}
