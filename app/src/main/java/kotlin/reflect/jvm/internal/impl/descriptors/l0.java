package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f30991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f30992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l0 f30993c;

    public l0(@NotNull g classifierDescriptor, @NotNull List<? extends kotlin.reflect.jvm.internal.impl.types.c1> arguments, l0 l0Var) {
        Intrinsics.checkNotNullParameter(classifierDescriptor, "classifierDescriptor");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        this.f30991a = classifierDescriptor;
        this.f30992b = arguments;
        this.f30993c = l0Var;
    }

    @NotNull
    public final List<kotlin.reflect.jvm.internal.impl.types.c1> getArguments() {
        return this.f30992b;
    }

    @NotNull
    public final g getClassifierDescriptor() {
        return this.f30991a;
    }

    public final l0 getOuterType() {
        return this.f30993c;
    }
}
