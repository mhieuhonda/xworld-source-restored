package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.VectorConvertersKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class FloatingActionButtonElevationAnimatable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f6955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f6956b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f6957c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f6958d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Animatable f6959e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.compose.foundation.interaction.f f6960f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.compose.foundation.interaction.f f6961g;

    /* JADX INFO: renamed from: androidx.compose.material3.FloatingActionButtonElevationAnimatable$animateElevation$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @pb.d(c = "androidx.compose.material3.FloatingActionButtonElevationAnimatable", f = "FloatingActionButton.kt", i = {0, 0}, l = {623}, m = "animateElevation", n = {"this", "to"}, s = {"L$0", "L$1"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(kotlin.coroutines.e<? super AnonymousClass1> eVar) {
            super(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FloatingActionButtonElevationAnimatable.this.animateElevation(null, this);
        }
    }

    public /* synthetic */ FloatingActionButtonElevationAnimatable(float f10, float f11, float f12, float f13, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, f12, f13);
    }

    public final float a(androidx.compose.foundation.interaction.f fVar) {
        return fVar instanceof androidx.compose.foundation.interaction.l ? this.f6956b : fVar instanceof androidx.compose.foundation.interaction.d ? this.f6957c : fVar instanceof androidx.compose.foundation.interaction.b ? this.f6958d : this.f6955a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object animateElevation(androidx.compose.foundation.interaction.f r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.e<? super kotlin.Unit> r7) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r7 instanceof androidx.compose.material3.FloatingActionButtonElevationAnimatable.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            androidx.compose.material3.FloatingActionButtonElevationAnimatable$animateElevation$1 r0 = (androidx.compose.material3.FloatingActionButtonElevationAnimatable.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.material3.FloatingActionButtonElevationAnimatable$animateElevation$1 r0 = new androidx.compose.material3.FloatingActionButtonElevationAnimatable$animateElevation$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r6 = r0.L$1
            androidx.compose.foundation.interaction.f r6 = (androidx.compose.foundation.interaction.f) r6
            java.lang.Object r0 = r0.L$0
            androidx.compose.material3.FloatingActionButtonElevationAnimatable r0 = (androidx.compose.material3.FloatingActionButtonElevationAnimatable) r0
            kotlin.l.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L31
            goto L6b
        L31:
            r7 = move-exception
            goto L70
        L33:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3b:
            kotlin.l.throwOnFailure(r7)
            float r7 = r5.a(r6)
            r5.f6961g = r6
            androidx.compose.animation.core.Animatable r2 = r5.f6959e     // Catch: java.lang.Throwable -> L67
            java.lang.Object r2 = r2.getTargetValue()     // Catch: java.lang.Throwable -> L67
            o4.i r2 = (o4.i) r2     // Catch: java.lang.Throwable -> L67
            float r2 = r2.m5616unboximpl()     // Catch: java.lang.Throwable -> L67
            boolean r2 = o4.i.m5607equalsimpl0(r2, r7)     // Catch: java.lang.Throwable -> L67
            if (r2 != 0) goto L6a
            androidx.compose.animation.core.Animatable r2 = r5.f6959e     // Catch: java.lang.Throwable -> L67
            androidx.compose.foundation.interaction.f r4 = r5.f6960f     // Catch: java.lang.Throwable -> L67
            r0.L$0 = r5     // Catch: java.lang.Throwable -> L67
            r0.L$1 = r6     // Catch: java.lang.Throwable -> L67
            r0.label = r3     // Catch: java.lang.Throwable -> L67
            java.lang.Object r7 = androidx.compose.material3.c1.m1575animateElevationrAjV9yQ(r2, r7, r4, r6, r0)     // Catch: java.lang.Throwable -> L67
            if (r7 != r1) goto L6a
            return r1
        L67:
            r7 = move-exception
            r0 = r5
            goto L70
        L6a:
            r0 = r5
        L6b:
            r0.f6960f = r6
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L70:
            r0.f6960f = r6
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.FloatingActionButtonElevationAnimatable.animateElevation(androidx.compose.foundation.interaction.f, kotlin.coroutines.e):java.lang.Object");
    }

    @NotNull
    public final androidx.compose.runtime.r3 asState() {
        return this.f6959e.asState();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(kotlin.coroutines.e r5) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r5 instanceof androidx.compose.material3.FloatingActionButtonElevationAnimatable$snapElevation$1
            if (r0 == 0) goto L13
            r0 = r5
            androidx.compose.material3.FloatingActionButtonElevationAnimatable$snapElevation$1 r0 = (androidx.compose.material3.FloatingActionButtonElevationAnimatable$snapElevation$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.material3.FloatingActionButtonElevationAnimatable$snapElevation$1 r0 = new androidx.compose.material3.FloatingActionButtonElevationAnimatable$snapElevation$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r0 = r0.L$0
            androidx.compose.material3.FloatingActionButtonElevationAnimatable r0 = (androidx.compose.material3.FloatingActionButtonElevationAnimatable) r0
            kotlin.l.throwOnFailure(r5)     // Catch: java.lang.Throwable -> L2d
            goto L64
        L2d:
            r5 = move-exception
            goto L6b
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L37:
            kotlin.l.throwOnFailure(r5)
            androidx.compose.foundation.interaction.f r5 = r4.f6961g
            float r5 = r4.a(r5)
            androidx.compose.animation.core.Animatable r2 = r4.f6959e
            java.lang.Object r2 = r2.getTargetValue()
            o4.i r2 = (o4.i) r2
            float r2 = r2.m5616unboximpl()
            boolean r2 = o4.i.m5607equalsimpl0(r2, r5)
            if (r2 != 0) goto L70
            androidx.compose.animation.core.Animatable r2 = r4.f6959e     // Catch: java.lang.Throwable -> L69
            o4.i r5 = o4.i.m5600boximpl(r5)     // Catch: java.lang.Throwable -> L69
            r0.L$0 = r4     // Catch: java.lang.Throwable -> L69
            r0.label = r3     // Catch: java.lang.Throwable -> L69
            java.lang.Object r5 = r2.snapTo(r5, r0)     // Catch: java.lang.Throwable -> L69
            if (r5 != r1) goto L63
            return r1
        L63:
            r0 = r4
        L64:
            androidx.compose.foundation.interaction.f r5 = r0.f6961g
            r0.f6960f = r5
            goto L70
        L69:
            r5 = move-exception
            r0 = r4
        L6b:
            androidx.compose.foundation.interaction.f r1 = r0.f6961g
            r0.f6960f = r1
            throw r5
        L70:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.FloatingActionButtonElevationAnimatable.b(kotlin.coroutines.e):java.lang.Object");
    }

    /* JADX INFO: renamed from: updateElevation-lDy3nrA, reason: not valid java name */
    public final Object m1300updateElevationlDy3nrA(float f10, float f11, float f12, float f13, @NotNull kotlin.coroutines.e<? super Unit> eVar) throws Throwable {
        this.f6955a = f10;
        this.f6956b = f11;
        this.f6957c = f12;
        this.f6958d = f13;
        Object objB = b(eVar);
        return objB == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objB : Unit.INSTANCE;
    }

    public FloatingActionButtonElevationAnimatable(float f10, float f11, float f12, float f13) {
        this.f6955a = f10;
        this.f6956b = f11;
        this.f6957c = f12;
        this.f6958d = f13;
        this.f6959e = new Animatable(o4.i.m5600boximpl(this.f6955a), VectorConvertersKt.getVectorConverter(o4.i.Companion), null, null, 12, null);
    }
}
