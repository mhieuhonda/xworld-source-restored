package androidx.activity.compose;

import kotlin.Unit;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.activity.result.c f535a;

    public final androidx.activity.result.c getLauncher() {
        return this.f535a;
    }

    public final void launch(Object obj, androidx.core.app.c cVar) {
        Unit unit;
        androidx.activity.result.c cVar2 = this.f535a;
        if (cVar2 != null) {
            cVar2.launch(obj, cVar);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            throw new IllegalStateException("Launcher has not been initialized");
        }
    }

    public final void setLauncher(androidx.activity.result.c cVar) {
        this.f535a = cVar;
    }

    public final void unregister() {
        Unit unit;
        androidx.activity.result.c cVar = this.f535a;
        if (cVar != null) {
            cVar.unregister();
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            throw new IllegalStateException("Launcher has not been initialized");
        }
    }
}
