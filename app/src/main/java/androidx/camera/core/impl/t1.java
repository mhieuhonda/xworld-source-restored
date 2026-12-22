package androidx.camera.core.impl;

import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class t1 {

    @NotNull
    public static final t1 INSTANCE = new t1();

    public static final boolean canResolve(@NotNull androidx.camera.core.p0 dynamicRangeToTest, @NotNull Set<androidx.camera.core.p0> fullySpecifiedDynamicRanges) {
        Object next;
        Intrinsics.checkNotNullParameter(dynamicRangeToTest, "dynamicRangeToTest");
        Intrinsics.checkNotNullParameter(fullySpecifiedDynamicRanges, "fullySpecifiedDynamicRanges");
        if (dynamicRangeToTest.isFullySpecified()) {
            return fullySpecifiedDynamicRanges.contains(dynamicRangeToTest);
        }
        Iterator<T> it = fullySpecifiedDynamicRanges.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (INSTANCE.c(dynamicRangeToTest, (androidx.camera.core.p0) next)) {
                break;
            }
        }
        return next != null;
    }

    @NotNull
    public static final Set<androidx.camera.core.p0> findAllPossibleMatches(@NotNull Set<androidx.camera.core.p0> dynamicRangesToTest, @NotNull Set<androidx.camera.core.p0> fullySpecifiedDynamicRanges) {
        Intrinsics.checkNotNullParameter(dynamicRangesToTest, "dynamicRangesToTest");
        Intrinsics.checkNotNullParameter(fullySpecifiedDynamicRanges, "fullySpecifiedDynamicRanges");
        if (dynamicRangesToTest.isEmpty()) {
            throw new IllegalArgumentException("Candidate dynamic range set must contain at least 1 candidate dynamic range.");
        }
        Set setCreateSetBuilder = kotlin.collections.l1.createSetBuilder();
        for (androidx.camera.core.p0 p0Var : dynamicRangesToTest) {
            if (!p0Var.isFullySpecified()) {
                for (androidx.camera.core.p0 p0Var2 : fullySpecifiedDynamicRanges) {
                    if (INSTANCE.c(p0Var, p0Var2)) {
                        setCreateSetBuilder.add(p0Var2);
                    }
                }
            } else if (fullySpecifiedDynamicRanges.contains(p0Var)) {
                setCreateSetBuilder.add(p0Var);
            }
        }
        return kotlin.collections.l1.build(setCreateSetBuilder);
    }

    public final boolean a(androidx.camera.core.p0 p0Var, androidx.camera.core.p0 p0Var2) {
        androidx.core.util.i.checkState(p0Var2.isFullySpecified(), "Fully specified range is not actually fully specified.");
        return p0Var.getBitDepth() == 0 || p0Var.getBitDepth() == p0Var2.getBitDepth();
    }

    public final boolean b(androidx.camera.core.p0 p0Var, androidx.camera.core.p0 p0Var2) {
        androidx.core.util.i.checkState(p0Var2.isFullySpecified(), "Fully specified range is not actually fully specified.");
        int encoding = p0Var.getEncoding();
        if (encoding == 0) {
            return true;
        }
        int encoding2 = p0Var2.getEncoding();
        return (encoding == 2 && encoding2 != 1) || encoding == encoding2;
    }

    public final boolean c(androidx.camera.core.p0 p0Var, androidx.camera.core.p0 p0Var2) {
        return a(p0Var, p0Var2) && b(p0Var, p0Var2);
    }
}
