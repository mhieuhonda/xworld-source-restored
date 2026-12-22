package androidx.compose.ui.node;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class t0 {
    public static final int $stable = androidx.compose.runtime.collection.b.$stable;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.runtime.collection.b f9666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function0 f9667b;

    public t0(@NotNull androidx.compose.runtime.collection.b bVar, @NotNull Function0<Unit> function0) {
        this.f9666a = bVar;
        this.f9667b = function0;
    }

    public final void add(int i10, Object obj) {
        this.f9666a.add(i10, obj);
        this.f9667b.invoke();
    }

    @NotNull
    public final List<Object> asList() {
        return this.f9666a.asMutableList();
    }

    public final void clear() {
        this.f9666a.clear();
        this.f9667b.invoke();
    }

    public final void forEach(@NotNull Function1<Object, Unit> function1) {
        androidx.compose.runtime.collection.b vector = getVector();
        int size = vector.getSize();
        if (size > 0) {
            Object[] content = vector.getContent();
            int i10 = 0;
            do {
                function1.invoke(content[i10]);
                i10++;
            } while (i10 < size);
        }
    }

    public final Object get(int i10) {
        return this.f9666a.getContent()[i10];
    }

    @NotNull
    public final Function0<Unit> getOnVectorMutated() {
        return this.f9667b;
    }

    public final int getSize() {
        return this.f9666a.getSize();
    }

    @NotNull
    public final androidx.compose.runtime.collection.b getVector() {
        return this.f9666a;
    }

    public final Object removeAt(int i10) {
        Object objRemoveAt = this.f9666a.removeAt(i10);
        this.f9667b.invoke();
        return objRemoveAt;
    }
}
