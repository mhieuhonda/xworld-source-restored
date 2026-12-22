package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import u1.b;

/* JADX INFO: loaded from: classes3.dex */
public class c0 extends Lifecycle {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f14154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public u1.a f14155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Lifecycle.State f14156d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final WeakReference f14157e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f14158f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f14159g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f14160h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList f14161i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final MutableStateFlow f14162j;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final c0 createUnsafe(@NotNull a0 owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            return new c0(owner, false, null);
        }

        @NotNull
        public final Lifecycle.State min$lifecycle_runtime_release(@NotNull Lifecycle.State state1, Lifecycle.State state) {
            Intrinsics.checkNotNullParameter(state1, "state1");
            return (state == null || state.compareTo(state1) >= 0) ? state1 : state;
        }

        public a() {
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Lifecycle.State f14163a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public w f14164b;

        public b(z zVar, @NotNull Lifecycle.State initialState) {
            Intrinsics.checkNotNullParameter(initialState, "initialState");
            Intrinsics.checkNotNull(zVar);
            this.f14164b = f0.lifecycleEventObserver(zVar);
            this.f14163a = initialState;
        }

        public final void dispatchEvent(a0 a0Var, @NotNull Lifecycle.Event event) {
            Intrinsics.checkNotNullParameter(event, "event");
            Lifecycle.State targetState = event.getTargetState();
            this.f14163a = c0.Companion.min$lifecycle_runtime_release(this.f14163a, targetState);
            w wVar = this.f14164b;
            Intrinsics.checkNotNull(a0Var);
            wVar.onStateChanged(a0Var, event);
            this.f14163a = targetState;
        }

        @NotNull
        public final w getLifecycleObserver() {
            return this.f14164b;
        }

        @NotNull
        public final Lifecycle.State getState() {
            return this.f14163a;
        }

        public final void setLifecycleObserver(@NotNull w wVar) {
            Intrinsics.checkNotNullParameter(wVar, "<set-?>");
            this.f14164b = wVar;
        }

        public final void setState(@NotNull Lifecycle.State state) {
            Intrinsics.checkNotNullParameter(state, "<set-?>");
            this.f14163a = state;
        }
    }

    public /* synthetic */ c0(a0 a0Var, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(a0Var, z10);
    }

    @NotNull
    public static final c0 createUnsafe(@NotNull a0 a0Var) {
        return Companion.createUnsafe(a0Var);
    }

    @Override // androidx.lifecycle.Lifecycle
    public void addObserver(@NotNull z observer) {
        a0 a0Var;
        Intrinsics.checkNotNullParameter(observer, "observer");
        e("addObserver");
        Lifecycle.State state = this.f14156d;
        Lifecycle.State state2 = Lifecycle.State.DESTROYED;
        if (state != state2) {
            state2 = Lifecycle.State.INITIALIZED;
        }
        b bVar = new b(observer, state2);
        if (((b) this.f14155c.putIfAbsent(observer, bVar)) == null && (a0Var = (a0) this.f14157e.get()) != null) {
            boolean z10 = this.f14158f != 0 || this.f14159g;
            Lifecycle.State stateD = d(observer);
            this.f14158f++;
            while (bVar.getState().compareTo(stateD) < 0 && this.f14155c.contains(observer)) {
                j(bVar.getState());
                Lifecycle.Event eventUpFrom = Lifecycle.Event.INSTANCE.upFrom(bVar.getState());
                if (eventUpFrom == null) {
                    throw new IllegalStateException("no event up from " + bVar.getState());
                }
                bVar.dispatchEvent(a0Var, eventUpFrom);
                i();
                stateD = d(observer);
            }
            if (!z10) {
                k();
            }
            this.f14158f--;
        }
    }

    public final void c(a0 a0Var) {
        Iterator<Map.Entry<Object, Object>> itDescendingIterator = this.f14155c.descendingIterator();
        Intrinsics.checkNotNullExpressionValue(itDescendingIterator, "descendingIterator(...)");
        while (itDescendingIterator.hasNext() && !this.f14160h) {
            Map.Entry<Object, Object> next = itDescendingIterator.next();
            Intrinsics.checkNotNull(next);
            z zVar = (z) next.getKey();
            b bVar = (b) next.getValue();
            while (bVar.getState().compareTo(this.f14156d) > 0 && !this.f14160h && this.f14155c.contains(zVar)) {
                Lifecycle.Event eventDownFrom = Lifecycle.Event.INSTANCE.downFrom(bVar.getState());
                if (eventDownFrom == null) {
                    throw new IllegalStateException("no event down from " + bVar.getState());
                }
                j(eventDownFrom.getTargetState());
                bVar.dispatchEvent(a0Var, eventDownFrom);
                i();
            }
        }
    }

