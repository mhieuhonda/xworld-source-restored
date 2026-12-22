package androidx.compose.foundation.lazy.layout;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.runtime.j3;
import androidx.compose.runtime.m1;
import androidx.compose.runtime.s1;
import androidx.compose.runtime.z1;
import androidx.compose.ui.graphics.m4;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import o4.q;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class LazyLayoutAnimation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CoroutineScope f5576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.compose.animation.core.c0 f5577b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.compose.animation.core.c0 f5578c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s1 f5579d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final s1 f5580e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f5581f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Animatable f5582g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Animatable f5583h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final s1 f5584i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final m1 f5585j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Function1 f5586k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f5587l;

    @NotNull
    public static final a Companion = new a(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final long f5575m = o4.r.IntOffset(Integer.MAX_VALUE, Integer.MAX_VALUE);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getNotInitialized-nOcc-ac, reason: not valid java name */
        public final long m721getNotInitializednOccac() {
            return LazyLayoutAnimation.f5575m;
        }

        public a() {
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.LazyLayoutAnimation$animateAppearance$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @pb.d(c = "androidx.compose.foundation.lazy.layout.LazyLayoutAnimation$animateAppearance$1", f = "LazyLayoutAnimation.kt", i = {}, l = {ModuleDescriptor.MODULE_VERSION, 156}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Unit>, Object> {
        final /* synthetic */ androidx.compose.animation.core.c0 $spec;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(androidx.compose.animation.core.c0 c0Var, kotlin.coroutines.e<? super AnonymousClass1> eVar) {
            super(2, eVar);
            this.$spec = c0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final kotlin.coroutines.e<Unit> create(Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
            return LazyLayoutAnimation.this.new AnonymousClass1(this.$spec, eVar);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x005b, code lost:
        
            if (androidx.compose.animation.core.Animatable.animateTo$default(r4, r5, r6, null, r8, r9, 4, null) == r0) goto L22;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r13) throws java.lang.Throwable {
            /*
                r12 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
                int r1 = r12.label
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L24
                if (r1 == r4) goto L20
                if (r1 != r3) goto L18
                kotlin.l.throwOnFailure(r13)     // Catch: java.lang.Throwable -> L14
                r9 = r12
                goto L5e
            L14:
                r0 = move-exception
                r13 = r0
                r9 = r12
                goto L6c
            L18:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r0)
                throw r13
            L20:
                kotlin.l.throwOnFailure(r13)     // Catch: java.lang.Throwable -> L14
                goto L3c
            L24:
                kotlin.l.throwOnFailure(r13)
                androidx.compose.foundation.lazy.layout.LazyLayoutAnimation r13 = androidx.compose.foundation.lazy.layout.LazyLayoutAnimation.this     // Catch: java.lang.Throwable -> L69
                androidx.compose.animation.core.Animatable r13 = androidx.compose.foundation.lazy.layout.LazyLayoutAnimation.access$getVisibilityAnimation$p(r13)     // Catch: java.lang.Throwable -> L69
                r1 = 0
                java.lang.Float r1 = pb.a.boxFloat(r1)     // Catch: java.lang.Throwable -> L69
                r12.label = r4     // Catch: java.lang.Throwable -> L69
                java.lang.Object r13 = r13.snapTo(r1, r12)     // Catch: java.lang.Throwable -> L69
                if (r13 != r0) goto L3c
                r9 = r12
                goto L5d
            L3c:
                androidx.compose.foundation.lazy.layout.LazyLayoutAnimation r13 = androidx.compose.foundation.lazy.layout.LazyLayoutAnimation.this     // Catch: java.lang.Throwable -> L69
                androidx.compose.animation.core.Animatable r4 = androidx.compose.foundation.lazy.layout.LazyLayoutAnimation.access$getVisibilityAnimation$p(r13)     // Catch: java.lang.Throwable -> L69
                r13 = 1065353216(0x3f800000, float:1.0)
                java.lang.Float r5 = pb.a.boxFloat(r13)     // Catch: java.lang.Throwable -> L69
                androidx.compose.animation.core.c0 r6 = r12.$spec     // Catch: java.lang.Throwable -> L69
                androidx.compose.foundation.lazy.layout.LazyLayoutAnimation$animateAppearance$1$1 r8 = new androidx.compose.foundation.lazy.layout.LazyLayoutAnimation$animateAppearance$1$1     // Catch: java.lang.Throwable -> L69
                androidx.compose.foundation.lazy.layout.LazyLayoutAnimation r13 = androidx.compose.foundation.lazy.layout.LazyLayoutAnimation.this     // Catch: java.lang.Throwable -> L69
                r8.<init>()     // Catch: java.lang.Throwable -> L69
                r12.label = r3     // Catch: java.lang.Throwable -> L69
                r7 = 0
                r10 = 4
                r11 = 0
                r9 = r12
                java.lang.Object r13 = androidx.compose.animation.core.Animatable.animateTo$default(r4, r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L66
                if (r13 != r0) goto L5e
            L5d:
                return r0
            L5e:
                androidx.compose.foundation.lazy.layout.LazyLayoutAnimation r13 = androidx.compose.foundation.lazy.layout.LazyLayoutAnimation.this
                androidx.compose.foundation.lazy.layout.LazyLayoutAnimation.access$setAppearanceAnimationInProgress(r13, r2)
                kotlin.Unit r13 = kotlin.Unit.INSTANCE
                return r13
            L66:
                r0 = move-exception
            L67:
                r13 = r0
                goto L6c
            L69:
                r0 = move-exception
                r9 = r12
                goto L67
            L6c:
                androidx.compose.foundation.lazy.layout.LazyLayoutAnimation r0 = androidx.compose.foundation.lazy.layout.LazyLayoutAnimation.this
                androidx.compose.foundation.lazy.layout.LazyLayoutAnimation.access$setAppearanceAnimationInProgress(r0, r2)
                throw r13
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.layout.LazyLayoutAnimation.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull CoroutineScope coroutineScope, kotlin.coroutines.e<? super Unit> eVar) {
            return ((AnonymousClass1) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.LazyLayoutAnimation$cancelPlacementAnimation$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @pb.d(c = "androidx.compose.foundation.lazy.layout.LazyLayoutAnimation$cancelPlacementAnimation$1", f = "LazyLayoutAnimation.kt", i = {}, l = {92}, m = "invokeSuspend", n = {}, s = {})
    public static final class C08291 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Unit>, Object> {
        int label;

        public C08291(kotlin.coroutines.e<? super C08291> eVar) {
            super(2, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final kotlin.coroutines.e<Unit> create(Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
            return LazyLayoutAnimation.this.new C08291(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                kotlin.l.throwOnFailure(obj);
                Animatable animatable = LazyLayoutAnimation.this.f5582g;
                o4.q qVarM5711boximpl = o4.q.m5711boximpl(o4.q.Companion.m5730getZeronOccac());
                this.label = 1;
                if (animatable.snapTo(qVarM5711boximpl, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.l.throwOnFailure(obj);
            }
            LazyLayoutAnimation.this.c(o4.q.Companion.m5730getZeronOccac());
            LazyLayoutAnimation.this.b(false);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull CoroutineScope coroutineScope, kotlin.coroutines.e<? super Unit> eVar) {
            return ((C08291) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.LazyLayoutAnimation$stopAnimations$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @pb.d(c = "androidx.compose.foundation.lazy.layout.LazyLayoutAnimation$stopAnimations$1", f = "LazyLayoutAnimation.kt", i = {}, l = {169}, m = "invokeSuspend", n = {}, s = {})
    public static final class C08301 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Unit>, Object> {
        int label;

        public C08301(kotlin.coroutines.e<? super C08301> eVar) {
            super(2, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final kotlin.coroutines.e<Unit> create(Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
            return LazyLayoutAnimation.this.new C08301(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                kotlin.l.throwOnFailure(obj);
                Animatable animatable = LazyLayoutAnimation.this.f5582g;
                this.label = 1;
                if (animatable.stop(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.l.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull CoroutineScope coroutineScope, kotlin.coroutines.e<? super Unit> eVar) {
            return ((C08301) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.LazyLayoutAnimation$stopAnimations$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @pb.d(c = "androidx.compose.foundation.lazy.layout.LazyLayoutAnimation$stopAnimations$2", f = "LazyLayoutAnimation.kt", i = {}, l = {175}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, kotlin.coroutines.e<? super Unit>, Object> {
        int label;

        public AnonymousClass2(kotlin.coroutines.e<? super AnonymousClass2> eVar) {
            super(2, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final kotlin.coroutines.e<Unit> create(Object obj, @NotNull kotlin.coroutines.e<?> eVar) {
            return LazyLayoutAnimation.this.new AnonymousClass2(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                kotlin.l.throwOnFailure(obj);
                Animatable animatable = LazyLayoutAnimation.this.f5583h;
                this.label = 1;
                if (animatable.stop(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.l.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull CoroutineScope coroutineScope, kotlin.coroutines.e<? super Unit> eVar) {
            return ((AnonymousClass2) create(coroutineScope, eVar)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public LazyLayoutAnimation(@NotNull CoroutineScope coroutineScope) {
        this.f5576a = coroutineScope;
        Boolean bool = Boolean.FALSE;
        this.f5579d = j3.mutableStateOf$default(bool, null, 2, null);
        this.f5580e = j3.mutableStateOf$default(bool, null, 2, null);
        long j10 = f5575m;
        this.f5581f = j10;
        q.a aVar = o4.q.Companion;
        String str = null;
        this.f5582g = new Animatable(o4.q.m5711boximpl(aVar.m5730getZeronOccac()), VectorConvertersKt.getVectorConverter(aVar), null, str, 12, null);
        this.f5583h = new Animatable(Float.valueOf(1.0f), VectorConvertersKt.getVectorConverter(FloatCompanionObject.INSTANCE), str, null, 12, null);
        this.f5584i = j3.mutableStateOf$default(o4.q.m5711boximpl(aVar.m5730getZeronOccac()), null, 2, null);
        this.f5585j = z1.mutableFloatStateOf(1.0f);
        this.f5586k = new Function1<m4, Unit>() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutAnimation$layerBlock$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(m4 m4Var) {
                invoke2(m4Var);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull m4 m4Var) {
                m4Var.setAlpha(this.this$0.getVisibility());
            }
        };
        this.f5587l = j10;
    }

    public final void a(boolean z10) {
        this.f5580e.setValue(Boolean.valueOf(z10));
    }

    public final void animateAppearance() {
        androidx.compose.animation.core.c0 c0Var = this.f5577b;
        if (isAppearanceAnimationInProgress() || c0Var == null) {
            return;
        }
        a(true);
        d(0.0f);
        BuildersKt__Builders_commonKt.launch$default(this.f5576a, null, null, new AnonymousClass1(c0Var, null), 3, null);
    }

    /* JADX INFO: renamed from: animatePlacementDelta--gyyYBs, reason: not valid java name */
    public final void m715animatePlacementDeltagyyYBs(long j10) {
        androidx.compose.animation.core.c0 c0Var = this.f5578c;
        if (c0Var == null) {
            return;
        }
        long jM717getPlacementDeltanOccac = m717getPlacementDeltanOccac();
        long jIntOffset = o4.r.IntOffset(o4.q.m5720getXimpl(jM717getPlacementDeltanOccac) - o4.q.m5720getXimpl(j10), o4.q.m5721getYimpl(jM717getPlacementDeltanOccac) - o4.q.m5721getYimpl(j10));
        c(jIntOffset);
        b(true);
        BuildersKt__Builders_commonKt.launch$default(this.f5576a, null, null, new LazyLayoutAnimation$animatePlacementDelta$1(this, c0Var, jIntOffset, null), 3, null);
    }

    public final void b(boolean z10) {
        this.f5579d.setValue(Boolean.valueOf(z10));
    }

    public final void c(long j10) {
        this.f5584i.setValue(o4.q.m5711boximpl(j10));
    }

    public final void cancelPlacementAnimation() {
        if (isPlacementAnimationInProgress()) {
            BuildersKt__Builders_commonKt.launch$default(this.f5576a, null, null, new C08291(null), 3, null);
        }
    }

    public final void d(float f10) {
        this.f5585j.setFloatValue(f10);
    }

    public final androidx.compose.animation.core.c0 getAppearanceSpec() {
        return this.f5577b;
    }

    @NotNull
    public final CoroutineScope getCoroutineScope() {
        return this.f5576a;
    }

    @NotNull
    public final Function1<m4, Unit> getLayerBlock() {
        return this.f5586k;
    }

    /* JADX INFO: renamed from: getLookaheadOffset-nOcc-ac, reason: not valid java name */
    public final long m716getLookaheadOffsetnOccac() {
        return this.f5587l;
    }

    /* JADX INFO: renamed from: getPlacementDelta-nOcc-ac, reason: not valid java name */
    public final long m717getPlacementDeltanOccac() {
        return ((o4.q) this.f5584i.getValue()).m5729unboximpl();
    }

    public final androidx.compose.animation.core.c0 getPlacementSpec() {
        return this.f5578c;
    }

    /* JADX INFO: renamed from: getRawOffset-nOcc-ac, reason: not valid java name */
    public final long m718getRawOffsetnOccac() {
        return this.f5581f;
    }

    public final float getVisibility() {
        return this.f5585j.getFloatValue();
    }

    public final boolean isAppearanceAnimationInProgress() {
        return ((Boolean) this.f5580e.getValue()).booleanValue();
    }

    public final boolean isPlacementAnimationInProgress() {
        return ((Boolean) this.f5579d.getValue()).booleanValue();
    }

    public final void setAppearanceSpec(androidx.compose.animation.core.c0 c0Var) {
        this.f5577b = c0Var;
    }

    /* JADX INFO: renamed from: setLookaheadOffset--gyyYBs, reason: not valid java name */
    public final void m719setLookaheadOffsetgyyYBs(long j10) {
        this.f5587l = j10;
    }

    public final void setPlacementSpec(androidx.compose.animation.core.c0 c0Var) {
        this.f5578c = c0Var;
    }

    /* JADX INFO: renamed from: setRawOffset--gyyYBs, reason: not valid java name */
    public final void m720setRawOffsetgyyYBs(long j10) {
        this.f5581f = j10;
    }

    public final void stopAnimations() {
        if (isPlacementAnimationInProgress()) {
            b(false);
            BuildersKt__Builders_commonKt.launch$default(this.f5576a, null, null, new C08301(null), 3, null);
        }
        if (isAppearanceAnimationInProgress()) {
            a(false);
            BuildersKt__Builders_commonKt.launch$default(this.f5576a, null, null, new AnonymousClass2(null), 3, null);
        }
        c(o4.q.Companion.m5730getZeronOccac());
        this.f5581f = f5575m;
        d(1.0f);
    }
}
