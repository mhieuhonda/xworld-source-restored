package t5;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.k0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import z1.p;

/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f45909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f45910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f45911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f45912d;

    public f() {
        this.f45909a = new e();
        this.f45910b = new LinkedHashMap();
        this.f45911c = new LinkedHashSet();
    }

    public final void a(AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                p.a(autoCloseable);
            } catch (Exception e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    public final void addCloseable(@NotNull String key, @NotNull AutoCloseable closeable) {
        AutoCloseable autoCloseable;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(closeable, "closeable");
        if (this.f45912d) {
            a(closeable);
            return;
        }
        synchronized (this.f45909a) {
            autoCloseable = (AutoCloseable) this.f45910b.put(key, closeable);
        }
        a(autoCloseable);
    }

    public final void clear() {
        if (this.f45912d) {
            return;
        }
        this.f45912d = true;
        synchronized (this.f45909a) {
            try {
                Iterator it = this.f45910b.values().iterator();
                while (it.hasNext()) {
                    a((AutoCloseable) it.next());
                }
                Iterator it2 = this.f45911c.iterator();
                while (it2.hasNext()) {
                    a((AutoCloseable) it2.next());
                }
                this.f45911c.clear();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final <T extends AutoCloseable> T getCloseable(@NotNull String key) {
        T t10;
        Intrinsics.checkNotNullParameter(key, "key");
        synchronized (this.f45909a) {
            t10 = (T) this.f45910b.get(key);
        }
        return t10;
    }

    public f(@NotNull CoroutineScope viewModelScope) {
        Intrinsics.checkNotNullParameter(viewModelScope, "viewModelScope");
        this.f45909a = new e();
        this.f45910b = new LinkedHashMap();
        this.f45911c = new LinkedHashSet();
        addCloseable(b.VIEW_MODEL_SCOPE_KEY, b.asCloseable(viewModelScope));
    }

    public final void addCloseable(@NotNull AutoCloseable closeable) {
        Intrinsics.checkNotNullParameter(closeable, "closeable");
        if (this.f45912d) {
            a(closeable);
            return;
        }
        synchronized (this.f45909a) {
            this.f45911c.add(closeable);
            Unit unit = Unit.INSTANCE;
        }
    }

    public f(@NotNull AutoCloseable... closeables) {
        Intrinsics.checkNotNullParameter(closeables, "closeables");
        this.f45909a = new e();
        this.f45910b = new LinkedHashMap();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.f45911c = linkedHashSet;
        k0.addAll(linkedHashSet, closeables);
    }

    public f(@NotNull CoroutineScope viewModelScope, @NotNull AutoCloseable... closeables) {
        Intrinsics.checkNotNullParameter(viewModelScope, "viewModelScope");
        Intrinsics.checkNotNullParameter(closeables, "closeables");
        this.f45909a = new e();
        this.f45910b = new LinkedHashMap();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.f45911c = linkedHashSet;
        addCloseable(b.VIEW_MODEL_SCOPE_KEY, b.asCloseable(viewModelScope));
        k0.addAll(linkedHashSet, closeables);
    }
}
