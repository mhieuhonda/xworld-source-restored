package androidx.compose.ui.modifier;

import androidx.compose.runtime.g3;
import androidx.compose.runtime.snapshots.t;
import kotlin.Pair;
import kotlin.collections.c1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class n extends g {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f9440a;

    public n(@NotNull Pair<? extends c, ? extends Object>... pairArr) {
        super(null);
        t tVarMutableStateMapOf = g3.mutableStateMapOf();
        this.f9440a = tVarMutableStateMapOf;
        tVarMutableStateMapOf.putAll(c1.toMap(pairArr));
    }

    @Override // androidx.compose.ui.modifier.g
    public boolean contains$ui_release(@NotNull c cVar) {
        return this.f9440a.containsKey(cVar);
    }

    @Override // androidx.compose.ui.modifier.g
    public <T> T get$ui_release(@NotNull c cVar) {
        T t10 = (T) this.f9440a.get(cVar);
        if (t10 == null) {
            return null;
        }
        return t10;
    }

    @Override // androidx.compose.ui.modifier.g
    /* JADX INFO: renamed from: set$ui_release */
    public <T> void mo3047set$ui_release(@NotNull c cVar, T t10) {
        this.f9440a.put(cVar, t10);
    }
}
