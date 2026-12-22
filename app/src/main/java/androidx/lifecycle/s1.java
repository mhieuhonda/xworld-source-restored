package androidx.lifecycle;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public class s1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f14250a = new LinkedHashMap();

    public final void clear() {
        Iterator it = this.f14250a.values().iterator();
        while (it.hasNext()) {
            ((m1) it.next()).clear$lifecycle_viewmodel_release();
        }
        this.f14250a.clear();
    }

    public final m1 get(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (m1) this.f14250a.get(key);
    }

    @NotNull
    public final Set<String> keys() {
        return new HashSet(this.f14250a.keySet());
    }

    public final void put(@NotNull String key, @NotNull m1 viewModel) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        m1 m1Var = (m1) this.f14250a.put(key, viewModel);
        if (m1Var != null) {
            m1Var.clear$lifecycle_viewmodel_release();
        }
    }
}
