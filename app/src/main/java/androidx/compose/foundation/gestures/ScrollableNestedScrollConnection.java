package androidx.compose.foundation.gestures;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class ScrollableNestedScrollConnection implements androidx.compose.ui.input.nestedscroll.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ScrollingLogic f4939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4940b;

    public ScrollableNestedScrollConnection(@NotNull ScrollingLogic scrollingLogic, boolean z10) {
        this.f4939a = scrollingLogic;
        this.f4940b = z10;
    }

    public final boolean getEnabled() {
        return this.f4940b;
    }

    @NotNull
    public final ScrollingLogic getScrollingLogic() {
        return this.f4939a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.compose.ui.input.nestedscroll.b
    /* JADX INFO: renamed from: onPostFling-RZ2iAVY, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo439onPostFlingRZ2iAVY(long r3, long r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.e<? super o4.a0> r7) {
        /*
            r2 = this;
            boolean r3 = r7 instanceof androidx.compose.foundation.gestures.ScrollableNestedScrollConnection$onPostFling$1
            if (r3 == 0) goto L13
            r3 = r7
            androidx.compose.foundation.gestures.ScrollableNestedScrollConnection$onPostFling$1 r3 = (androidx.compose.foundation.gestures.ScrollableNestedScrollConnection$onPostFling$1) r3
            int r4 = r3.label
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r4 & r0
            if (r1 == 0) goto L13
            int r4 = r4 - r0
            r3.label = r4
            goto L18
        L13:
            androidx.compose.foundation.gestures.ScrollableNestedScrollConnection$onPostFling$1 r3 = new androidx.compose.foundation.gestures.ScrollableNestedScrollConnection$onPostFling$1
            r3.<init>(r2, r7)
        L18:
            java.lang.Object r4 = r3.result
            java.lang.Object r7 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r0 = r3.label
            r1 = 1
            if (r0 == 0) goto L37
            if (r0 != r1) goto L2f
            long r5 = r3.J$0
            java.lang.Object r3 = r3.L$0
            androidx.compose.foundation.gestures.ScrollableNestedScrollConnection r3 = (androidx.compose.foundation.gestures.ScrollableNestedScrollConnection) r3
            kotlin.l.throwOnFailure(r4)
            goto L4e
        L2f:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L37:
            kotlin.l.throwOnFailure(r4)
            boolean r4 = r2.f4940b
            if (r4 == 0) goto L59
            androidx.compose.foundation.gestures.ScrollingLogic r4 = r2.f4939a
            r3.L$0 = r2
            r3.J$0 = r5
            r3.label = r1
            java.lang.Object r4 = r4.m444doFlingAnimationQWom1Mo(r5, r3)
            if (r4 != r7) goto L4d
            return r7
        L4d:
            r3 = r2
        L4e:
            o4.a0 r4 = (o4.a0) r4
            long r0 = r4.m5568unboximpl()
            long r4 = o4.a0.m5562minusAH228Gc(r5, r0)
            goto L60
        L59:
            o4.a0$a r3 = o4.a0.Companion
            long r4 = r3.m5570getZero9UxMQ8M()
            r3 = r2
        L60:
            o4.a0 r4 = o4.a0.m5550boximpl(r4)
            r4.m5568unboximpl()
            androidx.compose.foundation.gestures.ScrollingLogic r3 = r3.f4939a
            r5 = 0
            r3.registerNestedFling(r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.ScrollableNestedScrollConnection.mo439onPostFlingRZ2iAVY(long, long, kotlin.coroutines.e):java.lang.Object");
    }

    @Override // androidx.compose.ui.input.nestedscroll.b
    /* JADX INFO: renamed from: onPostScroll-DzOQY0M, reason: not valid java name */
    public long mo440onPostScrollDzOQY0M(long j10, long j11, int i10) {
        return this.f4940b ? this.f4939a.m446performRawScrollMKHz9U(j11) : z3.f.Companion.m6863getZeroF1C5BW0();
    }

    @Override // androidx.compose.ui.input.nestedscroll.b
    /* JADX INFO: renamed from: onPreFling-QWom1Mo, reason: not valid java name */
    public /* bridge */ /* synthetic */ Object mo441onPreFlingQWom1Mo(long j10, @NotNull kotlin.coroutines.e eVar) {
        return androidx.compose.ui.input.nestedscroll.a.c(this, j10, eVar);
    }

    @Override // androidx.compose.ui.input.nestedscroll.b
    /* JADX INFO: renamed from: onPreScroll-OzD1aCk, reason: not valid java name */
    public long mo442onPreScrollOzD1aCk(long j10, int i10) {
        if (androidx.compose.ui.input.nestedscroll.d.m2823equalsimpl0(i10, androidx.compose.ui.input.nestedscroll.d.Companion.m2829getFlingWNlRxjI())) {
            this.f4939a.registerNestedFling(true);
        }
        return z3.f.Companion.m6863getZeroF1C5BW0();
    }

    public final void setEnabled(boolean z10) {
        this.f4940b = z10;
    }
}