    public final Lifecycle.State d(z zVar) {
        b bVar;
        Map.Entry<Object, Object> entryCeil = this.f14155c.ceil(zVar);
        Lifecycle.State state = null;
        Lifecycle.State state2 = (entryCeil == null || (bVar = (b) entryCeil.getValue()) == null) ? null : bVar.getState();
        if (!this.f14161i.isEmpty()) {
            state = (Lifecycle.State) this.f14161i.get(r0.size() - 1);
        }
        a aVar = Companion;
        return aVar.min$lifecycle_runtime_release(aVar.min$lifecycle_runtime_release(this.f14156d, state2), state);
    }

    public final void e(String str) {
        if (!this.f14154b || e0.isMainThread()) {
            return;
        }
        throw new IllegalStateException(("Method " + str + " must be called on the main thread").toString());
    }

    public final void f(a0 a0Var) {
        b.d dVarIteratorWithAdditions = this.f14155c.iteratorWithAdditions();
        Intrinsics.checkNotNullExpressionValue(dVarIteratorWithAdditions, "iteratorWithAdditions(...)");
        while (dVarIteratorWithAdditions.hasNext() && !this.f14160h) {
            Map.Entry entry = (Map.Entry) dVarIteratorWithAdditions.next();
            z zVar = (z) entry.getKey();
            b bVar = (b) entry.getValue();
            while (bVar.getState().compareTo(this.f14156d) < 0 && !this.f14160h && this.f14155c.contains(zVar)) {
                j(bVar.getState());
                Lifecycle.Event eventUpFrom = Lifecycle.Event.INSTANCE.upFrom(bVar.getState());
                if (eventUpFrom == null) {
                    throw new IllegalStateException("no event up from " + bVar.getState());
                }
                bVar.dispatchEvent(a0Var, eventUpFrom);
                i();
            }
        }
    }

    public final boolean g() {
        if (this.f14155c.size() == 0) {
            return true;
        }
        Map.Entry<Object, Object> entryEldest = this.f14155c.eldest();
        Intrinsics.checkNotNull(entryEldest);
        Lifecycle.State state = ((b) entryEldest.getValue()).getState();
        Map.Entry<Object, Object> entryNewest = this.f14155c.newest();
        Intrinsics.checkNotNull(entryNewest);
        Lifecycle.State state2 = ((b) entryNewest.getValue()).getState();
        return state == state2 && this.f14156d == state2;
    }

    @Override // androidx.lifecycle.Lifecycle
    @NotNull
    public Lifecycle.State getCurrentState() {
        return this.f14156d;
    }

    @Override // androidx.lifecycle.Lifecycle
    @NotNull
    public StateFlow<Lifecycle.State> getCurrentStateFlow() {
        return FlowKt.asStateFlow(this.f14162j);
    }

    public int getObserverCount() {
        e("getObserverCount");
        return this.f14155c.size();
    }

    public final void h(Lifecycle.State state) {
        if (this.f14156d == state) {
            return;
        }
        d0.checkLifecycleStateTransition((a0) this.f14157e.get(), this.f14156d, state);
        this.f14156d = state;
        if (this.f14159g || this.f14158f != 0) {
            this.f14160h = true;
            return;
        }
        this.f14159g = true;
        k();
        this.f14159g = false;
        if (this.f14156d == Lifecycle.State.DESTROYED) {
            this.f14155c = new u1.a();
        }
    }

    public void handleLifecycleEvent(@NotNull Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        e("handleLifecycleEvent");
        h(event.getTargetState());
    }

    public final void i() {
        this.f14161i.remove(r0.size() - 1);
    }

    public final void j(Lifecycle.State state) {
        this.f14161i.add(state);
    }

    public final void k() {
        a0 a0Var = (a0) this.f14157e.get();
        if (a0Var == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (!g()) {
            this.f14160h = false;
            Lifecycle.State state = this.f14156d;
            Map.Entry<Object, Object> entryEldest = this.f14155c.eldest();
            Intrinsics.checkNotNull(entryEldest);
            if (state.compareTo(((b) entryEldest.getValue()).getState()) < 0) {
                c(a0Var);
            }
            Map.Entry<Object, Object> entryNewest = this.f14155c.newest();
            if (!this.f14160h && entryNewest != null && this.f14156d.compareTo(((b) entryNewest.getValue()).getState()) > 0) {
                f(a0Var);
            }
        }
        this.f14160h = false;
        this.f14162j.setValue(getCurrentState());
    }

    public void markState(@NotNull Lifecycle.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        e("markState");
        setCurrentState(state);
    }

    @Override // androidx.lifecycle.Lifecycle
    public void removeObserver(@NotNull z observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        e("removeObserver");
        this.f14155c.remove(observer);
    }

    public void setCurrentState(@NotNull Lifecycle.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        e("setCurrentState");
        h(state);
    }

    public c0(a0 a0Var, boolean z10) {
        this.f14154b = z10;
        this.f14155c = new u1.a();
        Lifecycle.State state = Lifecycle.State.INITIALIZED;
        this.f14156d = state;
        this.f14161i = new ArrayList();
        this.f14157e = new WeakReference(a0Var);
        this.f14162j = StateFlowKt.MutableStateFlow(state);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c0(@NotNull a0 provider) {
        this(provider, true);
        Intrinsics.checkNotNullParameter(provider, "provider");
    }
}
