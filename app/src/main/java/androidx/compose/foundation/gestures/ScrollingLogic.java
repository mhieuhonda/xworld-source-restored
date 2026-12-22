package androidx.compose.foundation.gestures;

import androidx.compose.foundation.l0;
import androidx.compose.runtime.j3;
import androidx.compose.runtime.s1;
import androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class ScrollingLogic {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a0 f4953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Orientation f4954b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l0 f4955c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4956d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public q f4957e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public NestedScrollDispatcher f4958f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final s1 f4959g = j3.mutableStateOf$default(Boolean.FALSE, null, 2, null);

    public ScrollingLogic(@NotNull a0 a0Var, @NotNull Orientation orientation, l0 l0Var, boolean z10, @NotNull q qVar, @NotNull NestedScrollDispatcher nestedScrollDispatcher) {
        this.f4953a = a0Var;
        this.f4954b = orientation;
        this.f4955c = l0Var;
        this.f4956d = z10;
        this.f4957e = qVar;
        this.f4958f = nestedScrollDispatcher;
    }

    public final boolean a() {
        return this.f4953a.getCanScrollForward() || this.f4953a.getCanScrollBackward();
    }

    /* JADX INFO: renamed from: dispatchScroll-3eAAhYA, reason: not valid java name */
    public final long m443dispatchScroll3eAAhYA(@NotNull final x xVar, long j10, final int i10) {
        Function1<z3.f, z3.f> function1 = new Function1<z3.f, z3.f>() { // from class: androidx.compose.foundation.gestures.ScrollingLogic$dispatchScroll$performScroll$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ z3.f invoke(z3.f fVar) {
                return z3.f.m6836boximpl(m454invokeMKHz9U(fVar.m6857unboximpl()));
            }

            /* JADX INFO: renamed from: invoke-MK-Hz9U, reason: not valid java name */
            public final long m454invokeMKHz9U(long j11) {
                long jM2819dispatchPreScrollOzD1aCk = this.this$0.f4958f.m2819dispatchPreScrollOzD1aCk(j11, i10);
                long jM6851minusMKHz9U = z3.f.m6851minusMKHz9U(j11, jM2819dispatchPreScrollOzD1aCk);
                ScrollingLogic scrollingLogic = this.this$0;
                float fM451toFloatk4lQ0M = scrollingLogic.m451toFloatk4lQ0M(scrollingLogic.m447reverseIfNeededMKHz9U(scrollingLogic.m448singleAxisOffsetMKHz9U(jM6851minusMKHz9U)));
                ScrollingLogic scrollingLogic2 = this.this$0;
                long jM447reverseIfNeededMKHz9U = scrollingLogic2.m447reverseIfNeededMKHz9U(scrollingLogic2.m452toOffsettuRUvjQ(xVar.scrollBy(fM451toFloatk4lQ0M)));
                return z3.f.m6852plusMKHz9U(z3.f.m6852plusMKHz9U(jM2819dispatchPreScrollOzD1aCk, jM447reverseIfNeededMKHz9U), this.this$0.f4958f.m2817dispatchPostScrollDzOQY0M(jM447reverseIfNeededMKHz9U, z3.f.m6851minusMKHz9U(jM6851minusMKHz9U, jM447reverseIfNeededMKHz9U), i10));
            }
        };
        l0 l0Var = this.f4955c;
        return androidx.compose.ui.input.nestedscroll.d.m2823equalsimpl0(i10, androidx.compose.ui.input.nestedscroll.d.Companion.m2831getWheelWNlRxjI()) ? function1.invoke(z3.f.m6836boximpl(j10)).m6857unboximpl() : (l0Var == null || !a()) ? function1.invoke(z3.f.m6836boximpl(j10)).m6857unboximpl() : l0Var.mo316applyToScrollRhakbz0(j10, i10, function1);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* JADX INFO: renamed from: doFlingAnimation-QWom1Mo, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m444doFlingAnimationQWom1Mo(long r12, @org.jetbrains.annotations.NotNull kotlin.coroutines.e<? super o4.a0> r14) {
        /*
            r11 = this;
            boolean r0 = r14 instanceof androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$1
            if (r0 == 0) goto L14
            r0 = r14
            androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$1 r0 = (androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r4 = r0
            goto L1a
        L14:
            androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$1 r0 = new androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$1
            r0.<init>(r11, r14)
            goto L12
        L1a:
            java.lang.Object r14 = r4.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r2 = 1
            if (r1 == 0) goto L37
            if (r1 != r2) goto L2f
            java.lang.Object r12 = r4.L$0
            kotlin.jvm.internal.Ref$LongRef r12 = (kotlin.jvm.internal.Ref.LongRef) r12
            kotlin.l.throwOnFailure(r14)
            goto L5b
        L2f:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L37:
            kotlin.l.throwOnFailure(r14)
            kotlin.jvm.internal.Ref$LongRef r7 = new kotlin.jvm.internal.Ref$LongRef
            r7.<init>()
            r7.element = r12
            androidx.compose.foundation.gestures.a0 r1 = r11.f4953a
            androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2 r3 = new androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2
            r10 = 0
            r6 = r11
            r8 = r12
            r5 = r3
            r5.<init>(r6, r7, r8, r10)
            r4.L$0 = r7
            r4.label = r2
            r2 = 0
            r5 = 1
            r6 = 0
            java.lang.Object r12 = androidx.compose.foundation.gestures.z.e(r1, r2, r3, r4, r5, r6)
            if (r12 != r0) goto L5a
            return r0
        L5a:
            r12 = r7
        L5b:
            long r12 = r12.element
            o4.a0 r12 = o4.a0.m5550boximpl(r12)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.ScrollingLogic.m444doFlingAnimationQWom1Mo(long, kotlin.coroutines.e):java.lang.Object");
    }

    @NotNull
    public final a0 getScrollableState() {
        return this.f4953a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005b, code lost:
    
        if (r2.mo315applyToFlingBMRW4eQ(r7, r9, r0) == r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005e, code lost:
    
        r7 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006c, code lost:
    
        if (r9.invoke(r7, r0) == r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006e, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX INFO: renamed from: onDragStopped-sF-c-tU, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m445onDragStoppedsFctU(long r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.e<? super kotlin.Unit> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$1
            if (r0 == 0) goto L13
            r0 = r9
            androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$1 r0 = (androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$1 r0 = new androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$1
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 == r4) goto L31
            if (r2 != r3) goto L29
            goto L31
        L29:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L31:
            java.lang.Object r7 = r0.L$0
            androidx.compose.foundation.gestures.ScrollingLogic r7 = (androidx.compose.foundation.gestures.ScrollingLogic) r7
            kotlin.l.throwOnFailure(r9)
            goto L6f
        L39:
            kotlin.l.throwOnFailure(r9)
            r6.registerNestedFling(r4)
            long r7 = r6.m449singleAxisVelocityAH228Gc(r7)
            androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$performFling$1 r9 = new androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$performFling$1
            r2 = 0
            r9.<init>(r6, r2)
            androidx.compose.foundation.l0 r2 = r6.f4955c
            if (r2 == 0) goto L60
            boolean r5 = r6.a()
            if (r5 == 0) goto L60
            r0.L$0 = r6
            r0.label = r4
            java.lang.Object r7 = r2.mo315applyToFlingBMRW4eQ(r7, r9, r0)
            if (r7 != r1) goto L5e
            goto L6e
        L5e:
            r7 = r6
            goto L6f
        L60:
            o4.a0 r7 = o4.a0.m5550boximpl(r7)
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r7 = r9.invoke(r7, r0)
            if (r7 != r1) goto L5e
        L6e:
            return r1
        L6f:
            r8 = 0
            r7.registerNestedFling(r8)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.ScrollingLogic.m445onDragStoppedsFctU(long, kotlin.coroutines.e):java.lang.Object");
    }

    /* JADX INFO: renamed from: performRawScroll-MK-Hz9U, reason: not valid java name */
    public final long m446performRawScrollMKHz9U(long j10) {
        return this.f4953a.isScrollInProgress() ? z3.f.Companion.m6863getZeroF1C5BW0() : m452toOffsettuRUvjQ(reverseIfNeeded(this.f4953a.dispatchRawDelta(reverseIfNeeded(m451toFloatk4lQ0M(j10)))));
    }

    public final void registerNestedFling(boolean z10) {
        this.f4959g.setValue(Boolean.valueOf(z10));
    }

    public final float reverseIfNeeded(float f10) {
        return this.f4956d ? f10 * (-1) : f10;
    }

    /* JADX INFO: renamed from: reverseIfNeeded-MK-Hz9U, reason: not valid java name */
    public final long m447reverseIfNeededMKHz9U(long j10) {
        return this.f4956d ? z3.f.m6854timestuRUvjQ(j10, -1.0f) : j10;
    }

    public final void setScrollableState(@NotNull a0 a0Var) {
        this.f4953a = a0Var;
    }

    public final boolean shouldScrollImmediately() {
        if (this.f4953a.isScrollInProgress() || ((Boolean) this.f4959g.getValue()).booleanValue()) {
            return true;
        }
        l0 l0Var = this.f4955c;
        return l0Var != null ? l0Var.isInProgress() : false;
    }

    /* JADX INFO: renamed from: singleAxisOffset-MK-Hz9U, reason: not valid java name */
    public final long m448singleAxisOffsetMKHz9U(long j10) {
        return this.f4954b == Orientation.Horizontal ? z3.f.m6841copydBAh8RU$default(j10, 0.0f, 0.0f, 1, null) : z3.f.m6841copydBAh8RU$default(j10, 0.0f, 0.0f, 2, null);
    }

    /* JADX INFO: renamed from: singleAxisVelocity-AH228Gc, reason: not valid java name */
    public final long m449singleAxisVelocityAH228Gc(long j10) {
        return this.f4954b == Orientation.Horizontal ? o4.a0.m5555copyOhffZ5M$default(j10, 0.0f, 0.0f, 1, null) : o4.a0.m5555copyOhffZ5M$default(j10, 0.0f, 0.0f, 2, null);
    }

    /* JADX INFO: renamed from: toFloat-TH1AsA0, reason: not valid java name */
    public final float m450toFloatTH1AsA0(long j10) {
        return this.f4954b == Orientation.Horizontal ? o4.a0.m5559getXimpl(j10) : o4.a0.m5560getYimpl(j10);
    }

    /* JADX INFO: renamed from: toFloat-k-4lQ0M, reason: not valid java name */
    public final float m451toFloatk4lQ0M(long j10) {
        return this.f4954b == Orientation.Horizontal ? z3.f.m6847getXimpl(j10) : z3.f.m6848getYimpl(j10);
    }

    /* JADX INFO: renamed from: toOffset-tuRUvjQ, reason: not valid java name */
    public final long m452toOffsettuRUvjQ(float f10) {
        return f10 == 0.0f ? z3.f.Companion.m6863getZeroF1C5BW0() : this.f4954b == Orientation.Horizontal ? z3.g.Offset(f10, 0.0f) : z3.g.Offset(0.0f, f10);
    }

    public final void update(@NotNull a0 a0Var, @NotNull Orientation orientation, l0 l0Var, boolean z10, @NotNull q qVar, @NotNull NestedScrollDispatcher nestedScrollDispatcher) {
        this.f4953a = a0Var;
        this.f4954b = orientation;
        this.f4955c = l0Var;
        this.f4956d = z10;
        this.f4957e = qVar;
        this.f4958f = nestedScrollDispatcher;
    }

    /* JADX INFO: renamed from: update-QWom1Mo, reason: not valid java name */
    public final long m453updateQWom1Mo(long j10, float f10) {
        return this.f4954b == Orientation.Horizontal ? o4.a0.m5555copyOhffZ5M$default(j10, f10, 0.0f, 2, null) : o4.a0.m5555copyOhffZ5M$default(j10, 0.0f, f10, 1, null);
    }
}
