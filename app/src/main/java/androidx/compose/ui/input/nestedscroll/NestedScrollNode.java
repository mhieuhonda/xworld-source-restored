package androidx.compose.ui.input.nestedscroll;

import androidx.compose.ui.m;
import androidx.compose.ui.modifier.h;
import androidx.compose.ui.modifier.i;
import androidx.compose.ui.modifier.j;
import androidx.compose.ui.node.g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import z3.f;

/* JADX INFO: loaded from: classes.dex */
public final class NestedScrollNode extends m.c implements i, b, g {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public b f9117n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public NestedScrollDispatcher f9118o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final androidx.compose.ui.modifier.g f9119p;

    public NestedScrollNode(@NotNull b bVar, NestedScrollDispatcher nestedScrollDispatcher) {
        this.f9117n = bVar;
        this.f9118o = nestedScrollDispatcher == null ? new NestedScrollDispatcher() : nestedScrollDispatcher;
        this.f9119p = j.modifierLocalMapOf(kotlin.m.to(NestedScrollNodeKt.getModifierLocalNestedScroll(), this));
    }

    public final CoroutineScope a() {
        CoroutineScope coroutineScopeA;
        NestedScrollNode nestedScrollNodeC = c();
        if (nestedScrollNodeC != null && (coroutineScopeA = nestedScrollNodeC.a()) != null) {
            return coroutineScopeA;
        }
        CoroutineScope scope$ui_release = this.f9118o.getScope$ui_release();
        if (scope$ui_release != null) {
            return scope$ui_release;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }

    public final b b() {
        if (isAttached()) {
            return (b) getCurrent(NestedScrollNodeKt.getModifierLocalNestedScroll());
        }
        return null;
    }

    public final NestedScrollNode c() {
        if (isAttached()) {
            return (NestedScrollNode) getCurrent(NestedScrollNodeKt.getModifierLocalNestedScroll());
        }
        return null;
    }

    public final void d() {
        if (this.f9118o.getModifierLocalNode$ui_release() == this) {
            this.f9118o.setModifierLocalNode$ui_release(null);
        }
    }

    public final void e(NestedScrollDispatcher nestedScrollDispatcher) {
        d();
        if (nestedScrollDispatcher == null) {
            this.f9118o = new NestedScrollDispatcher();
        } else if (!Intrinsics.areEqual(nestedScrollDispatcher, this.f9118o)) {
            this.f9118o = nestedScrollDispatcher;
        }
        if (isAttached()) {
            f();
        }
    }

    public final void f() {
        this.f9118o.setModifierLocalNode$ui_release(this);
        this.f9118o.setCalculateNestedScrollScope$ui_release(new Function0<CoroutineScope>() { // from class: androidx.compose.ui.input.nestedscroll.NestedScrollNode$updateDispatcherFields$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final CoroutineScope invoke() {
                return this.this$0.a();
            }
        });
        this.f9118o.setScope$ui_release(getCoroutineScope());
    }

    @NotNull
    public final b getConnection() {
        return this.f9117n;
    }

    @Override // androidx.compose.ui.modifier.i, androidx.compose.ui.modifier.m
    public /* bridge */ /* synthetic */ Object getCurrent(@NotNull androidx.compose.ui.modifier.c cVar) {
        return h.a(this, cVar);
    }

    @Override // androidx.compose.ui.modifier.i
    @NotNull
    public androidx.compose.ui.modifier.g getProvidedValues() {
        return this.f9119p;
    }

    @Override // androidx.compose.ui.m.c
    public void onAttach() {
        f();
    }

