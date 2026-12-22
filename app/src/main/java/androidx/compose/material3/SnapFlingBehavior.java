package androidx.compose.material3;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.ui.p;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class SnapFlingBehavior implements androidx.compose.foundation.gestures.q {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LazyListState f7168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.animation.core.v f7169b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.animation.core.f f7170c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o4.e f7171d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f7172e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a f7173f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f7174g = 1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f7175h = o4.i.m5602constructorimpl(400);

    public static final class a implements androidx.compose.ui.p {
        public a() {
        }

        @Override // androidx.compose.ui.p, kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
        public <R> R fold(R r10, @NotNull Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
            return (R) p.a.fold(this, r10, function2);
        }

        @Override // androidx.compose.ui.p, kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
        public <E extends CoroutineContext.Element> E get(@NotNull CoroutineContext.b bVar) {
            return (E) p.a.get(this, bVar);
        }

        @Override // androidx.compose.ui.p, kotlin.coroutines.CoroutineContext.Element
        @NotNull
        public /* bridge */ /* synthetic */ CoroutineContext.b getKey() {
            return androidx.compose.ui.o.a(this);
        }

        @Override // androidx.compose.ui.p
        public float getScaleFactor() {
            return SnapFlingBehavior.this.f7174g;
        }

        @Override // androidx.compose.ui.p, kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
        @NotNull
        public CoroutineContext minusKey(@NotNull CoroutineContext.b bVar) {
            return p.a.minusKey(this, bVar);
        }

        @Override // androidx.compose.ui.p, kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
        @NotNull
        public CoroutineContext plus(@NotNull CoroutineContext coroutineContext) {
            return p.a.plus(this, coroutineContext);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.material3.SnapFlingBehavior$performFling$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @pb.d(c = "androidx.compose.material3.SnapFlingBehavior", f = "SnapFlingBehavior.kt", i = {}, l = {83}, m = "performFling", n = {}, s = {})
    public static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(kotlin.coroutines.e<? super AnonymousClass1> eVar) {
            super(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SnapFlingBehavior.this.performFling(null, 0.0f, this);
        }
    }

    public SnapFlingBehavior(@NotNull LazyListState lazyListState, @NotNull androidx.compose.animation.core.v vVar, @NotNull androidx.compose.animation.core.f fVar, @NotNull o4.e eVar) {
        this.f7168a = lazyListState;
        this.f7169b = vVar;
        this.f7170c = fVar;
        this.f7171d = eVar;
        this.f7172e = eVar.mo29toPx0680j_4(this.f7175h);
    }

    public static final void b(androidx.compose.animation.core.e eVar, androidx.compose.foundation.gestures.x xVar, float f10) {
        if (Math.abs(f10 - xVar.scrollBy(f10)) > 0.5f) {
            eVar.cancelAnimation();
        }
    }

    public static final yb.d i(LazyListState lazyListState, SnapFlingBehavior snapFlingBehavior) {
        androidx.compose.foundation.lazy.r layoutInfo = lazyListState.getLayoutInfo();
        List<androidx.compose.foundation.lazy.n> visibleItemsInfo = layoutInfo.getVisibleItemsInfo();
        int size = visibleItemsInfo.size();
        float f10 = Float.NEGATIVE_INFINITY;
        float f11 = Float.POSITIVE_INFINITY;
        for (int i10 = 0; i10 < size; i10++) {
            float fD = snapFlingBehavior.d(layoutInfo, visibleItemsInfo.get(i10));
            if (fD <= 0.0f && fD > f10) {
                f10 = fD;
            }
            if (fD >= 0.0f && fD < f11) {
                f11 = fD;
            }
        }
        return yb.m.rangeTo(f10, f11);
    }

    public static final boolean j(float f10) {
        return (f10 == Float.POSITIVE_INFINITY || f10 == Float.NEGATIVE_INFINITY) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(final androidx.compose.foundation.gestures.x r6, final float r7, androidx.compose.animation.core.h r8, androidx.compose.animation.core.v r9, kotlin.coroutines.e r10) {
        /*
            r5 = this;
            boolean r0 = r10 instanceof androidx.compose.material3.SnapFlingBehavior$animateDecay$1
            if (r0 == 0) goto L13
            r0 = r10
            androidx.compose.material3.SnapFlingBehavior$animateDecay$1 r0 = (androidx.compose.material3.SnapFlingBehavior$animateDecay$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.material3.SnapFlingBehavior$animateDecay$1 r0 = new androidx.compose.material3.SnapFlingBehavior$animateDecay$1
            r0.<init>(r5, r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            float r7 = r0.F$0
            java.lang.Object r6 = r0.L$1
            kotlin.jvm.internal.Ref$FloatRef r6 = (kotlin.jvm.internal.Ref.FloatRef) r6
            java.lang.Object r8 = r0.L$0
            androidx.compose.animation.core.h r8 = (androidx.compose.animation.core.h) r8
            kotlin.l.throwOnFailure(r10)
            goto L6b
        L33:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3b:
            kotlin.l.throwOnFailure(r10)
            kotlin.jvm.internal.Ref$FloatRef r10 = new kotlin.jvm.internal.Ref$FloatRef
            r10.<init>()
            java.lang.Object r2 = r8.getVelocity()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L54
            r2 = r3
            goto L55
        L54:
            r2 = 0
        L55:
            r2 = r2 ^ r3
            androidx.compose.material3.SnapFlingBehavior$animateDecay$2 r4 = new androidx.compose.material3.SnapFlingBehavior$animateDecay$2
            r4.<init>()
            r0.L$0 = r8
            r0.L$1 = r10
            r0.F$0 = r7
            r0.label = r3
            java.lang.Object r6 = androidx.compose.animation.core.SuspendAnimationKt.animateDecay(r8, r9, r2, r4, r0)
            if (r6 != r1) goto L6a
            return r1
        L6a:
            r6 = r10
        L6b:
            androidx.compose.material3.j r9 = new androidx.compose.material3.j
            float r6 = r6.element
            float r7 = r7 - r6
            java.lang.Float r6 = pb.a.boxFloat(r7)
            r9.<init>(r6, r8)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SnapFlingBehavior.a(androidx.compose.foundation.gestures.x, float, androidx.compose.animation.core.h, androidx.compose.animation.core.v, kotlin.coroutines.e):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(final androidx.compose.foundation.gestures.x r22, float r23, final float r24, androidx.compose.animation.core.h r25, androidx.compose.animation.core.f r26, kotlin.coroutines.e r27) {
        /*
            r21 = this;
            r0 = r21
            r1 = r27
            boolean r2 = r1 instanceof androidx.compose.material3.SnapFlingBehavior$animateSnap$1
            if (r2 == 0) goto L18
            r2 = r1
            androidx.compose.material3.SnapFlingBehavior$animateSnap$1 r2 = (androidx.compose.material3.SnapFlingBehavior$animateSnap$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L18
            int r3 = r3 - r4
            r2.label = r3
        L16:
            r8 = r2
            goto L1e
        L18:
            androidx.compose.material3.SnapFlingBehavior$animateSnap$1 r2 = new androidx.compose.material3.SnapFlingBehavior$animateSnap$1
            r2.<init>(r0, r1)
            goto L16
        L1e:
            java.lang.Object r1 = r8.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r3 = r8.label
            r4 = 1
            if (r3 == 0) goto L49
            if (r3 != r4) goto L41
            float r2 = r8.F$1
            float r3 = r8.F$0
            java.lang.Object r4 = r8.L$2
            kotlin.jvm.internal.Ref$FloatRef r4 = (kotlin.jvm.internal.Ref.FloatRef) r4
            java.lang.Object r5 = r8.L$1
            androidx.compose.animation.core.h r5 = (androidx.compose.animation.core.h) r5
            java.lang.Object r6 = r8.L$0
            androidx.compose.material3.SnapFlingBehavior r6 = (androidx.compose.material3.SnapFlingBehavior) r6
            kotlin.l.throwOnFailure(r1)
            r10 = r3
            r11 = r5
            goto L9c
        L41:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L49:
            kotlin.l.throwOnFailure(r1)
            kotlin.jvm.internal.Ref$FloatRef r1 = new kotlin.jvm.internal.Ref$FloatRef
            r1.<init>()
            java.lang.Object r3 = r25.getVelocity()
            java.lang.Number r3 = (java.lang.Number) r3
            float r9 = r3.floatValue()
            java.lang.Float r3 = pb.a.boxFloat(r23)
            java.lang.Object r5 = r25.getVelocity()
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            r6 = 0
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 != 0) goto L70
            r5 = r4
            goto L71
        L70:
            r5 = 0
        L71:
            r6 = r5 ^ 1
            androidx.compose.material3.SnapFlingBehavior$animateSnap$2 r7 = new androidx.compose.material3.SnapFlingBehavior$animateSnap$2
            r5 = r22
            r10 = r24
            r7.<init>()
            r8.L$0 = r0
            r5 = r25
            r8.L$1 = r5
            r8.L$2 = r1
            r10 = r23
            r8.F$0 = r10
            r8.F$1 = r9
            r8.label = r4
            r4 = r3
            r3 = r5
            r5 = r26
            java.lang.Object r4 = androidx.compose.animation.core.SuspendAnimationKt.animateTo(r3, r4, r5, r6, r7, r8)
            if (r4 != r2) goto L97
            return r2
        L97:
            r11 = r25
            r6 = r0
            r4 = r1
            r2 = r9
        L9c:
            java.lang.Object r1 = r11.getVelocity()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            float r13 = r6.e(r1, r2)
            androidx.compose.material3.j r1 = new androidx.compose.material3.j
            float r2 = r4.element
            float r10 = r10 - r2
            java.lang.Float r2 = pb.a.boxFloat(r10)
            r19 = 29
            r20 = 0
            r12 = 0
            r14 = 0
            r16 = 0
            r18 = 0
            androidx.compose.animation.core.h r3 = androidx.compose.animation.core.i.copy$default(r11, r12, r13, r14, r16, r18, r19, r20)
            r1.<init>(r2, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SnapFlingBehavior.c(androidx.compose.foundation.gestures.x, float, float, androidx.compose.animation.core.h, androidx.compose.animation.core.f, kotlin.coroutines.e):java.lang.Object");
    }

    public final float d(androidx.compose.foundation.lazy.r rVar, androidx.compose.foundation.lazy.n nVar) {
        float f10 = 2;
        return nVar.getOffset() - ((((m(rVar) - rVar.getBeforeContentPadding()) - rVar.getAfterContentPadding()) / f10) - (nVar.getSize() / f10));
    }

    public final float e(float f10, float f11) {
        if (f11 == 0.0f) {
            return 0.0f;
        }
        return f11 > 0.0f ? kotlin.ranges.f.coerceAtMost(f10, f11) : kotlin.ranges.f.coerceAtLeast(f10, f11);
    }

    public boolean equals(Object obj) {
        if (obj instanceof SnapFlingBehavior) {
            SnapFlingBehavior snapFlingBehavior = (SnapFlingBehavior) obj;
            if (Intrinsics.areEqual(snapFlingBehavior.f7170c, this.f7170c) && Intrinsics.areEqual(snapFlingBehavior.f7169b, this.f7169b) && Intrinsics.areEqual(snapFlingBehavior.f7168a, this.f7168a) && Intrinsics.areEqual(snapFlingBehavior.f7171d, this.f7171d)) {
                return true;
            }
        }
        return false;
    }

    public final Comparable f(yb.d dVar) {
        return dVar.getStart();
    }

    public final Comparable g(yb.d dVar) {
        return dVar.getEndInclusive();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float h(float r4, androidx.compose.foundation.lazy.LazyListState r5) {
        /*
            r3 = this;
            yb.d r5 = i(r5, r3)
            java.lang.Comparable r0 = r3.f(r5)
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            java.lang.Comparable r5 = r3.g(r5)
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            float r4 = java.lang.Math.signum(r4)
            r1 = 0
            int r2 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r2 != 0) goto L2e
            float r4 = java.lang.Math.abs(r5)
            float r2 = java.lang.Math.abs(r0)
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 > 0) goto L3e
            goto L34
        L2e:
            r2 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 != 0) goto L36
        L34:
            r0 = r5
            goto L3e
        L36:
            r5 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 != 0) goto L3d
            goto L3e
        L3d:
            r0 = r1
        L3e:
            boolean r4 = j(r0)
            if (r4 == 0) goto L45
            return r0
        L45:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SnapFlingBehavior.h(float, androidx.compose.foundation.lazy.LazyListState):float");
    }

    public int hashCode() {
        return (((((this.f7170c.hashCode() * 31) + this.f7169b.hashCode()) * 31) + this.f7168a.hashCode()) * 31) + this.f7171d.hashCode();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object k(androidx.compose.foundation.gestures.x r6, float r7, kotlin.coroutines.e r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof androidx.compose.material3.SnapFlingBehavior$fling$1
            if (r0 == 0) goto L13
            r0 = r8
            androidx.compose.material3.SnapFlingBehavior$fling$1 r0 = (androidx.compose.material3.SnapFlingBehavior$fling$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.material3.SnapFlingBehavior$fling$1 r0 = new androidx.compose.material3.SnapFlingBehavior$fling$1
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.l.throwOnFailure(r8)
            goto L45
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            kotlin.l.throwOnFailure(r8)
            androidx.compose.material3.SnapFlingBehavior$a r8 = r5.f7173f
            androidx.compose.material3.SnapFlingBehavior$fling$result$1 r2 = new androidx.compose.material3.SnapFlingBehavior$fling$result$1
            r4 = 0
            r2.<init>(r7, r5, r6, r4)
            r0.label = r3
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r8, r2, r0)
            if (r8 != r1) goto L45
            return r1
        L45:
            androidx.compose.material3.j r8 = (androidx.compose.material3.j) r8
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SnapFlingBehavior.k(androidx.compose.foundation.gestures.x, float, kotlin.coroutines.e):java.lang.Object");
    }

    public final float l() {
        if (n().isEmpty()) {
            return 0.0f;
        }
        List listN = n();
        int size = listN.size();
        int size2 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            size2 += ((androidx.compose.foundation.lazy.n) listN.get(i10)).getSize();
        }
        return size2 / n().size();
    }

    public final int m(androidx.compose.foundation.lazy.r rVar) {
        return rVar.getOrientation() == Orientation.Vertical ? o4.u.m5761getHeightimpl(rVar.mo747getViewportSizeYbymL2g()) : o4.u.m5762getWidthimpl(rVar.mo747getViewportSizeYbymL2g());
    }

    public final List n() {
        return this.f7168a.getLayoutInfo().getVisibleItemsInfo();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(androidx.compose.foundation.gestures.x r23, float r24, kotlin.coroutines.e r25) {
        /*
            r22 = this;
            r0 = r22
            r1 = r23
            r2 = r24
            r3 = r25
            boolean r4 = r3 instanceof androidx.compose.material3.SnapFlingBehavior$longSnap$1
            if (r4 == 0) goto L1c
            r4 = r3
            androidx.compose.material3.SnapFlingBehavior$longSnap$1 r4 = (androidx.compose.material3.SnapFlingBehavior$longSnap$1) r4
            int r5 = r4.label
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.label = r5
        L1a:
            r11 = r4
            goto L22
        L1c:
            androidx.compose.material3.SnapFlingBehavior$longSnap$1 r4 = new androidx.compose.material3.SnapFlingBehavior$longSnap$1
            r4.<init>(r0, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r11.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r5 = r11.label
            r6 = 2
            r7 = 1
            if (r5 == 0) goto L4b
            if (r5 == r7) goto L3e
            if (r5 != r6) goto L36
            kotlin.l.throwOnFailure(r3)
            return r3
        L36:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L3e:
            java.lang.Object r1 = r11.L$1
            androidx.compose.foundation.gestures.x r1 = (androidx.compose.foundation.gestures.x) r1
            java.lang.Object r2 = r11.L$0
            androidx.compose.material3.SnapFlingBehavior r2 = (androidx.compose.material3.SnapFlingBehavior) r2
            kotlin.l.throwOnFailure(r3)
            r5 = r2
            goto L7a
        L4b:
            kotlin.l.throwOnFailure(r3)
            androidx.compose.animation.core.v r3 = r0.f7169b
            r5 = 0
            float r3 = androidx.compose.animation.core.x.calculateTargetValue(r3, r5, r2)
            float r3 = java.lang.Math.abs(r3)
            float r8 = r0.l()
            float r3 = r3 - r8
            float r3 = kotlin.ranges.f.coerceAtLeast(r3, r5)
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 != 0) goto L67
            goto L6c
        L67:
            float r5 = java.lang.Math.signum(r2)
            float r3 = r3 * r5
        L6c:
            r11.L$0 = r0
            r11.L$1 = r1
            r11.label = r7
            java.lang.Object r3 = r0.p(r1, r3, r2, r11)
            if (r3 != r4) goto L79
            goto Lab
        L79:
            r5 = r0
        L7a:
            androidx.compose.material3.j r3 = (androidx.compose.material3.j) r3
            java.lang.Object r2 = r3.component1()
            java.lang.Number r2 = (java.lang.Number) r2
            float r7 = r2.floatValue()
            androidx.compose.animation.core.h r12 = r3.component2()
            r20 = 30
            r21 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r17 = 0
            r19 = 0
            androidx.compose.animation.core.h r9 = androidx.compose.animation.core.i.copy$default(r12, r13, r14, r15, r17, r19, r20, r21)
            androidx.compose.animation.core.f r10 = r5.f7170c
            r2 = 0
            r11.L$0 = r2
            r11.L$1 = r2
            r11.label = r6
            r8 = r7
            r6 = r1
            java.lang.Object r1 = r5.c(r6, r7, r8, r9, r10, r11)
            if (r1 != r4) goto Lac
        Lab:
            return r4
        Lac:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SnapFlingBehavior.o(androidx.compose.foundation.gestures.x, float, kotlin.coroutines.e):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object p(androidx.compose.foundation.gestures.x r17, float r18, float r19, kotlin.coroutines.e r20) {
        /*
            r16 = this;
            r0 = r16
            r1 = r20
            boolean r2 = r1 instanceof androidx.compose.material3.SnapFlingBehavior$runApproach$1
            if (r2 == 0) goto L18
            r2 = r1
            androidx.compose.material3.SnapFlingBehavior$runApproach$1 r2 = (androidx.compose.material3.SnapFlingBehavior$runApproach$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L18
            int r3 = r3 - r4
            r2.label = r3
        L16:
            r5 = r2
            goto L1e
        L18:
            androidx.compose.material3.SnapFlingBehavior$runApproach$1 r2 = new androidx.compose.material3.SnapFlingBehavior$runApproach$1
            r2.<init>(r0, r1)
            goto L16
        L1e:
            java.lang.Object r1 = r5.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r5.label
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r2 = r5.L$0
            androidx.compose.material3.SnapFlingBehavior r2 = (androidx.compose.material3.SnapFlingBehavior) r2
            kotlin.l.throwOnFailure(r1)
            r0 = r2
            goto L62
        L34:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L3c:
            kotlin.l.throwOnFailure(r1)
            r14 = 28
            r15 = 0
            r7 = 0
            r9 = 0
            r11 = 0
            r13 = 0
            r8 = r19
            androidx.compose.animation.core.h r1 = androidx.compose.animation.core.i.AnimationState$default(r7, r8, r9, r11, r13, r14, r15)
            androidx.compose.animation.core.v r4 = r0.f7169b
            r5.L$0 = r0
            r5.label = r3
            r2 = r18
            r3 = r1
            r1 = r17
            java.lang.Object r1 = r0.a(r1, r2, r3, r4, r5)
            if (r1 != r6) goto L60
            return r6
        L60:
            r0 = r16
        L62:
            androidx.compose.material3.j r1 = (androidx.compose.material3.j) r1
            androidx.compose.animation.core.h r1 = r1.component2()
            java.lang.Object r2 = r1.getVelocity()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            androidx.compose.foundation.lazy.LazyListState r3 = r0.f7168a
            float r0 = r0.h(r2, r3)
            androidx.compose.material3.j r2 = new androidx.compose.material3.j
            java.lang.Float r0 = pb.a.boxFloat(r0)
            r2.<init>(r0, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SnapFlingBehavior.p(androidx.compose.foundation.gestures.x, float, float, kotlin.coroutines.e):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.compose.foundation.gestures.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object performFling(@org.jetbrains.annotations.NotNull androidx.compose.foundation.gestures.x r5, float r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.e<? super java.lang.Float> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof androidx.compose.material3.SnapFlingBehavior.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            androidx.compose.material3.SnapFlingBehavior$performFling$1 r0 = (androidx.compose.material3.SnapFlingBehavior.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.material3.SnapFlingBehavior$performFling$1 r0 = new androidx.compose.material3.SnapFlingBehavior$performFling$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.l.throwOnFailure(r7)
            goto L3d
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.l.throwOnFailure(r7)
            r0.label = r3
            java.lang.Object r7 = r4.k(r5, r6, r0)
            if (r7 != r1) goto L3d
            return r1
        L3d:
            androidx.compose.material3.j r7 = (androidx.compose.material3.j) r7
            java.lang.Object r5 = r7.component1()
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            androidx.compose.animation.core.h r6 = r7.component2()
            r7 = 0
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 != 0) goto L53
            goto L5d
        L53:
            java.lang.Object r5 = r6.getVelocity()
            java.lang.Number r5 = (java.lang.Number) r5
            float r7 = r5.floatValue()
        L5d:
            java.lang.Float r5 = pb.a.boxFloat(r7)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SnapFlingBehavior.performFling(androidx.compose.foundation.gestures.x, float, kotlin.coroutines.e):java.lang.Object");
    }

    public final Object q(androidx.compose.foundation.gestures.x xVar, float f10, kotlin.coroutines.e eVar) {
        float fH = h(0.0f, this.f7168a);
        return c(xVar, fH, fH, androidx.compose.animation.core.i.AnimationState$default(0.0f, f10, 0L, 0L, false, 28, null), this.f7170c, eVar);
    }
}
