package androidx.compose.ui.modifier;

import androidx.compose.runtime.j3;
import androidx.compose.runtime.s1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class p extends g {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f9441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s1 f9442b;

    public p(@NotNull c cVar) {
        super(null);
        this.f9441a = cVar;
        this.f9442b = j3.mutableStateOf$default(null, null, 2, null);
    }

    public final Object a() {
        return this.f9442b.getValue();
    }

    public final void b(Object obj) {
        this.f9442b.setValue(obj);
    }

    @Override // androidx.compose.ui.modifier.g
    public boolean contains$ui_release(@NotNull c cVar) {
        return cVar == this.f9441a;
    }

    public final void forceValue$ui_release(Object obj) {
        b(obj);
    }

    @Override // androidx.compose.ui.modifier.g
    public <T> T get$ui_release(@NotNull c cVar) {
        if (cVar != this.f9441a) {
            throw new IllegalStateException("Check failed.");
        }
        T t10 = (T) a();
        if (t10 == null) {
            return null;
        }
        return t10;
    }

    @Override // androidx.compose.ui.modifier.g
    /* JADX INFO: renamed from: set$ui_release */
    public <T> void mo3047set$ui_release(@NotNull c cVar, T t10) {
        if (cVar != this.f9441a) {
            throw new IllegalStateException("Check failed.");
        }
        b(t10);
    }
}