    @Override // androidx.compose.ui.m.c
    public void onDetach() {
        d();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // androidx.compose.ui.input.nestedscroll.b
    /* JADX INFO: renamed from: onPostFling-RZ2iAVY */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo439onPostFlingRZ2iAVY(long r11, long r13, @org.jetbrains.annotations.NotNull kotlin.coroutines.e<? super o4.a0> r15) {
        /*
            r10 = this;
            boolean r0 = r15 instanceof androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPostFling$1
            if (r0 == 0) goto L14
            r0 = r15
            androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPostFling$1 r0 = (androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPostFling$1) r0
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
            androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPostFling$1 r0 = new androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPostFling$1
            r0.<init>(r10, r15)
            goto L12
        L1a:
            java.lang.Object r15 = r6.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r7 = 2
            r2 = 1
            if (r1 == 0) goto L44
            if (r1 == r2) goto L38
            if (r1 != r7) goto L30
            long r11 = r6.J$0
            kotlin.l.throwOnFailure(r15)
            goto L80
        L30:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L38:
            long r13 = r6.J$1
            long r11 = r6.J$0
            java.lang.Object r1 = r6.L$0
            androidx.compose.ui.input.nestedscroll.NestedScrollNode r1 = (androidx.compose.ui.input.nestedscroll.NestedScrollNode) r1
            kotlin.l.throwOnFailure(r15)
            goto L5d
        L44:
            kotlin.l.throwOnFailure(r15)
            androidx.compose.ui.input.nestedscroll.b r1 = r10.f9117n
            r6.L$0 = r10
            r6.J$0 = r11
            r6.J$1 = r13
            r6.label = r2
            r2 = r11
            r4 = r13
            java.lang.Object r15 = r1.mo439onPostFlingRZ2iAVY(r2, r4, r6)
            if (r15 != r0) goto L5a
            goto L7e
        L5a:
            r1 = r10
            r11 = r2
            r13 = r4
        L5d:
            o4.a0 r15 = (o4.a0) r15
            long r8 = r15.m5568unboximpl()
            androidx.compose.ui.input.nestedscroll.b r1 = r1.b()
            if (r1 == 0) goto L88
            long r2 = o4.a0.m5563plusAH228Gc(r11, r8)
            long r4 = o4.a0.m5562minusAH228Gc(r13, r8)
            r11 = 0
            r6.L$0 = r11
            r6.J$0 = r8
            r6.label = r7
            java.lang.Object r15 = r1.mo439onPostFlingRZ2iAVY(r2, r4, r6)
            if (r15 != r0) goto L7f
        L7e:
            return r0
        L7f:
            r11 = r8
        L80:
            o4.a0 r15 = (o4.a0) r15
            long r13 = r15.m5568unboximpl()
            r8 = r11
            goto L8e
        L88:
            o4.a0$a r11 = o4.a0.Companion
            long r13 = r11.m5570getZero9UxMQ8M()
        L8e:
            long r11 = o4.a0.m5563plusAH228Gc(r8, r13)
            o4.a0 r11 = o4.a0.m5550boximpl(r11)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.input.nestedscroll.NestedScrollNode.mo439onPostFlingRZ2iAVY(long, long, kotlin.coroutines.e):java.lang.Object");
    }

    @Override // androidx.compose.ui.input.nestedscroll.b
    /* JADX INFO: renamed from: onPostScroll-DzOQY0M */
    public long mo440onPostScrollDzOQY0M(long j10, long j11, int i10) {
        long jMo440onPostScrollDzOQY0M = this.f9117n.mo440onPostScrollDzOQY0M(j10, j11, i10);
        b bVarB = b();
        return f.m6852plusMKHz9U(jMo440onPostScrollDzOQY0M, bVarB != null ? bVarB.mo440onPostScrollDzOQY0M(f.m6852plusMKHz9U(j10, jMo440onPostScrollDzOQY0M), f.m6851minusMKHz9U(j11, jMo440onPostScrollDzOQY0M), i10) : f.Companion.m6863getZeroF1C5BW0());
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x007a, code lost:
    
        if (r11 != r1) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.compose.ui.input.nestedscroll.b
    /* JADX INFO: renamed from: onPreFling-QWom1Mo */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo441onPreFlingQWom1Mo(long r9, @org.jetbrains.annotations.NotNull kotlin.coroutines.e<? super o4.a0> r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPreFling$1
            if (r0 == 0) goto L13
            r0 = r11
            androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPreFling$1 r0 = (androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPreFling$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPreFling$1 r0 = new androidx.compose.ui.input.nestedscroll.NestedScrollNode$onPreFling$1
            r0.<init>(r8, r11)
        L18:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            long r9 = r0.J$0
            kotlin.l.throwOnFailure(r11)
            goto L7d
        L2e:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L36:
            long r9 = r0.J$0
            java.lang.Object r2 = r0.L$0
            androidx.compose.ui.input.nestedscroll.NestedScrollNode r2 = (androidx.compose.ui.input.nestedscroll.NestedScrollNode) r2
            kotlin.l.throwOnFailure(r11)
            goto L57
        L40:
            kotlin.l.throwOnFailure(r11)
            androidx.compose.ui.input.nestedscroll.b r11 = r8.b()
            if (r11 == 0) goto L61
            r0.L$0 = r8
            r0.J$0 = r9
            r0.label = r4
            java.lang.Object r11 = r11.mo441onPreFlingQWom1Mo(r9, r0)
            if (r11 != r1) goto L56
            goto L7c
        L56:
            r2 = r8
        L57:
            o4.a0 r11 = (o4.a0) r11
            long r4 = r11.m5568unboximpl()
        L5d:
            r6 = r4
            r4 = r9
            r9 = r6
            goto L69
        L61:
            o4.a0$a r11 = o4.a0.Companion
            long r4 = r11.m5570getZero9UxMQ8M()
            r2 = r8
            goto L5d
        L69:
            androidx.compose.ui.input.nestedscroll.b r11 = r2.f9117n
            long r4 = o4.a0.m5562minusAH228Gc(r4, r9)
            r2 = 0
            r0.L$0 = r2
            r0.J$0 = r9
            r0.label = r3
            java.lang.Object r11 = r11.mo441onPreFlingQWom1Mo(r4, r0)
            if (r11 != r1) goto L7d
        L7c:
            return r1
        L7d:
            o4.a0 r11 = (o4.a0) r11
            long r0 = r11.m5568unboximpl()
            long r9 = o4.a0.m5563plusAH228Gc(r9, r0)
            o4.a0 r9 = o4.a0.m5550boximpl(r9)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.input.nestedscroll.NestedScrollNode.mo441onPreFlingQWom1Mo(long, kotlin.coroutines.e):java.lang.Object");
    }

    @Override // androidx.compose.ui.input.nestedscroll.b
    /* JADX INFO: renamed from: onPreScroll-OzD1aCk */
    public long mo442onPreScrollOzD1aCk(long j10, int i10) {
        b bVarB = b();
        long jMo442onPreScrollOzD1aCk = bVarB != null ? bVarB.mo442onPreScrollOzD1aCk(j10, i10) : f.Companion.m6863getZeroF1C5BW0();
        return f.m6852plusMKHz9U(jMo442onPreScrollOzD1aCk, this.f9117n.mo442onPreScrollOzD1aCk(f.m6851minusMKHz9U(j10, jMo442onPreScrollOzD1aCk), i10));
    }

    @Override // androidx.compose.ui.modifier.i
    public /* bridge */ /* synthetic */ void provide(@NotNull androidx.compose.ui.modifier.c cVar, Object obj) {
        h.c(this, cVar, obj);
    }

    public final void setConnection(@NotNull b bVar) {
        this.f9117n = bVar;
    }

    public final void updateNode$ui_release(@NotNull b bVar, NestedScrollDispatcher nestedScrollDispatcher) {
        this.f9117n = bVar;
        e(nestedScrollDispatcher);
    }
}
