package androidx.compose.runtime;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class e2 extends s {
    public static final int $stable = 0;

    public e2(@NotNull Function0<Object> function0) {
        super(function0, null);
    }

    public final w3 a(f2 f2Var) {
        if (!f2Var.isDynamic$runtime_release()) {
            return f2Var.getCompute$runtime_release() != null ? new c0(f2Var.getCompute$runtime_release()) : f2Var.getState$runtime_release() != null ? new n0(f2Var.getState$runtime_release()) : new t3(f2Var.getEffectiveValue$runtime_release());
        }
        s1 state$runtime_release = f2Var.getState$runtime_release();
        if (state$runtime_release == null) {
            Object value = f2Var.getValue();
            f3 mutationPolicy$runtime_release = f2Var.getMutationPolicy$runtime_release();
            if (mutationPolicy$runtime_release == null) {
                mutationPolicy$runtime_release = g3.structuralEqualityPolicy();
            }
            state$runtime_release = g3.mutableStateOf(value, mutationPolicy$runtime_release);
        }
        return new n0(state$runtime_release);
    }

    @NotNull
    public abstract f2 defaultProvidedValue$runtime_release(Object obj);

    @NotNull
    public final f2 provides(Object obj) {
        return defaultProvidedValue$runtime_release(obj);
    }

    @NotNull
    public final f2 providesComputed(@NotNull Function1<? super t, Object> function1) {
        return new f2(this, null, false, null, null, function1, false);
    }

    @NotNull
    public final f2 providesDefault(Object obj) {
        return defaultProvidedValue$runtime_release(obj).ifNotAlreadyProvided$runtime_release();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0034 A[PHI: r5
      0x0034: PHI (r5v2 androidx.compose.runtime.w3) = (r5v5 androidx.compose.runtime.w3), (r5v6 androidx.compose.runtime.w3) binds: [B:17:0x0044, B:12:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.compose.runtime.s
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public androidx.compose.runtime.w3 updatedStateOf$runtime_release(@org.jetbrains.annotations.NotNull androidx.compose.runtime.f2 r4, androidx.compose.runtime.w3 r5) {
        /*
            r3 = this;
            boolean r0 = r5 instanceof androidx.compose.runtime.n0
            r1 = 0
            if (r0 == 0) goto L1a
            boolean r0 = r4.isDynamic$runtime_release()
            if (r0 == 0) goto L47
            r1 = r5
            androidx.compose.runtime.n0 r1 = (androidx.compose.runtime.n0) r1
            androidx.compose.runtime.s1 r5 = r1.getState()
            java.lang.Object r0 = r4.getEffectiveValue$runtime_release()
            r5.setValue(r0)
            goto L47
        L1a:
            boolean r0 = r5 instanceof androidx.compose.runtime.t3
            if (r0 == 0) goto L36
            boolean r0 = r4.isStatic$runtime_release()
            if (r0 == 0) goto L47
            java.lang.Object r0 = r4.getEffectiveValue$runtime_release()
            androidx.compose.runtime.t3 r5 = (androidx.compose.runtime.t3) r5
            java.lang.Object r2 = r5.getValue()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto L47
        L34:
            r1 = r5
            goto L47
        L36:
            boolean r0 = r5 instanceof androidx.compose.runtime.c0
            if (r0 == 0) goto L47
            kotlin.jvm.functions.Function1 r0 = r4.getCompute$runtime_release()
            androidx.compose.runtime.c0 r5 = (androidx.compose.runtime.c0) r5
            kotlin.jvm.functions.Function1 r2 = r5.getCompute()
            if (r0 != r2) goto L47
            goto L34
        L47:
            if (r1 != 0) goto L4e
            androidx.compose.runtime.w3 r4 = r3.a(r4)
            return r4
        L4e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.e2.updatedStateOf$runtime_release(androidx.compose.runtime.f2, androidx.compose.runtime.w3):androidx.compose.runtime.w3");
    }
}
