package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b0 f31046a = new b0("InvalidModuleNotifier");

    public static final void moduleInvalidated(@NotNull c0 c0Var) {
        Intrinsics.checkNotNullParameter(c0Var, "<this>");
        androidx.appcompat.app.d0.a(c0Var.getCapability(f31046a));
        throw new InvalidModuleException("Accessing invalid module descriptor " + c0Var);
    }
}
