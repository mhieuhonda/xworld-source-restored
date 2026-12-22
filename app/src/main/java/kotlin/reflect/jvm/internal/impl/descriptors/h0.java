package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class h0 {
    public static final void collectPackageFragmentsOptimizedIfPossible(@NotNull g0 g0Var, @NotNull kotlin.reflect.jvm.internal.impl.name.c fqName, @NotNull Collection<f0> packageFragments) {
        Intrinsics.checkNotNullParameter(g0Var, "<this>");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(packageFragments, "packageFragments");
        if (g0Var instanceof i0) {
            ((i0) g0Var).collectPackageFragments(fqName, packageFragments);
        } else {
            packageFragments.addAll(g0Var.getPackageFragments(fqName));
        }
    }

    public static final boolean isEmpty(@NotNull g0 g0Var, @NotNull kotlin.reflect.jvm.internal.impl.name.c fqName) {
        Intrinsics.checkNotNullParameter(g0Var, "<this>");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return g0Var instanceof i0 ? ((i0) g0Var).isEmpty(fqName) : packageFragments(g0Var, fqName).isEmpty();
    }

    @NotNull
    public static final List<f0> packageFragments(@NotNull g0 g0Var, @NotNull kotlin.reflect.jvm.internal.impl.name.c fqName) {
        Intrinsics.checkNotNullParameter(g0Var, "<this>");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        ArrayList arrayList = new ArrayList();
        collectPackageFragmentsOptimizedIfPossible(g0Var, fqName, arrayList);
        return arrayList;
    }
}
