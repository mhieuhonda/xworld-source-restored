package c3;

import androidx.camera.core.e2;
import androidx.camera.core.impl.c3;
import androidx.camera.core.impl.d3;
import androidx.camera.core.impl.e3;
import androidx.camera.core.impl.g3;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile g3 f16413a;

    static {
        e3.instance().observe(androidx.camera.core.impl.utils.executor.c.directExecutor(), new androidx.core.util.b() { // from class: c3.b
            @Override // androidx.core.util.b
            public final void accept(Object obj) {
                c.a((d3) obj);
            }
        });
    }

    public static /* synthetic */ void a(d3 d3Var) {
        f16413a = new g3(d.a(d3Var));
        e2.d("DeviceQuirks", "video DeviceQuirks = " + g3.toString(f16413a));
    }

    public static <T extends c3> T get(Class<T> cls) {
        return (T) f16413a.get(cls);
    }

    public static g3 getAll() {
        return f16413a;
    }

    public static <T extends c3> List<T> getAll(Class<T> cls) {
        return f16413a.getAll(cls);
    }
}
