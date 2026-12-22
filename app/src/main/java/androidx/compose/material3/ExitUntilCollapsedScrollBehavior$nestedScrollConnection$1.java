package androidx.compose.material3;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1 implements androidx.compose.ui.input.nestedscroll.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ExitUntilCollapsedScrollBehavior f6931a;

    public ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1(ExitUntilCollapsedScrollBehavior exitUntilCollapsedScrollBehavior) {
        this.f6931a = exitUntilCollapsedScrollBehavior;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // androidx.compose.ui.input.nestedscroll.b
    /* JADX INFO: renamed from: onPostFling-RZ2iAVY */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo439onPostFlingRZ2iAVY(long r9, long r11, @org.jetbrains.annotations.NotNull kotlin.coroutines.e<? super o4.a0> r13) {
        /*
            r8 = this;
            boolean r0 = r13 instanceof androidx.compose.material3.ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1
            if (r0 == 0) goto L14
            r0 = r13
            androidx.compose.material3.ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1 r0 = (androidx.compose.material3.ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            androidx.compose.material3.ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1 r0 = new androidx.compose.material3.ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1$onPostFling$1
            r0.<init>(r8, r13)
            goto L12
        L1a:
            java.lang.Object r13 = r6.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r7 = 2
            r2 = 1
            if (r1 == 0) goto L42
            if (r1 == r2) goto L38
            if (r1 != r7) goto L30
            long r9 = r6.J$0
            kotlin.l.throwOnFailure(r13)
            goto L82
        L30:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L38:
            long r11 = r6.J$0
            java.lang.Object r9 = r6.L$0
            androidx.compose.material3.ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1 r9 = (androidx.compose.material3.ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1) r9
            kotlin.l.throwOnFailure(r13)
            goto L57
        L42:
            kotlin.l.throwOnFailure(r13)
            r6.L$0 = r8
            r6.J$0 = r11
            r6.label = r2
            r1 = r8
            r2 = r9
            r4 = r11
            java.lang.Object r13 = androidx.compose.ui.input.nestedscroll.a.a(r1, r2, r4, r6)
            if (r13 != r0) goto L55
            goto L80
        L55:
            r9 = r8
            r11 = r4
        L57:
            o4.a0 r13 = (o4.a0) r13
            long r1 = r13.m5568unboximpl()
            androidx.compose.material3.ExitUntilCollapsedScrollBehavior r10 = r9.f6931a
            androidx.compose.material3.TopAppBarState r10 = r10.getState()
            float r11 = o4.a0.m5560getYimpl(r11)
            androidx.compose.material3.ExitUntilCollapsedScrollBehavior r12 = r9.f6931a
            androidx.compose.animation.core.v r12 = r12.getFlingAnimationSpec()
            androidx.compose.material3.ExitUntilCollapsedScrollBehavior r9 = r9.f6931a
            androidx.compose.animation.core.f r9 = r9.getSnapAnimationSpec()
            r13 = 0
            r6.L$0 = r13
            r6.J$0 = r1
            r6.label = r7
            java.lang.Object r13 = androidx.compose.material3.AppBarKt.access$settleAppBar(r10, r11, r12, r9, r6)
            if (r13 != r0) goto L81
        L80:
            return r0
        L81:
            r9 = r1
        L82:
            o4.a0 r13 = (o4.a0) r13
            long r11 = r13.m5568unboximpl()
            long r9 = o4.a0.m5563plusAH228Gc(r9, r11)
            o4.a0 r9 = o4.a0.m5550boximpl(r9)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1.mo439onPostFlingRZ2iAVY(long, long, kotlin.coroutines.e):java.lang.Object");
    }

    @Override // androidx.compose.ui.input.nestedscroll.b
    /* JADX INFO: renamed from: onPostScroll-DzOQY0M */
    public long mo440onPostScrollDzOQY0M(long j10, long j11, int i10) {
        if (!this.f6931a.getCanScroll().invoke().booleanValue()) {
            return z3.f.Companion.m6863getZeroF1C5BW0();
        }
        TopAppBarState state = this.f6931a.getState();
        state.setContentOffset(state.getContentOffset() + z3.f.m6848getYimpl(j10));
        if (z3.f.m6848getYimpl(j11) < 0.0f || z3.f.m6848getYimpl(j10) < 0.0f) {
            float heightOffset = this.f6931a.getState().getHeightOffset();
            this.f6931a.getState().setHeightOffset(this.f6931a.getState().getHeightOffset() + z3.f.m6848getYimpl(j10));
            return z3.g.Offset(0.0f, this.f6931a.getState().getHeightOffset() - heightOffset);
        }
        if (z3.f.m6848getYimpl(j10) == 0.0f && z3.f.m6848getYimpl(j11) > 0.0f) {
            this.f6931a.getState().setContentOffset(0.0f);
        }
        if (z3.f.m6848getYimpl(j11) <= 0.0f) {
            return z3.f.Companion.m6863getZeroF1C5BW0();
        }
        float heightOffset2 = this.f6931a.getState().getHeightOffset();
        this.f6931a.getState().setHeightOffset(this.f6931a.getState().getHeightOffset() + z3.f.m6848getYimpl(j11));
        return z3.g.Offset(0.0f, this.f6931a.getState().getHeightOffset() - heightOffset2);
    }

    @Override // androidx.compose.ui.input.nestedscroll.b
    /* JADX INFO: renamed from: onPreFling-QWom1Mo */
    public /* bridge */ /* synthetic */ Object mo441onPreFlingQWom1Mo(long j10, @NotNull kotlin.coroutines.e eVar) {
        return androidx.compose.ui.input.nestedscroll.a.c(this, j10, eVar);
    }

    @Override // androidx.compose.ui.input.nestedscroll.b
    /* JADX INFO: renamed from: onPreScroll-OzD1aCk */
    public long mo442onPreScrollOzD1aCk(long j10, int i10) {
        if (!this.f6931a.getCanScroll().invoke().booleanValue() || z3.f.m6848getYimpl(j10) > 0.0f) {
            return z3.f.Companion.m6863getZeroF1C5BW0();
        }
        float heightOffset = this.f6931a.getState().getHeightOffset();
        this.f6931a.getState().setHeightOffset(this.f6931a.getState().getHeightOffset() + z3.f.m6848getYimpl(j10));
        return heightOffset == this.f6931a.getState().getHeightOffset() ? z3.f.Companion.m6863getZeroF1C5BW0() : z3.f.m6841copydBAh8RU$default(j10, 0.0f, 0.0f, 2, null);
    }
}
