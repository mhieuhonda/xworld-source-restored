package androidx.compose.runtime.internal;

import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.g2;
import androidx.compose.runtime.k;
import androidx.compose.runtime.m;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static final int SLOTS_PER_INT = 10;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f8081a = new Object();

    public static final int bitsForSlot(int i10, int i11) {
        return i10 << (((i11 % 10) * 3) + 1);
    }

    @NotNull
    public static final a composableLambda(@NotNull k kVar, int i10, boolean z10, @NotNull Object obj) {
        ComposableLambdaImpl composableLambdaImpl;
        kVar.startMovableGroup(Integer.rotateLeft(i10, 1), f8081a);
        Object objRememberedValue = kVar.rememberedValue();
        if (objRememberedValue == k.Companion.getEmpty()) {
            composableLambdaImpl = new ComposableLambdaImpl(i10, z10, obj);
            kVar.updateRememberedValue(composableLambdaImpl);
        } else {
            Intrinsics.checkNotNull(objRememberedValue, "null cannot be cast to non-null type androidx.compose.runtime.internal.ComposableLambdaImpl");
            composableLambdaImpl = (ComposableLambdaImpl) objRememberedValue;
            composableLambdaImpl.update(obj);
        }
        kVar.endMovableGroup();
        return composableLambdaImpl;
    }

    @NotNull
    public static final a composableLambdaInstance(int i10, boolean z10, @NotNull Object obj) {
        return new ComposableLambdaImpl(i10, z10, obj);
    }

    public static final int differentBits(int i10) {
        return bitsForSlot(2, i10);
    }

    @NotNull
    public static final a rememberComposableLambda(int i10, boolean z10, @NotNull Object obj, k kVar, int i11) {
        if (m.isTraceInProgress()) {
            m.traceEventStart(-1573003438, i11, -1, "androidx.compose.runtime.internal.rememberComposableLambda (ComposableLambda.kt:628)");
        }
        Object objRememberedValue = kVar.rememberedValue();
        if (objRememberedValue == k.Companion.getEmpty()) {
            objRememberedValue = new ComposableLambdaImpl(i10, z10, obj);
            kVar.updateRememberedValue(objRememberedValue);
        }
        ComposableLambdaImpl composableLambdaImpl = (ComposableLambdaImpl) objRememberedValue;
        composableLambdaImpl.update(obj);
        if (m.isTraceInProgress()) {
            m.traceEventEnd();
        }
        return composableLambdaImpl;
    }

    public static final boolean replacableWith(g2 g2Var, @NotNull g2 g2Var2) {
        if (g2Var == null) {
            return true;
        }
        if (!(g2Var instanceof RecomposeScopeImpl) || !(g2Var2 instanceof RecomposeScopeImpl)) {
            return false;
        }
        RecomposeScopeImpl recomposeScopeImpl = (RecomposeScopeImpl) g2Var;
        return !recomposeScopeImpl.getValid() || Intrinsics.areEqual(g2Var, g2Var2) || Intrinsics.areEqual(recomposeScopeImpl.getAnchor(), ((RecomposeScopeImpl) g2Var2).getAnchor());
    }

    public static final int sameBits(int i10) {
        return bitsForSlot(1, i10);
    }
}
