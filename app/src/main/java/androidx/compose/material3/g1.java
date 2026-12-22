package androidx.compose.material3;

import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f7436a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f7437b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.compose.runtime.g2 f7438c;

    public final Object getCurrent() {
        return this.f7436a;
    }

    @NotNull
    public final List<f1> getItems() {
        return this.f7437b;
    }

    public final androidx.compose.runtime.g2 getScope() {
        return this.f7438c;
    }

    public final void setCurrent(Object obj) {
        this.f7436a = obj;
    }

    public final void setItems(@NotNull List<f1> list) {
        this.f7437b = list;
    }

    public final void setScope(androidx.compose.runtime.g2 g2Var) {
        this.f7438c = g2Var;
    }
}
