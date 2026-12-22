package kotlin.reflect.jvm.internal;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f32376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ClassLoader f32378c;

    public s(@NotNull ClassLoader classLoader) {
        Intrinsics.checkNotNullParameter(classLoader, "classLoader");
        this.f32376a = new WeakReference(classLoader);
        this.f32377b = System.identityHashCode(classLoader);
        this.f32378c = classLoader;
    }

    public boolean equals(Object obj) {
        return (obj instanceof s) && this.f32376a.get() == ((s) obj).f32376a.get();
    }

    public int hashCode() {
        return this.f32377b;
    }

    public final void setTemporaryStrongRef(ClassLoader classLoader) {
        this.f32378c = classLoader;
    }

    @NotNull
    public String toString() {
        String string;
        ClassLoader classLoader = (ClassLoader) this.f32376a.get();
        return (classLoader == null || (string = classLoader.toString()) == null) ? "<null>" : string;
    }
}
