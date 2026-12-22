package androidx.compose.animation.core;

import androidx.compose.animation.core.Transition;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.c3;
import androidx.compose.runtime.g3;
import androidx.compose.runtime.h2;
import androidx.compose.runtime.j3;
import androidx.compose.runtime.r3;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.t2;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class Transition {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b1 f4332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.runtime.s1 f4334c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.runtime.s1 f4335d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.compose.runtime.q1 f4336e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.compose.runtime.q1 f4337f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.compose.runtime.s1 f4338g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SnapshotStateList f4339h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final SnapshotStateList f4340i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final androidx.compose.runtime.s1 f4341j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f4342k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final r3 f4343l;

    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d1 f4344a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f4345b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final androidx.compose.runtime.s1 f4346c = j3.mutableStateOf$default(null, null, 2, null);

        /* JADX INFO: renamed from: androidx.compose.animation.core.Transition$a$a, reason: collision with other inner class name */
        public final class C0034a implements r3 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final d f4348a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public Function1 f4349b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public Function1 f4350c;

            public C0034a(@NotNull androidx.compose.animation.core.Transition.d dVar, @NotNull Function1<? super b, ? extends c0> function1, @NotNull Function1<Object, Object> function12) {
                this.f4348a = dVar;
                this.f4349b = function1;
                this.f4350c = function12;
            }

            @NotNull
            public final androidx.compose.animation.core.Transition.d getAnimation() {
                return this.f4348a;
            }

            @NotNull
            public final Function1<Object, Object> getTargetValueByState() {
                return this.f4350c;
            }

            @NotNull
            public final Function1<b, c0> getTransitionSpec() {
                return this.f4349b;
            }

            @Override // androidx.compose.runtime.r3
            public Object getValue() {
                updateAnimationStates(Transition.this.getSegment());
                return this.f4348a.getValue();
            }

            public final void setTargetValueByState(@NotNull Function1<Object, Object> function1) {
                this.f4350c = function1;
            }

            public final void setTransitionSpec(@NotNull Function1<? super b, ? extends c0> function1) {
                this.f4349b = function1;
            }

            public final void updateAnimationStates(@NotNull b bVar) {
                Object objInvoke = this.f4350c.invoke(bVar.getTargetState());
                if (!Transition.this.isSeeking()) {
                    this.f4348a.updateTargetValue$animation_core_release(objInvoke, (c0) this.f4349b.invoke(bVar));
                } else {
                    this.f4348a.updateInitialAndTargetValue$animation_core_release(this.f4350c.invoke(bVar.getInitialState()), objInvoke, (c0) this.f4349b.invoke(bVar));
                }
            }
        }

        public a(@NotNull d1 d1Var, @NotNull String str) {
            this.f4344a = d1Var;
            this.f4345b = str;
        }

        @NotNull
        public final r3 animate(@NotNull Function1<? super b, ? extends c0> function1, @NotNull Function1<Object, Object> function12) {
            C0034a data$animation_core_release = getData$animation_core_release();
            if (data$animation_core_release == null) {
                Transition transition = Transition.this;
                data$animation_core_release = new C0034a(transition.new d(function12.invoke(transition.getCurrentState()), i.createZeroVectorFrom(this.f4344a, function12.invoke(Transition.this.getCurrentState())), this.f4344a, this.f4345b), function1, function12);
                Transition transition2 = Transition.this;
                setData$animation_core_release(data$animation_core_release);
                transition2.addAnimation$animation_core_release(data$animation_core_release.getAnimation());
            }
            Transition transition3 = Transition.this;
            data$animation_core_release.setTargetValueByState(function12);
            data$animation_core_release.setTransitionSpec(function1);
            data$animation_core_release.updateAnimationStates(transition3.getSegment());
            return data$animation_core_release;
        }

        public final androidx.compose.animation.core.Transition.a.a getData$animation_core_release() {
            return (C0034a) this.f4346c.getValue();
        }

        @NotNull
        public final String getLabel() {
            return this.f4345b;
        }

        @NotNull
        public final d1 getTypeConverter() {
            return this.f4344a;
        }

        public final void setData$animation_core_release(androidx.compose.animation.core.Transition.a.a aVar) {
            this.f4346c.setValue(aVar);
        }

        public final void setupSeeking$animation_core_release() {
            C0034a data$animation_core_release = getData$animation_core_release();
            if (data$animation_core_release != null) {
                Transition transition = Transition.this;
                data$animation_core_release.getAnimation().updateInitialAndTargetValue$animation_core_release(data$animation_core_release.getTargetValueByState().invoke(transition.getSegment().getInitialState()), data$animation_core_release.getTargetValueByState().invoke(transition.getSegment().getTargetState()), data$animation_core_release.getTransitionSpec().invoke(transition.getSegment()));
            }
        }
    }

    public interface b {
        Object getInitialState();

        Object getTargetState();

        boolean isTransitioningTo(Object obj, Object obj2);
    }

    public static final class c implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f4352a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f4353b;

        public c(Object obj, Object obj2) {
            this.f4352a = obj;
            this.f4353b = obj2;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.areEqual(getInitialState(), bVar.getInitialState()) && Intrinsics.areEqual(getTargetState(), bVar.getTargetState());
        }

        @Override // androidx.compose.animation.core.Transition.b
        public Object getInitialState() {
            return this.f4352a;
        }

        @Override // androidx.compose.animation.core.Transition.b
        public Object getTargetState() {
            return this.f4353b;
        }

        public int hashCode() {
            Object initialState = getInitialState();
            int iHashCode = (initialState != null ? initialState.hashCode() : 0) * 31;
            Object targetState = getTargetState();
            return iHashCode + (targetState != null ? targetState.hashCode() : 0);
        }

        @Override // androidx.compose.animation.core.Transition.b
        public /* bridge */ /* synthetic */ boolean isTransitioningTo(Object obj, Object obj2) {
            return a1.a(this, obj, obj2);
        }
    }

    public final class d implements r3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d1 f4354a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f4355b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final androidx.compose.runtime.s1 f4356c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final androidx.compose.runtime.s1 f4358e;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final androidx.compose.runtime.s1 f4362i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public n f4363j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final c0 f4364k;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final androidx.compose.runtime.s1 f4357d = j3.mutableStateOf$default(g.spring$default(0.0f, 0.0f, null, 7, null), null, 2, null);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final androidx.compose.runtime.s1 f4359f = j3.mutableStateOf$default(Boolean.TRUE, null, 2, null);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final androidx.compose.runtime.q1 f4360g = c3.mutableLongStateOf(0);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final androidx.compose.runtime.s1 f4361h = j3.mutableStateOf$default(Boolean.FALSE, null, 2, null);

        public d(Object obj, @NotNull n nVar, @NotNull d1 d1Var, @NotNull String str) {
            Object objInvoke;
            this.f4354a = d1Var;
            this.f4355b = str;
            this.f4356c = j3.mutableStateOf$default(obj, null, 2, null);
            this.f4358e = j3.mutableStateOf$default(new z0(getAnimationSpec(), d1Var, obj, c(), nVar), null, 2, null);
            this.f4362i = j3.mutableStateOf$default(obj, null, 2, null);
            this.f4363j = nVar;
            Float f10 = w1.getVisibilityThresholdMap().get(d1Var);
            if (f10 != null) {
                float fFloatValue = f10.floatValue();
                n nVarInvoke = d1Var.getConvertToVector().invoke(obj);
                int size$animation_core_release = nVarInvoke.getSize$animation_core_release();
                for (int i10 = 0; i10 < size$animation_core_release; i10++) {
                    nVarInvoke.set$animation_core_release(i10, fFloatValue);
                }
                objInvoke = this.f4354a.getConvertFromVector().invoke(nVarInvoke);
            } else {
                objInvoke = null;
            }
            this.f4364k = g.spring$default(0.0f, 0.0f, objInvoke, 3, null);
        }

        public static /* synthetic */ void j(d dVar, Object obj, boolean z10, int i10, Object obj2) {
            if ((i10 & 1) != 0) {
                obj = dVar.getValue();
            }
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            dVar.i(obj, z10);
        }

        public final boolean a() {
            return ((Boolean) this.f4361h.getValue()).booleanValue();
        }

        public final long b() {
            return this.f4360g.getLongValue();
        }

        public final Object c() {
            return this.f4356c.getValue();
        }

        public final void d(z0 z0Var) {
            this.f4358e.setValue(z0Var);
        }

        public final void e(c0 c0Var) {
            this.f4357d.setValue(c0Var);
        }

        public final void f(boolean z10) {
            this.f4361h.setValue(Boolean.valueOf(z10));
        }

        public final void g(long j10) {
            this.f4360g.setLongValue(j10);
        }

        @NotNull
        public final z0 getAnimation() {
            return (z0) this.f4358e.getValue();
        }

        @NotNull
        public final c0 getAnimationSpec() {
            return (c0) this.f4357d.getValue();
        }

        public final long getDurationNanos$animation_core_release() {
            return getAnimation().getDurationNanos();
        }

        @NotNull
        public final String getLabel() {
            return this.f4355b;
        }

        @NotNull
        public final d1 getTypeConverter() {
            return this.f4354a;
        }

        @Override // androidx.compose.runtime.r3
        public Object getValue() {
            return this.f4362i.getValue();
        }

        public final void h(Object obj) {
            this.f4356c.setValue(obj);
        }

        public final void i(Object obj, boolean z10) {
            c0 animationSpec = (!z10 || (getAnimationSpec() instanceof w0)) ? getAnimationSpec() : this.f4364k;
            d(new z0(animationSpec, this.f4354a, obj, c(), this.f4363j));
            Transition.this.b();
        }

        public final boolean isFinished$animation_core_release() {
            return ((Boolean) this.f4359f.getValue()).booleanValue();
        }

        public final void onPlayTimeChanged$animation_core_release(long j10, float f10) {
            long durationNanos;
            if (f10 > 0.0f) {
                float fB = (j10 - b()) / f10;
                if (Float.isNaN(fB)) {
                    throw new IllegalStateException(("Duration scale adjusted time is NaN. Duration scale: " + f10 + ",playTimeNanos: " + j10 + ", offsetTimeNanos: " + b()).toString());
                }
                durationNanos = (long) fB;
            } else {
                durationNanos = getAnimation().getDurationNanos();
            }
            setValue$animation_core_release(getAnimation().getValueFromNanos(durationNanos));
            this.f4363j = getAnimation().getVelocityVectorFromNanos(durationNanos);
            if (getAnimation().isFinishedFromNanos(durationNanos)) {
                setFinished$animation_core_release(true);
                g(0L);
            }
        }

        public final void resetAnimation$animation_core_release() {
            f(true);
        }

        public final void seekTo$animation_core_release(long j10) {
            setValue$animation_core_release(getAnimation().getValueFromNanos(j10));
            this.f4363j = getAnimation().getVelocityVectorFromNanos(j10);
        }

        public final void setFinished$animation_core_release(boolean z10) {
            this.f4359f.setValue(Boolean.valueOf(z10));
        }

        public void setValue$animation_core_release(Object obj) {
            this.f4362i.setValue(obj);
        }

        @NotNull
        public String toString() {
            return "current value: " + getValue() + ", target: " + c() + ", spec: " + getAnimationSpec();
        }

        public final void updateInitialAndTargetValue$animation_core_release(Object obj, Object obj2, @NotNull c0 c0Var) {
            h(obj2);
            e(c0Var);
            if (Intrinsics.areEqual(getAnimation().getInitialValue(), obj) && Intrinsics.areEqual(getAnimation().getTargetValue(), obj2)) {
                return;
            }
            j(this, obj, false, 2, null);
        }

        public final void updateTargetValue$animation_core_release(Object obj, @NotNull c0 c0Var) {
            if (!Intrinsics.areEqual(c(), obj) || a()) {
                h(obj);
                e(c0Var);
                j(this, null, !isFinished$animation_core_release(), 1, null);
                setFinished$animation_core_release(false);
                g(Transition.this.getPlayTimeNanos());
                f(false);
            }
        }
    }

    public Transition(@NotNull b1 b1Var, String str) {
        this.f4332a = b1Var;
        this.f4333b = str;
        this.f4334c = j3.mutableStateOf$default(getCurrentState(), null, 2, null);
        this.f4335d = j3.mutableStateOf$default(new c(getCurrentState(), getCurrentState()), null, 2, null);
        this.f4336e = c3.mutableLongStateOf(0L);
        this.f4337f = c3.mutableLongStateOf(Long.MIN_VALUE);
        this.f4338g = j3.mutableStateOf$default(Boolean.TRUE, null, 2, null);
        this.f4339h = g3.mutableStateListOf();
        this.f4340i = g3.mutableStateListOf();
        this.f4341j = j3.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        this.f4343l = g3.derivedStateOf(new Function0<Long>() { // from class: androidx.compose.animation.core.Transition$totalDurationNanos$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Long invoke() {
                SnapshotStateList snapshotStateList = this.this$0.f4339h;
                int size = snapshotStateList.size();
                long jMax = 0;
                for (int i10 = 0; i10 < size; i10++) {
                    jMax = Math.max(jMax, ((Transition.d) snapshotStateList.get(i10)).getDurationNanos$animation_core_release());
                }
                SnapshotStateList snapshotStateList2 = this.this$0.f4340i;
                int size2 = snapshotStateList2.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    jMax = Math.max(jMax, ((Transition) snapshotStateList2.get(i11)).getTotalDurationNanos());
                }
                return Long.valueOf(jMax);
            }
        });
        b1Var.transitionConfigured$animation_core_release(this);
    }

    public static /* synthetic */ void getPlayTimeNanos$annotations() {
    }

    public static /* synthetic */ void isSeeking$annotations() {
    }

    public final long a() {
        return this.f4337f.getLongValue();
    }

    public final boolean addAnimation$animation_core_release(@NotNull androidx.compose.animation.core.Transition.d dVar) {
        return this.f4339h.add(dVar);
    }

    public final boolean addTransition$animation_core_release(@NotNull Transition transition) {
        return this.f4340i.add(transition);
    }

    public final void animateTo$animation_core_release(final Object obj, androidx.compose.runtime.k kVar, final int i10) {
        int i11;
        androidx.compose.runtime.k kVarStartRestartGroup = kVar.startRestartGroup(-1493585151);
        if ((i10 & 14) == 0) {
            i11 = (kVarStartRestartGroup.changed(obj) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 112) == 0) {
            i11 |= kVarStartRestartGroup.changed(this) ? 32 : 16;
        }
        if ((i11 & 91) == 18 && kVarStartRestartGroup.getSkipping()) {
            kVarStartRestartGroup.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.m.isTraceInProgress()) {
                androidx.compose.runtime.m.traceEventStart(-1493585151, i11, -1, "androidx.compose.animation.core.Transition.animateTo (Transition.kt:639)");
            }
            if (!isSeeking()) {
                updateTarget$animation_core_release(obj, kVarStartRestartGroup, i11 & WebSocketProtocol.PAYLOAD_SHORT);
                if (!Intrinsics.areEqual(obj, getCurrentState()) || isRunning() || getUpdateChildrenNeeded$animation_core_release()) {
                    kVarStartRestartGroup.startReplaceableGroup(-561029496);
                    boolean zChanged = kVarStartRestartGroup.changed(this);
                    Object objRememberedValue = kVarStartRestartGroup.rememberedValue();
                    if (zChanged || objRememberedValue == androidx.compose.runtime.k.Companion.getEmpty()) {
                        objRememberedValue = new Transition$animateTo$1$1(this, null);
                        kVarStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    kVarStartRestartGroup.endReplaceableGroup();
                    EffectsKt.LaunchedEffect(this, (Function2<? super CoroutineScope, ? super kotlin.coroutines.e<? super Unit>, ? extends Object>) objRememberedValue, kVarStartRestartGroup, ((i11 >> 3) & 14) | 64);
                }
            }
            if (androidx.compose.runtime.m.isTraceInProgress()) {
                androidx.compose.runtime.m.traceEventEnd();
            }
        }
        t2 t2VarEndRestartGroup = kVarStartRestartGroup.endRestartGroup();
        if (t2VarEndRestartGroup != null) {
            t2VarEndRestartGroup.updateScope(new Function2<androidx.compose.runtime.k, Integer, Unit>() { // from class: androidx.compose.animation.core.Transition$animateTo$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.k kVar2, Integer num) {
                    invoke(kVar2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.k kVar2, int i12) {
                    this.$tmp0_rcvr.animateTo$animation_core_release(obj, kVar2, h2.updateChangedFlags(i10 | 1));
                }
            });
        }
    }

    public final void b() {
        setUpdateChildrenNeeded$animation_core_release(true);
        if (isSeeking()) {
            SnapshotStateList snapshotStateList = this.f4339h;
            int size = snapshotStateList.size();
            long jMax = 0;
            for (int i10 = 0; i10 < size; i10++) {
                d dVar = (d) snapshotStateList.get(i10);
                jMax = Math.max(jMax, dVar.getDurationNanos$animation_core_release());
                dVar.seekTo$animation_core_release(this.f4342k);
            }
            setUpdateChildrenNeeded$animation_core_release(false);
        }
    }

    public final void c(b bVar) {
        this.f4335d.setValue(bVar);
    }

    public final void d(long j10) {
        this.f4337f.setLongValue(j10);
    }

    @NotNull
    public final List<androidx.compose.animation.core.Transition.d> getAnimations() {
        return this.f4339h;
    }

    public final Object getCurrentState() {
        return this.f4332a.getCurrentState();
    }

    public final String getLabel() {
        return this.f4333b;
    }

    public final long getLastSeekedTimeNanos$animation_core_release() {
        return this.f4342k;
    }

    public final long getPlayTimeNanos() {
        return this.f4336e.getLongValue();
    }

    @NotNull
    public final b getSegment() {
        return (b) this.f4335d.getValue();
    }

    public final Object getTargetState() {
        return this.f4334c.getValue();
    }

    public final long getTotalDurationNanos() {
        return ((Number) this.f4343l.getValue()).longValue();
    }

    @NotNull
    public final List<Transition> getTransitions() {
        return this.f4340i;
    }

    public final boolean getUpdateChildrenNeeded$animation_core_release() {
        return ((Boolean) this.f4338g.getValue()).booleanValue();
    }

    public final boolean isRunning() {
        return a() != Long.MIN_VALUE;
    }

    public final boolean isSeeking() {
        return ((Boolean) this.f4341j.getValue()).booleanValue();
    }

    public final void onFrame$animation_core_release(long j10, float f10) {
        if (a() == Long.MIN_VALUE) {
            onTransitionStart$animation_core_release(j10);
        }
        setUpdateChildrenNeeded$animation_core_release(false);
        setPlayTimeNanos(j10 - a());
        SnapshotStateList snapshotStateList = this.f4339h;
        int size = snapshotStateList.size();
        boolean z10 = true;
        for (int i10 = 0; i10 < size; i10++) {
            d dVar = (d) snapshotStateList.get(i10);
            if (!dVar.isFinished$animation_core_release()) {
                dVar.onPlayTimeChanged$animation_core_release(getPlayTimeNanos(), f10);
            }
            if (!dVar.isFinished$animation_core_release()) {
                z10 = false;
            }
        }
        SnapshotStateList snapshotStateList2 = this.f4340i;
        int size2 = snapshotStateList2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            Transition transition = (Transition) snapshotStateList2.get(i11);
            if (!Intrinsics.areEqual(transition.getTargetState(), transition.getCurrentState())) {
                transition.onFrame$animation_core_release(getPlayTimeNanos(), f10);
            }
            if (!Intrinsics.areEqual(transition.getTargetState(), transition.getCurrentState())) {
                z10 = false;
            }
        }
        if (z10) {
            onTransitionEnd$animation_core_release();
        }
    }

    public final void onTransitionEnd$animation_core_release() {
        d(Long.MIN_VALUE);
        b1 b1Var = this.f4332a;
        if (b1Var instanceof q0) {
            ((q0) b1Var).setCurrentState$animation_core_release(getTargetState());
        }
        setPlayTimeNanos(0L);
        this.f4332a.setRunning$animation_core_release(false);
    }

    public final void onTransitionStart$animation_core_release(long j10) {
        d(j10);
        this.f4332a.setRunning$animation_core_release(true);
    }

    public final void removeAnimation$animation_core_release(@NotNull androidx.compose.animation.core.Transition.d dVar) {
        this.f4339h.remove(dVar);
    }

    public final boolean removeTransition$animation_core_release(@NotNull Transition transition) {
        return this.f4340i.remove(transition);
    }

    public final void seek(Object obj, Object obj2, long j10) {
        d(Long.MIN_VALUE);
        this.f4332a.setRunning$animation_core_release(false);
        if (!isSeeking() || !Intrinsics.areEqual(getCurrentState(), obj) || !Intrinsics.areEqual(getTargetState(), obj2)) {
            if (!Intrinsics.areEqual(getCurrentState(), obj)) {
                b1 b1Var = this.f4332a;
                if (b1Var instanceof q0) {
                    ((q0) b1Var).setCurrentState$animation_core_release(obj);
                }
            }
            setTargetState$animation_core_release(obj2);
            setSeeking$animation_core_release(true);
            c(new c(obj, obj2));
        }
        SnapshotStateList snapshotStateList = this.f4340i;
        int size = snapshotStateList.size();
        for (int i10 = 0; i10 < size; i10++) {
            Transition transition = (Transition) snapshotStateList.get(i10);
            Intrinsics.checkNotNull(transition, "null cannot be cast to non-null type androidx.compose.animation.core.Transition<kotlin.Any>");
            if (transition.isSeeking()) {
                transition.seek(transition.getCurrentState(), transition.getTargetState(), j10);
            }
        }
        SnapshotStateList snapshotStateList2 = this.f4339h;
        int size2 = snapshotStateList2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            ((d) snapshotStateList2.get(i11)).seekTo$animation_core_release(j10);
        }
        this.f4342k = j10;
    }

    public final void setLastSeekedTimeNanos$animation_core_release(long j10) {
        this.f4342k = j10;
    }

    public final void setPlayTimeNanos(long j10) {
        this.f4336e.setLongValue(j10);
    }

    public final void setSeeking$animation_core_release(boolean z10) {
        this.f4341j.setValue(Boolean.valueOf(z10));
    }

    public final void setTargetState$animation_core_release(Object obj) {
        this.f4334c.setValue(obj);
    }

    public final void setUpdateChildrenNeeded$animation_core_release(boolean z10) {
        this.f4338g.setValue(Boolean.valueOf(z10));
    }

    @NotNull
    public String toString() {
        List<androidx.compose.animation.core.Transition.d> animations = getAnimations();
        int size = animations.size();
        String str = "Transition animation values: ";
        for (int i10 = 0; i10 < size; i10++) {
            str = str + animations.get(i10) + ", ";
        }
        return str;
    }

    public final void updateTarget$animation_core_release(final Object obj, androidx.compose.runtime.k kVar, final int i10) {
        androidx.compose.runtime.k kVarStartRestartGroup = kVar.startRestartGroup(-583974681);
        int i11 = (i10 & 14) == 0 ? (kVarStartRestartGroup.changed(obj) ? 4 : 2) | i10 : i10;
        if ((i10 & 112) == 0) {
            i11 |= kVarStartRestartGroup.changed(this) ? 32 : 16;
        }
        if ((i11 & 91) == 18 && kVarStartRestartGroup.getSkipping()) {
            kVarStartRestartGroup.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.m.isTraceInProgress()) {
                androidx.compose.runtime.m.traceEventStart(-583974681, i11, -1, "androidx.compose.animation.core.Transition.updateTarget (Transition.kt:608)");
            }
            if (!isSeeking() && !Intrinsics.areEqual(getTargetState(), obj)) {
                c(new c(getTargetState(), obj));
                if (!Intrinsics.areEqual(getCurrentState(), getTargetState())) {
                    b1 b1Var = this.f4332a;
                    if (!(b1Var instanceof q0)) {
                        throw new IllegalStateException("Can only update the current state with MutableTransitionState");
                    }
                    ((q0) b1Var).setCurrentState$animation_core_release(getTargetState());
                }
                setTargetState$animation_core_release(obj);
                if (!isRunning()) {
                    setUpdateChildrenNeeded$animation_core_release(true);
                }
                SnapshotStateList snapshotStateList = this.f4339h;
                int size = snapshotStateList.size();
                for (int i12 = 0; i12 < size; i12++) {
                    ((d) snapshotStateList.get(i12)).resetAnimation$animation_core_release();
                }
            }
            if (androidx.compose.runtime.m.isTraceInProgress()) {
                androidx.compose.runtime.m.traceEventEnd();
            }
        }
        t2 t2VarEndRestartGroup = kVarStartRestartGroup.endRestartGroup();
        if (t2VarEndRestartGroup != null) {
            t2VarEndRestartGroup.updateScope(new Function2<androidx.compose.runtime.k, Integer, Unit>() { // from class: androidx.compose.animation.core.Transition$updateTarget$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.k kVar2, Integer num) {
                    invoke(kVar2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.k kVar2, int i13) {
                    this.$tmp0_rcvr.updateTarget$animation_core_release(obj, kVar2, h2.updateChangedFlags(i10 | 1));
                }
            });
        }
    }

    public final void removeAnimation$animation_core_release(@NotNull androidx.compose.animation.core.Transition.a aVar) {
        d animation;
        a.C0034a data$animation_core_release = aVar.getData$animation_core_release();
        if (data$animation_core_release == null || (animation = data$animation_core_release.getAnimation()) == null) {
            return;
        }
        removeAnimation$animation_core_release((androidx.compose.animation.core.Transition.d) animation);
    }

    public /* synthetic */ Transition(b1 b1Var, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(b1Var, (i10 & 2) != 0 ? null : str);
    }

    public Transition(Object obj, String str) {
        this(new q0(obj), str);
    }

    public /* synthetic */ Transition(q0 q0Var, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(q0Var, (i10 & 2) != 0 ? null : str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Transition(@NotNull q0 q0Var, String str) {
        this((b1) q0Var, str);
        Intrinsics.checkNotNull(q0Var, "null cannot be cast to non-null type androidx.compose.animation.core.TransitionState<S of androidx.compose.animation.core.Transition>");
    }
}
