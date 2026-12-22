package androidx.compose.runtime;

import java.util.List;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class i1 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g1 f8063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f8064b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d0 f8065c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w2 f8066d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f8067e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f8068f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final x1 f8069g;

    public i1(@NotNull g1 g1Var, Object obj, @NotNull d0 d0Var, @NotNull w2 w2Var, @NotNull c cVar, @NotNull List<? extends Pair<RecomposeScopeImpl, ? extends Object>> list, @NotNull x1 x1Var) {
        this.f8063a = g1Var;
        this.f8064b = obj;
        this.f8065c = d0Var;
        this.f8066d = w2Var;
        this.f8067e = cVar;
        this.f8068f = list;
        this.f8069g = x1Var;
    }

    @NotNull
    public final c getAnchor$runtime_release() {
        return this.f8067e;
    }

    @NotNull
    public final d0 getComposition$runtime_release() {
        return this.f8065c;
    }

    @NotNull
    public final g1 getContent$runtime_release() {
        return this.f8063a;
    }

    @NotNull
    public final List<Pair<RecomposeScopeImpl, Object>> getInvalidations$runtime_release() {
        return this.f8068f;
    }

    @NotNull
    public final x1 getLocals$runtime_release() {
        return this.f8069g;
    }

    public final Object getParameter$runtime_release() {
        return this.f8064b;
    }

    @NotNull
    public final w2 getSlotTable$runtime_release() {
        return this.f8066d;
    }

    public final void setInvalidations$runtime_release(@NotNull List<? extends Pair<RecomposeScopeImpl, ? extends Object>> list) {
        this.f8068f = list;
    }
}
