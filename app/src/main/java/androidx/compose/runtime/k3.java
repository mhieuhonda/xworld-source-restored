package androidx.compose.runtime;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;

/* JADX INFO: loaded from: classes.dex */
public final class k3 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f8092a = new AtomicReference(androidx.compose.runtime.internal.h.getEmptyThreadMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f8093b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f8094c;

    public final Object get() {
        long id2 = Thread.currentThread().getId();
        return id2 == ActualAndroid_androidKt.getMainThreadId() ? this.f8094c : ((androidx.compose.runtime.internal.g) this.f8092a.get()).get(id2);
    }

    public final void set(Object obj) {
        long id2 = Thread.currentThread().getId();
        if (id2 == ActualAndroid_androidKt.getMainThreadId()) {
            this.f8094c = obj;
            return;
        }
        synchronized (this.f8093b) {
            androidx.compose.runtime.internal.g gVar = (androidx.compose.runtime.internal.g) this.f8092a.get();
            if (gVar.trySet(id2, obj)) {
                return;
            }
            this.f8092a.set(gVar.newWith(id2, obj));
            Unit unit = Unit.INSTANCE;
        }
    }
}
