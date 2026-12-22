package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f30796b;

    public f1(@NotNull String name, boolean z10) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f30795a = name;
        this.f30796b = z10;
    }

    public Integer compareTo(@NotNull f1 visibility) {
        Intrinsics.checkNotNullParameter(visibility, "visibility");
        return e1.INSTANCE.compareLocal$compiler_common(this, visibility);
    }

    @NotNull
    public String getInternalDisplayName() {
        return this.f30795a;
    }

    public final boolean isPublicAPI() {
        return this.f30796b;
    }

    @NotNull
    public f1 normalize() {
        return this;
    }

    @NotNull
    public final String toString() {
        return getInternalDisplayName();
    }
}
