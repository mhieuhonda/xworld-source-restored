package androidx.compose.ui;

import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.ObserverNodeOwnerScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface m {

    @NotNull
    public static final a Companion = a.f9418a;

    public static final class a implements m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f9418a = new a();

        @Override // androidx.compose.ui.m
        public boolean all(@NotNull Function1<? super b, Boolean> function1) {
            return true;
        }

        @Override // androidx.compose.ui.m
        public boolean any(@NotNull Function1<? super b, Boolean> function1) {
            return false;
        }

        @Override // androidx.compose.ui.m
        public <R> R foldIn(R r10, @NotNull Function2<? super R, ? super b, ? extends R> function2) {
            return r10;
        }

        @Override // androidx.compose.ui.m
        public <R> R foldOut(R r10, @NotNull Function2<? super b, ? super R, ? extends R> function2) {
            return r10;
        }

        @Override // androidx.compose.ui.m
        @NotNull
        public m then(@NotNull m mVar) {
            return mVar;
        }

        @NotNull
        public String toString() {
            return "Modifier";
        }
    }

    public interface b extends m {
        @Override // androidx.compose.ui.m
        boolean all(@NotNull Function1<? super b, Boolean> function1);

        @Override // androidx.compose.ui.m
        boolean any(@NotNull Function1<? super b, Boolean> function1);

        @Override // androidx.compose.ui.m
        <R> R foldIn(R r10, @NotNull Function2<? super R, ? super b, ? extends R> function2);

        @Override // androidx.compose.ui.m
        <R> R foldOut(R r10, @NotNull Function2<? super b, ? super R, ? extends R> function2);

        @Override // androidx.compose.ui.m
        @NotNull
        /* bridge */ /* synthetic */ m then(@NotNull m mVar);
    }

    public static abstract class c implements androidx.compose.ui.node.g {
        public static final int $stable = 8;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public CoroutineScope f9420b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f9421c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public c f9423e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public c f9424f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public ObserverNodeOwnerScope f9425g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public NodeCoordinator f9426h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f9427i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f9428j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f9429k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f9430l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f9431m;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public c f9419a = this;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f9422d = -1;

        public static /* synthetic */ void getNode$annotations() {
        }

        public static /* synthetic */ void getShouldAutoInvalidate$annotations() {
        }

        public final int getAggregateChildKindSet$ui_release() {
            return this.f9422d;
        }

        public final c getChild$ui_release() {
            return this.f9424f;
        }

        public final NodeCoordinator getCoordinator$ui_release() {
            return this.f9426h;
        }

        @NotNull
        public final CoroutineScope getCoroutineScope() {
            CoroutineScope coroutineScope = this.f9420b;
            if (coroutineScope != null) {
                return coroutineScope;
            }
            CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(androidx.compose.ui.node.h.requireOwner(this).getCoroutineContext().plus(JobKt.Job((Job) androidx.compose.ui.node.h.requireOwner(this).getCoroutineContext().get(Job.INSTANCE))));
            this.f9420b = CoroutineScope;
            return CoroutineScope;
        }

        public final boolean getInsertedNodeAwaitingAttachForInvalidation$ui_release() {
            return this.f9427i;
        }

        public final int getKindSet$ui_release() {
            return this.f9421c;
        }

        @Override // androidx.compose.ui.node.g
        @NotNull
        public final c getNode() {
            return this.f9419a;
        }

        public final ObserverNodeOwnerScope getOwnerScope$ui_release() {
            return this.f9425g;
        }

        public final c getParent$ui_release() {
            return this.f9423e;
        }

        public boolean getShouldAutoInvalidate() {
            return true;
        }

        public final boolean getUpdatedNodeAwaitingAttachForInvalidation$ui_release() {
            return this.f9428j;
        }

        public final boolean isAttached() {
            return this.f9431m;
        }

        /* JADX INFO: renamed from: isKind-H91voCI$ui_release, reason: not valid java name */
        public final boolean m3046isKindH91voCI$ui_release(int i10) {
            return (i10 & getKindSet$ui_release()) != 0;
        }

        public void markAsAttached$ui_release() {
            if (this.f9431m) {
                throw new IllegalStateException("node attached multiple times");
            }
            if (this.f9426h == null) {
                throw new IllegalStateException("attach invoked on a node without a coordinator");
            }
            this.f9431m = true;
            this.f9429k = true;
        }

        public void markAsDetached$ui_release() {
            if (!this.f9431m) {
                throw new IllegalStateException("Cannot detach a node that is not attached");
            }
            if (this.f9429k) {
                throw new IllegalStateException("Must run runAttachLifecycle() before markAsDetached()");
            }
            if (this.f9430l) {
                throw new IllegalStateException("Must run runDetachLifecycle() before markAsDetached()");
            }
            this.f9431m = false;
            CoroutineScope coroutineScope = this.f9420b;
            if (coroutineScope != null) {
                CoroutineScopeKt.cancel(coroutineScope, new ModifierNodeDetachedCancellationException());
                this.f9420b = null;
            }
        }

        public void onAttach() {
        }

        public void onDetach() {
        }

        public void onReset() {
        }

        public void reset$ui_release() {
            if (!this.f9431m) {
                throw new IllegalStateException("reset() called on an unattached node");
            }
            onReset();
        }

        public void runAttachLifecycle$ui_release() {
            if (!this.f9431m) {
                throw new IllegalStateException("Must run markAsAttached() prior to runAttachLifecycle");
            }
            if (!this.f9429k) {
                throw new IllegalStateException("Must run runAttachLifecycle() only once after markAsAttached()");
            }
            this.f9429k = false;
            onAttach();
            this.f9430l = true;
        }

        public void runDetachLifecycle$ui_release() {
            if (!this.f9431m) {
                throw new IllegalStateException("node detached multiple times");
            }
            if (this.f9426h == null) {
                throw new IllegalStateException("detach invoked on a node without a coordinator");
            }
            if (!this.f9430l) {
                throw new IllegalStateException("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()");
            }
            this.f9430l = false;
            onDetach();
        }

        public final void setAggregateChildKindSet$ui_release(int i10) {
            this.f9422d = i10;
        }

        public final void setAsDelegateTo$ui_release(@NotNull c cVar) {
            this.f9419a = cVar;
        }

        public final void setChild$ui_release(c cVar) {
            this.f9424f = cVar;
        }

        public final void setInsertedNodeAwaitingAttachForInvalidation$ui_release(boolean z10) {
            this.f9427i = z10;
        }

        public final void setKindSet$ui_release(int i10) {
            this.f9421c = i10;
        }

        public final void setOwnerScope$ui_release(ObserverNodeOwnerScope observerNodeOwnerScope) {
            this.f9425g = observerNodeOwnerScope;
        }

        public final void setParent$ui_release(c cVar) {
            this.f9423e = cVar;
        }

        public final void setUpdatedNodeAwaitingAttachForInvalidation$ui_release(boolean z10) {
            this.f9428j = z10;
        }

        public final void sideEffect(@NotNull Function0<Unit> function0) {
            androidx.compose.ui.node.h.requireOwner(this).registerOnEndApplyChangesListener(function0);
        }

        public void updateCoordinator$ui_release(NodeCoordinator nodeCoordinator) {
            this.f9426h = nodeCoordinator;
        }
    }

    boolean all(@NotNull Function1<? super b, Boolean> function1);

    boolean any(@NotNull Function1<? super b, Boolean> function1);

    <R> R foldIn(R r10, @NotNull Function2<? super R, ? super b, ? extends R> function2);

    <R> R foldOut(R r10, @NotNull Function2<? super b, ? super R, ? extends R> function2);

    @NotNull
    m then(@NotNull m mVar);
}
