package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class SnackbarHostState {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Mutex f7149a = MutexKt.Mutex$default(false, 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.runtime.s1 f7150b = androidx.compose.runtime.j3.mutableStateOf$default(null, null, 2, null);

    public static final class a implements k3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final m3 f7151a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final CancellableContinuation f7152b;

        public a(@NotNull m3 m3Var, @NotNull CancellableContinuation<? super SnackbarResult> cancellableContinuation) {
            this.f7151a = m3Var;
            this.f7152b = cancellableContinuation;
        }

        @Override // androidx.compose.material3.k3
        public void dismiss() {
            if (this.f7152b.isActive()) {
                CancellableContinuation cancellableContinuation = this.f7152b;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m4919constructorimpl(SnackbarResult.Dismissed));
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(getVisuals(), aVar.getVisuals()) && Intrinsics.areEqual(this.f7152b, aVar.f7152b);
        }

        @Override // androidx.compose.material3.k3
        @NotNull
        public m3 getVisuals() {
            return this.f7151a;
        }

        public int hashCode() {
            return (getVisuals().hashCode() * 31) + this.f7152b.hashCode();
        }

        @Override // androidx.compose.material3.k3
        public void performAction() {
            if (this.f7152b.isActive()) {
                CancellableContinuation cancellableContinuation = this.f7152b;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m4919constructorimpl(SnackbarResult.ActionPerformed));
            }
        }
    }

    public static final class b implements m3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f7153a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f7154b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f7155c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final SnackbarDuration f7156d;

        public b(@NotNull String str, String str2, boolean z10, @NotNull SnackbarDuration snackbarDuration) {
            this.f7153a = str;
            this.f7154b = str2;
            this.f7155c = z10;
            this.f7156d = snackbarDuration;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.areEqual(getMessage(), bVar.getMessage()) && Intrinsics.areEqual(getActionLabel(), bVar.getActionLabel()) && getWithDismissAction() == bVar.getWithDismissAction() && getDuration() == bVar.getDuration();
        }

        @Override // androidx.compose.material3.m3
        public String getActionLabel() {
            return this.f7154b;
        }

        @Override // androidx.compose.material3.m3
        @NotNull
        public SnackbarDuration getDuration() {
            return this.f7156d;
        }

        @Override // androidx.compose.material3.m3
        @NotNull
        public String getMessage() {
            return this.f7153a;
        }

        @Override // androidx.compose.material3.m3
        public boolean getWithDismissAction() {
            return this.f7155c;
        }

        public int hashCode() {
            int iHashCode = getMessage().hashCode() * 31;
            String actionLabel = getActionLabel();
            return ((((iHashCode + (actionLabel != null ? actionLabel.hashCode() : 0)) * 31) + androidx.compose.animation.f.a(getWithDismissAction())) * 31) + getDuration().hashCode();
        }
    }

    /* JADX INFO: renamed from: androidx.compose.material3.SnackbarHostState$showSnackbar$2, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @pb.d(c = "androidx.compose.material3.SnackbarHostState", f = "SnackbarHost.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {470, 473}, m = "showSnackbar", n = {"this", "visuals", "$this$withLock_u24default$iv", "this", "visuals", "$this$withLock_u24default$iv", "$completion$iv"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"})
    public static final class AnonymousClass2 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass2(kotlin.coroutines.e<? super AnonymousClass2> eVar) {
            super(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SnackbarHostState.this.showSnackbar(null, this);
        }
    }

    public static /* synthetic */ Object showSnackbar$default(SnackbarHostState snackbarHostState, String str, String str2, boolean z10, SnackbarDuration snackbarDuration, kotlin.coroutines.e eVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        String str3 = str2;
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        boolean z11 = z10;
        if ((i10 & 8) != 0) {
            snackbarDuration = str3 == null ? SnackbarDuration.Short : SnackbarDuration.Indefinite;
        }
        return snackbarHostState.showSnackbar(str, str3, z11, snackbarDuration, eVar);
    }

    public final void a(k3 k3Var) {
        this.f7150b.setValue(k3Var);
    }

    public final k3 getCurrentSnackbarData() {
        return (k3) this.f7150b.getValue();
    }

    public final Object showSnackbar(@NotNull String str, String str2, boolean z10, @NotNull SnackbarDuration snackbarDuration, @NotNull kotlin.coroutines.e<? super SnackbarResult> eVar) {
        return showSnackbar(new b(str, str2, z10, snackbarDuration), eVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object showSnackbar(@org.jetbrains.annotations.NotNull androidx.compose.material3.m3 r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.e<? super androidx.compose.material3.SnackbarResult> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof androidx.compose.material3.SnackbarHostState.AnonymousClass2
            if (r0 == 0) goto L13
            r0 = r9
            androidx.compose.material3.SnackbarHostState$showSnackbar$2 r0 = (androidx.compose.material3.SnackbarHostState.AnonymousClass2) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.material3.SnackbarHostState$showSnackbar$2 r0 = new androidx.compose.material3.SnackbarHostState$showSnackbar$2
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L5b
            if (r2 == r4) goto L49
            if (r2 != r3) goto L41
            java.lang.Object r8 = r0.L$3
            androidx.compose.material3.SnackbarHostState$showSnackbar$2 r8 = (androidx.compose.material3.SnackbarHostState.AnonymousClass2) r8
            java.lang.Object r8 = r0.L$2
            kotlinx.coroutines.sync.Mutex r8 = (kotlinx.coroutines.sync.Mutex) r8
            java.lang.Object r1 = r0.L$1
            androidx.compose.material3.m3 r1 = (androidx.compose.material3.m3) r1
            java.lang.Object r0 = r0.L$0
            androidx.compose.material3.SnackbarHostState r0 = (androidx.compose.material3.SnackbarHostState) r0
            kotlin.l.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L3e
            goto La9
        L3e:
            r9 = move-exception
            goto Lb2
        L41:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L49:
            java.lang.Object r8 = r0.L$2
            kotlinx.coroutines.sync.Mutex r8 = (kotlinx.coroutines.sync.Mutex) r8
            java.lang.Object r2 = r0.L$1
            androidx.compose.material3.m3 r2 = (androidx.compose.material3.m3) r2
            java.lang.Object r6 = r0.L$0
            androidx.compose.material3.SnackbarHostState r6 = (androidx.compose.material3.SnackbarHostState) r6
            kotlin.l.throwOnFailure(r9)
            r9 = r8
            r8 = r2
            goto L70
        L5b:
            kotlin.l.throwOnFailure(r9)
            kotlinx.coroutines.sync.Mutex r9 = r7.f7149a
            r0.L$0 = r7
            r0.L$1 = r8
            r0.L$2 = r9
            r0.label = r4
            java.lang.Object r2 = r9.lock(r5, r0)
            if (r2 != r1) goto L6f
            goto La4
        L6f:
            r6 = r7
        L70:
            r0.L$0 = r6     // Catch: java.lang.Throwable -> L9c
            r0.L$1 = r8     // Catch: java.lang.Throwable -> L9c
            r0.L$2 = r9     // Catch: java.lang.Throwable -> L9c
            r0.L$3 = r0     // Catch: java.lang.Throwable -> L9c
            r0.label = r3     // Catch: java.lang.Throwable -> L9c
            kotlinx.coroutines.CancellableContinuationImpl r2 = new kotlinx.coroutines.CancellableContinuationImpl     // Catch: java.lang.Throwable -> L9c
            kotlin.coroutines.e r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r0)     // Catch: java.lang.Throwable -> L9c
            r2.<init>(r3, r4)     // Catch: java.lang.Throwable -> L9c
            r2.initCancellability()     // Catch: java.lang.Throwable -> L9c
            androidx.compose.material3.SnackbarHostState$a r3 = new androidx.compose.material3.SnackbarHostState$a     // Catch: java.lang.Throwable -> L9c
            r3.<init>(r8, r2)     // Catch: java.lang.Throwable -> L9c
            access$setCurrentSnackbarData(r6, r3)     // Catch: java.lang.Throwable -> L9c
            java.lang.Object r8 = r2.getResult()     // Catch: java.lang.Throwable -> L9c
            java.lang.Object r2 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()     // Catch: java.lang.Throwable -> L9c
            if (r8 != r2) goto La2
            pb.f.probeCoroutineSuspended(r0)     // Catch: java.lang.Throwable -> L9c
            goto La2
        L9c:
            r8 = move-exception
            r0 = r9
            r9 = r8
            r8 = r0
            r0 = r6
            goto Lb2
        La2:
            if (r8 != r1) goto La5
        La4:
            return r1
        La5:
            r0 = r9
            r9 = r8
            r8 = r0
            r0 = r6
        La9:
            r0.a(r5)     // Catch: java.lang.Throwable -> Lb0
            r8.unlock(r5)
            return r9
        Lb0:
            r9 = move-exception
            goto Lb6
        Lb2:
            r0.a(r5)     // Catch: java.lang.Throwable -> Lb0
            throw r9     // Catch: java.lang.Throwable -> Lb0
        Lb6:
            r8.unlock(r5)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SnackbarHostState.showSnackbar(androidx.compose.material3.m3, kotlin.coroutines.e):java.lang.Object");
    }
}
