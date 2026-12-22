package androidx.datastore.core;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MutableStateFlow f13182a;

    public j() {
        z zVar = z.INSTANCE;
        Intrinsics.checkNotNull(zVar, "null cannot be cast to non-null type androidx.datastore.core.State<T of androidx.datastore.core.DataStoreInMemoryCache>");
        this.f13182a = StateFlowKt.MutableStateFlow(zVar);
    }

    @NotNull
    public final w getCurrentState() {
        return (w) this.f13182a.getValue();
    }

    @NotNull
    public final Flow<w> getFlow() {
        return this.f13182a;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b  */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.datastore.core.w tryUpdate(@org.jetbrains.annotations.NotNull androidx.datastore.core.w r6) {
        /*
            r5 = this;
            java.lang.String r0 = "newState"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            kotlinx.coroutines.flow.MutableStateFlow r0 = r5.f13182a
        L7:
            java.lang.Object r1 = r0.getValue()
            r2 = r1
            androidx.datastore.core.w r2 = (androidx.datastore.core.w) r2
            boolean r3 = r2 instanceof androidx.datastore.core.s
            if (r3 == 0) goto L14
            r3 = 1
            goto L1a
        L14:
            androidx.datastore.core.z r3 = androidx.datastore.core.z.INSTANCE
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
        L1a:
            if (r3 == 0) goto L1d
            goto L2b
        L1d:
            boolean r3 = r2 instanceof androidx.datastore.core.f
            if (r3 == 0) goto L2d
            int r3 = r6.getVersion()
            int r4 = r2.getVersion()
            if (r3 <= r4) goto L31
        L2b:
            r2 = r6
            goto L31
        L2d:
            boolean r3 = r2 instanceof androidx.datastore.core.l
            if (r3 == 0) goto L38
        L31:
            boolean r1 = r0.compareAndSet(r1, r2)
            if (r1 == 0) goto L7
            return r2
        L38:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.j.tryUpdate(androidx.datastore.core.w):androidx.datastore.core.w");
    }
}
