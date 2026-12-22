package androidx.compose.material3.pulltorefresh;

import androidx.compose.ui.input.nestedscroll.d;
import kotlin.coroutines.e;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import z3.f;

/* JADX INFO: loaded from: classes.dex */
public final class PullToRefreshStateImpl$nestedScrollConnection$1 implements androidx.compose.ui.input.nestedscroll.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function0 f7648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PullToRefreshStateImpl f7649b;

    public PullToRefreshStateImpl$nestedScrollConnection$1(Function0 function0, PullToRefreshStateImpl pullToRefreshStateImpl) {
        this.f7648a = function0;
        this.f7649b = pullToRefreshStateImpl;
    }

    @Override // androidx.compose.ui.input.nestedscroll.b
    /* JADX INFO: renamed from: onPostFling-RZ2iAVY */
    public /* bridge */ /* synthetic */ Object mo439onPostFlingRZ2iAVY(long j10, long j11, @NotNull e eVar) {
        return androidx.compose.ui.input.nestedscroll.a.a(this, j10, j11, eVar);
    }

    @Override // androidx.compose.ui.input.nestedscroll.b
    /* JADX INFO: renamed from: onPostScroll-DzOQY0M */
    public long mo440onPostScrollDzOQY0M(long j10, long j11, int i10) {
        return !((Boolean) this.f7648a.invoke()).booleanValue() ? f.Companion.m6863getZeroF1C5BW0() : (!d.m2823equalsimpl0(i10, d.Companion.m2828getDragWNlRxjI()) || f.m6848getYimpl(j11) <= 0.0f) ? f.Companion.m6863getZeroF1C5BW0() : this.f7649b.m1891consumeAvailableOffsetMKHz9U(j11);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.compose.ui.input.nestedscroll.b
    /* JADX INFO: renamed from: onPreFling-QWom1Mo */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo441onPreFlingQWom1Mo(long r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.e<? super o4.a0> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl$nestedScrollConnection$1$onPreFling$1
            if (r0 == 0) goto L13
            r0 = r7
            androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl$nestedScrollConnection$1$onPreFling$1 r0 = (androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl$nestedScrollConnection$1$onPreFling$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl$nestedScrollConnection$1$onPreFling$1 r0 = new androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl$nestedScrollConnection$1$onPreFling$1
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            float r5 = r0.F$0
            kotlin.l.throwOnFailure(r7)
            goto L49
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            kotlin.l.throwOnFailure(r7)
            androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl r7 = r4.f7649b
            float r5 = o4.a0.m5560getYimpl(r5)
            r6 = 0
            r0.F$0 = r6
            r0.label = r3
            java.lang.Object r7 = r7.onRelease(r5, r0)
            if (r7 != r1) goto L48
            return r1
        L48:
            r5 = r6
        L49:
            java.lang.Number r7 = (java.lang.Number) r7
            float r6 = r7.floatValue()
            long r5 = o4.b0.Velocity(r5, r6)
            o4.a0 r5 = o4.a0.m5550boximpl(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl$nestedScrollConnection$1.mo441onPreFlingQWom1Mo(long, kotlin.coroutines.e):java.lang.Object");
    }

    @Override // androidx.compose.ui.input.nestedscroll.b
    /* JADX INFO: renamed from: onPreScroll-OzD1aCk */
    public long mo442onPreScrollOzD1aCk(long j10, int i10) {
        return !((Boolean) this.f7648a.invoke()).booleanValue() ? f.Companion.m6863getZeroF1C5BW0() : (!d.m2823equalsimpl0(i10, d.Companion.m2828getDragWNlRxjI()) || f.m6848getYimpl(j10) >= 0.0f) ? f.Companion.m6863getZeroF1C5BW0() : this.f7649b.m1891consumeAvailableOffsetMKHz9U(j10);
    }
}
