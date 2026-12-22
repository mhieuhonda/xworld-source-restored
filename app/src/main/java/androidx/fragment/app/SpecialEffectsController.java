package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.R$id;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class SpecialEffectsController {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f13944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f13945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f13946c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f13947d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f13948e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f13949f;

    public static class Operation {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public State f13950a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public LifecycleImpact f13951b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Fragment f13952c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List f13953d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f13954e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f13955f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f13956g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f13957h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f13958i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final List f13959j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final List f13960k;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/fragment/app/SpecialEffectsController$Operation$LifecycleImpact;", "", "(Ljava/lang/String;I)V", nd.e.LEVEL_NAME_NONE, "ADDING", "REMOVING", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public enum LifecycleImpact {
            NONE,
            ADDING,
            REMOVING
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0080\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Landroidx/fragment/app/SpecialEffectsController$Operation$State;", "", "<init>", "(Ljava/lang/String;I)V", "Landroid/view/View;", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/ViewGroup;", "container", "", "applyState", "(Landroid/view/View;Landroid/view/ViewGroup;)V", "Companion", "a", "REMOVED", "VISIBLE", "GONE", "INVISIBLE", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public enum State {
            REMOVED,
            VISIBLE,
            GONE,
            INVISIBLE;


            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            @NotNull
            public static final Companion INSTANCE = new Companion(null);

            /* JADX INFO: renamed from: androidx.fragment.app.SpecialEffectsController$Operation$State$a, reason: from kotlin metadata */
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                @NotNull
                public final State asOperationState(@NotNull View view) {
                    Intrinsics.checkNotNullParameter(view, "<this>");
                    return (view.getAlpha() == 0.0f && view.getVisibility() == 0) ? State.INVISIBLE : from(view.getVisibility());
                }

                @NotNull
                public final State from(int i10) {
                    if (i10 == 0) {
                        return State.VISIBLE;
                    }
                    if (i10 == 4) {
                        return State.INVISIBLE;
                    }
                    if (i10 == 8) {
                        return State.GONE;
                    }
                    throw new IllegalArgumentException("Unknown visibility " + i10);
                }

                public Companion() {
                }
            }

            public /* synthetic */ class b {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[State.values().length];
                    try {
                        iArr[State.REMOVED.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[State.VISIBLE.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[State.GONE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[State.INVISIBLE.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @NotNull
            public static final State from(int i10) {
                return INSTANCE.from(i10);
            }

            public final void applyState(@NotNull View view, @NotNull ViewGroup container) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(container, "container");
                FragmentManager.isLoggingEnabled(2);
                int i10 = b.$EnumSwitchMapping$0[ordinal()];
                if (i10 == 1) {
                    ViewParent parent = view.getParent();
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup != null) {
                        if (FragmentManager.isLoggingEnabled(2)) {
                            view.toString();
                            viewGroup.toString();
                        }
                        viewGroup.removeView(view);
                        return;
                    }
                    return;
                }
                if (i10 == 2) {
                    if (FragmentManager.isLoggingEnabled(2)) {
                        Objects.toString(view);
                    }
                    ViewParent parent2 = view.getParent();
                    if ((parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null) == null) {
                        if (FragmentManager.isLoggingEnabled(2)) {
                            view.toString();
                            Objects.toString(container);
                        }
                        container.addView(view);
                    }
                    view.setVisibility(0);
                    return;
                }
                if (i10 == 3) {
                    if (FragmentManager.isLoggingEnabled(2)) {
                        Objects.toString(view);
                    }
                    view.setVisibility(8);
                } else {
                    if (i10 != 4) {
                        return;
                    }
                    if (FragmentManager.isLoggingEnabled(2)) {
                        Objects.toString(view);
                    }
                    view.setVisibility(4);
                }
            }
        }

        public /* synthetic */ class a {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[LifecycleImpact.values().length];
                try {
                    iArr[LifecycleImpact.ADDING.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[LifecycleImpact.REMOVING.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[LifecycleImpact.NONE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public Operation(@NotNull State finalState, @NotNull LifecycleImpact lifecycleImpact, @NotNull Fragment fragment) {
            Intrinsics.checkNotNullParameter(finalState, "finalState");
            Intrinsics.checkNotNullParameter(lifecycleImpact, "lifecycleImpact");
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            this.f13950a = finalState;
            this.f13951b = lifecycleImpact;
            this.f13952c = fragment;
            this.f13953d = new ArrayList();
            this.f13958i = true;
            ArrayList arrayList = new ArrayList();
            this.f13959j = arrayList;
            this.f13960k = arrayList;
        }

        public final void addCompletionListener(@NotNull Runnable listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.f13953d.add(listener);
        }

        public final void addEffect(@NotNull b effect) {
            Intrinsics.checkNotNullParameter(effect, "effect");
            this.f13959j.add(effect);
        }

        public final void cancel(@NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            this.f13957h = false;
            if (this.f13954e) {
                return;
            }
            this.f13954e = true;
            if (this.f13959j.isEmpty()) {
                complete$fragment_release();
                return;
            }
            Iterator it = kotlin.collections.p0.toList(this.f13960k).iterator();
            while (it.hasNext()) {
                ((b) it.next()).cancel(container);
            }
        }

        public void complete$fragment_release() {
            this.f13957h = false;
            if (this.f13955f) {
                return;
            }
            if (FragmentManager.isLoggingEnabled(2)) {
                toString();
            }
            this.f13955f = true;
            Iterator it = this.f13953d.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }

        public final void completeEffect(@NotNull b effect) {
            Intrinsics.checkNotNullParameter(effect, "effect");
            if (this.f13959j.remove(effect) && this.f13959j.isEmpty()) {
                complete$fragment_release();
            }
        }

        @NotNull
        public final List<b> getEffects$fragment_release() {
            return this.f13960k;
        }

        @NotNull
        public final State getFinalState() {
            return this.f13950a;
        }

        @NotNull
        public final Fragment getFragment() {
            return this.f13952c;
        }

        @NotNull
        public final LifecycleImpact getLifecycleImpact() {
            return this.f13951b;
        }

        public final boolean isAwaitingContainerChanges() {
            return this.f13958i;
        }

        public final boolean isCanceled() {
            return this.f13954e;
        }

        public final boolean isComplete() {
            return this.f13955f;
        }

        public final boolean isSeeking() {
            return this.f13956g;
        }

        public final boolean isStarted() {
            return this.f13957h;
        }

        public final void mergeWith(@NotNull State finalState, @NotNull LifecycleImpact lifecycleImpact) {
            Intrinsics.checkNotNullParameter(finalState, "finalState");
            Intrinsics.checkNotNullParameter(lifecycleImpact, "lifecycleImpact");
            int i10 = a.$EnumSwitchMapping$0[lifecycleImpact.ordinal()];
            if (i10 == 1) {
                if (this.f13950a == State.REMOVED) {
                    if (FragmentManager.isLoggingEnabled(2)) {
                        Objects.toString(this.f13952c);
                        Objects.toString(this.f13951b);
                    }
                    this.f13950a = State.VISIBLE;
                    this.f13951b = LifecycleImpact.ADDING;
                    this.f13958i = true;
                    return;
                }
                return;
            }
            if (i10 == 2) {
                if (FragmentManager.isLoggingEnabled(2)) {
                    Objects.toString(this.f13952c);
                    Objects.toString(this.f13950a);
                    Objects.toString(this.f13951b);
                }
                this.f13950a = State.REMOVED;
                this.f13951b = LifecycleImpact.REMOVING;
                this.f13958i = true;
                return;
            }
            if (i10 == 3 && this.f13950a != State.REMOVED) {
                if (FragmentManager.isLoggingEnabled(2)) {
                    Objects.toString(this.f13952c);
                    Objects.toString(this.f13950a);
                    Objects.toString(finalState);
                }
                this.f13950a = finalState;
            }
        }

        public void onStart() {
            this.f13957h = true;
        }

        public final void setAwaitingContainerChanges(boolean z10) {
            this.f13958i = z10;
        }

        public final void setFinalState(@NotNull State state) {
            Intrinsics.checkNotNullParameter(state, "<set-?>");
            this.f13950a = state;
        }

        public final void setLifecycleImpact(@NotNull LifecycleImpact lifecycleImpact) {
            Intrinsics.checkNotNullParameter(lifecycleImpact, "<set-?>");
            this.f13951b = lifecycleImpact;
        }

        public final void setSeeking$fragment_release(boolean z10) {
            this.f13956g = z10;
        }

        @NotNull
        public String toString() {
            return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {finalState = " + this.f13950a + " lifecycleImpact = " + this.f13951b + " fragment = " + this.f13952c + kotlinx.serialization.json.internal.b.END_OBJ;
        }
    }

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SpecialEffectsController getOrCreateController(@NotNull ViewGroup container, @NotNull FragmentManager fragmentManager) {
            Intrinsics.checkNotNullParameter(container, "container");
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            w0 w0VarW0 = fragmentManager.w0();
            Intrinsics.checkNotNullExpressionValue(w0VarW0, "fragmentManager.specialEffectsControllerFactory");
            return getOrCreateController(container, w0VarW0);
        }

        public a() {
        }

        @NotNull
        public final SpecialEffectsController getOrCreateController(@NotNull ViewGroup container, @NotNull w0 factory) {
            Intrinsics.checkNotNullParameter(container, "container");
            Intrinsics.checkNotNullParameter(factory, "factory");
            Object tag = container.getTag(R$id.special_effects_controller_view_tag);
            if (tag instanceof SpecialEffectsController) {
                return (SpecialEffectsController) tag;
            }
            SpecialEffectsController specialEffectsControllerCreateController = factory.createController(container);
            Intrinsics.checkNotNullExpressionValue(specialEffectsControllerCreateController, "factory.createController(container)");
            container.setTag(R$id.special_effects_controller_view_tag, specialEffectsControllerCreateController);
            return specialEffectsControllerCreateController;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f13961a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f13962b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f13963c;

        public final void cancel(@NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            if (!this.f13963c) {
                onCancel(container);
            }
            this.f13963c = true;
        }

        public boolean isSeekingSupported() {
            return this.f13961a;
        }

        public void onCancel(@NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
        }

        public void onCommit(@NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
        }

        public void onProgress(@NotNull androidx.activity.c backEvent, @NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(backEvent, "backEvent");
            Intrinsics.checkNotNullParameter(container, "container");
        }

        public void onStart(@NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
        }

        public final void performStart(@NotNull ViewGroup container) {
            Intrinsics.checkNotNullParameter(container, "container");
            if (!this.f13962b) {
                onStart(container);
            }
            this.f13962b = true;
        }
    }

    public static final class c extends Operation {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final l0 f13964l;

        /* JADX WARN: Illegal instructions before constructor call */
        public c(@NotNull Operation.State finalState, @NotNull Operation.LifecycleImpact lifecycleImpact, @NotNull l0 fragmentStateManager) {
            Intrinsics.checkNotNullParameter(finalState, "finalState");
            Intrinsics.checkNotNullParameter(lifecycleImpact, "lifecycleImpact");
            Intrinsics.checkNotNullParameter(fragmentStateManager, "fragmentStateManager");
            Fragment fragmentK = fragmentStateManager.k();
            Intrinsics.checkNotNullExpressionValue(fragmentK, "fragmentStateManager.fragment");
            super(finalState, lifecycleImpact, fragmentK);
            this.f13964l = fragmentStateManager;
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Operation
        public void complete$fragment_release() {
            super.complete$fragment_release();
            getFragment().mTransitioning = false;
            this.f13964l.m();
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Operation
        public void onStart() {
            if (isStarted()) {
                return;
            }
            super.onStart();
            if (getLifecycleImpact() != Operation.LifecycleImpact.ADDING) {
                if (getLifecycleImpact() == Operation.LifecycleImpact.REMOVING) {
                    Fragment fragmentK = this.f13964l.k();
                    Intrinsics.checkNotNullExpressionValue(fragmentK, "fragmentStateManager.fragment");
                    View viewRequireView = fragmentK.requireView();
                    Intrinsics.checkNotNullExpressionValue(viewRequireView, "fragment.requireView()");
                    if (FragmentManager.isLoggingEnabled(2)) {
                        Objects.toString(viewRequireView.findFocus());
                        viewRequireView.toString();
                        fragmentK.toString();
                    }
                    viewRequireView.clearFocus();
                    return;
                }
                return;
            }
            Fragment fragmentK2 = this.f13964l.k();
            Intrinsics.checkNotNullExpressionValue(fragmentK2, "fragmentStateManager.fragment");
            View viewFindFocus = fragmentK2.mView.findFocus();
            if (viewFindFocus != null) {
                fragmentK2.setFocusedView(viewFindFocus);
                if (FragmentManager.isLoggingEnabled(2)) {
                    viewFindFocus.toString();
                    fragmentK2.toString();
                }
            }
            View viewRequireView2 = getFragment().requireView();
            Intrinsics.checkNotNullExpressionValue(viewRequireView2, "this.fragment.requireView()");
            if (viewRequireView2.getParent() == null) {
                if (FragmentManager.isLoggingEnabled(2)) {
                    fragmentK2.toString();
                    viewRequireView2.toString();
                }
                this.f13964l.b();
                viewRequireView2.setAlpha(0.0f);
            }
            if (viewRequireView2.getAlpha() == 0.0f && viewRequireView2.getVisibility() == 0) {
                if (FragmentManager.isLoggingEnabled(2)) {
                    viewRequireView2.toString();
                }
                viewRequireView2.setVisibility(4);
            }
            viewRequireView2.setAlpha(fragmentK2.getPostOnViewCreatedAlpha());
            if (FragmentManager.isLoggingEnabled(2)) {
                fragmentK2.getPostOnViewCreatedAlpha();
            }
        }
    }

    public /* synthetic */ class d {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Operation.LifecycleImpact.values().length];
            try {
                iArr[Operation.LifecycleImpact.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public SpecialEffectsController(@NotNull ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.f13944a = container;
        this.f13945b = new ArrayList();
        this.f13946c = new ArrayList();
    }

    public static final void d(SpecialEffectsController this$0, c operation) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(operation, "$operation");
        if (this$0.f13945b.contains(operation)) {
            Operation.State finalState = operation.getFinalState();
            View view = operation.getFragment().mView;
            Intrinsics.checkNotNullExpressionValue(view, "operation.fragment.mView");
            finalState.applyState(view, this$0.f13944a);
        }
    }

    public static final void e(SpecialEffectsController this$0, c operation) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(operation, "$operation");
        this$0.f13945b.remove(operation);
        this$0.f13946c.remove(operation);
    }

    @NotNull
    public static final SpecialEffectsController getOrCreateController(@NotNull ViewGroup viewGroup, @NotNull FragmentManager fragmentManager) {
        return Companion.getOrCreateController(viewGroup, fragmentManager);
    }

    public final void applyContainerChangesToOperation$fragment_release(@NotNull Operation operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (operation.isAwaitingContainerChanges()) {
            Operation.State finalState = operation.getFinalState();
            View viewRequireView = operation.getFragment().requireView();
            Intrinsics.checkNotNullExpressionValue(viewRequireView, "operation.fragment.requireView()");
            finalState.applyState(viewRequireView, this.f13944a);
            operation.setAwaitingContainerChanges(false);
        }
    }

    public final void c(Operation.State state, Operation.LifecycleImpact lifecycleImpact, l0 l0Var) {
        synchronized (this.f13945b) {
            try {
                Fragment fragmentK = l0Var.k();
                Intrinsics.checkNotNullExpressionValue(fragmentK, "fragmentStateManager.fragment");
                Operation operationF = f(fragmentK);
                if (operationF == null) {
                    if (l0Var.k().mTransitioning || l0Var.k().mRemoving) {
                        Fragment fragmentK2 = l0Var.k();
                        Intrinsics.checkNotNullExpressionValue(fragmentK2, "fragmentStateManager.fragment");
                        operationF = g(fragmentK2);
                    } else {
                        operationF = null;
                    }
                }
                if (operationF != null) {
                    operationF.mergeWith(state, lifecycleImpact);
                    return;
                }
                final c cVar = new c(state, lifecycleImpact, l0Var);
                this.f13945b.add(cVar);
                cVar.addCompletionListener(new Runnable() { // from class: androidx.fragment.app.u0
                    @Override // java.lang.Runnable
                    public final void run() {
                        SpecialEffectsController.d(this.f14105a, cVar);
                    }
                });
                cVar.addCompletionListener(new Runnable() { // from class: androidx.fragment.app.v0
                    @Override // java.lang.Runnable
                    public final void run() {
                        SpecialEffectsController.e(this.f14110a, cVar);
                    }
                });
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public abstract void collectEffects(@NotNull List<Operation> list, boolean z10);

    public void commitEffects$fragment_release(@NotNull List<Operation> operations) {
        Intrinsics.checkNotNullParameter(operations, "operations");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = operations.iterator();
        while (it.hasNext()) {
            kotlin.collections.k0.addAll(arrayList, ((Operation) it.next()).getEffects$fragment_release());
        }
        List list = kotlin.collections.p0.toList(kotlin.collections.p0.toSet(arrayList));
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((b) list.get(i10)).onCommit(this.f13944a);
        }
        int size2 = operations.size();
        for (int i11 = 0; i11 < size2; i11++) {
            applyContainerChangesToOperation$fragment_release(operations.get(i11));
        }
        List list2 = kotlin.collections.p0.toList(operations);
        int size3 = list2.size();
        for (int i12 = 0; i12 < size3; i12++) {
            Operation operation = (Operation) list2.get(i12);
            if (operation.getEffects$fragment_release().isEmpty()) {
                operation.complete$fragment_release();
            }
        }
    }

    public final void completeBack() {
        FragmentManager.isLoggingEnabled(3);
        j(this.f13946c);
        commitEffects$fragment_release(this.f13946c);
    }

    public final void enqueueAdd(@NotNull Operation.State finalState, @NotNull l0 fragmentStateManager) {
        Intrinsics.checkNotNullParameter(finalState, "finalState");
        Intrinsics.checkNotNullParameter(fragmentStateManager, "fragmentStateManager");
        if (FragmentManager.isLoggingEnabled(2)) {
            Objects.toString(fragmentStateManager.k());
        }
        c(finalState, Operation.LifecycleImpact.ADDING, fragmentStateManager);
    }

    public final void enqueueHide(@NotNull l0 fragmentStateManager) {
        Intrinsics.checkNotNullParameter(fragmentStateManager, "fragmentStateManager");
        if (FragmentManager.isLoggingEnabled(2)) {
            Objects.toString(fragmentStateManager.k());
        }
        c(Operation.State.GONE, Operation.LifecycleImpact.NONE, fragmentStateManager);
    }

    public final void enqueueRemove(@NotNull l0 fragmentStateManager) {
        Intrinsics.checkNotNullParameter(fragmentStateManager, "fragmentStateManager");
        if (FragmentManager.isLoggingEnabled(2)) {
            Objects.toString(fragmentStateManager.k());
        }
        c(Operation.State.REMOVED, Operation.LifecycleImpact.REMOVING, fragmentStateManager);
    }

    public final void enqueueShow(@NotNull l0 fragmentStateManager) {
        Intrinsics.checkNotNullParameter(fragmentStateManager, "fragmentStateManager");
        if (FragmentManager.isLoggingEnabled(2)) {
            Objects.toString(fragmentStateManager.k());
        }
        c(Operation.State.VISIBLE, Operation.LifecycleImpact.NONE, fragmentStateManager);
    }

    public final void executePendingOperations() {
        boolean z10;
        if (this.f13949f) {
            return;
        }
        if (!this.f13944a.isAttachedToWindow()) {
            forceCompleteAllOperations();
            this.f13948e = false;
            return;
        }
        synchronized (this.f13945b) {
            try {
                List<Operation> mutableList = kotlin.collections.p0.toMutableList((Collection) this.f13946c);
                this.f13946c.clear();
                Iterator it = mutableList.iterator();
                while (true) {
                    z10 = true;
                    if (!it.hasNext()) {
                        break;
                    }
                    Operation operation = (Operation) it.next();
                    if (this.f13945b.isEmpty() || !operation.getFragment().mTransitioning) {
                        z10 = false;
                    }
                    operation.setSeeking$fragment_release(z10);
                }
                for (Operation operation2 : mutableList) {
                    if (this.f13947d) {
                        if (FragmentManager.isLoggingEnabled(2)) {
                            Objects.toString(operation2);
                        }
                        operation2.complete$fragment_release();
                    } else {
                        if (FragmentManager.isLoggingEnabled(2)) {
                            Objects.toString(operation2);
                        }
                        operation2.cancel(this.f13944a);
                    }
                    this.f13947d = false;
                    if (!operation2.isComplete()) {
                        this.f13946c.add(operation2);
                    }
                }
                if (!this.f13945b.isEmpty()) {
                    k();
                    List<Operation> mutableList2 = kotlin.collections.p0.toMutableList((Collection) this.f13945b);
                    if (mutableList2.isEmpty()) {
                        return;
                    }
                    this.f13945b.clear();
                    this.f13946c.addAll(mutableList2);
                    FragmentManager.isLoggingEnabled(2);
                    collectEffects(mutableList2, this.f13948e);
                    boolean zH = h(mutableList2);
                    boolean zI = i(mutableList2);
                    if (!zI || zH) {
                        z10 = false;
                    }
                    this.f13947d = z10;
                    FragmentManager.isLoggingEnabled(2);
                    if (!zI) {
                        j(mutableList2);
                        commitEffects$fragment_release(mutableList2);
                    } else if (zH) {
                        j(mutableList2);
                        int size = mutableList2.size();
                        for (int i10 = 0; i10 < size; i10++) {
                            applyContainerChangesToOperation$fragment_release(mutableList2.get(i10));
                        }
                    }
                    this.f13948e = false;
                    FragmentManager.isLoggingEnabled(2);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final Operation f(Fragment fragment) {
        Object next;
        Iterator it = this.f13945b.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Operation operation = (Operation) next;
            if (Intrinsics.areEqual(operation.getFragment(), fragment) && !operation.isCanceled()) {
                break;
            }
        }
        return (Operation) next;
    }

    public final void forceCompleteAllOperations() {
        FragmentManager.isLoggingEnabled(2);
        boolean zIsAttachedToWindow = this.f13944a.isAttachedToWindow();
        synchronized (this.f13945b) {
            try {
                k();
                j(this.f13945b);
                List<Operation> mutableList = kotlin.collections.p0.toMutableList((Collection) this.f13946c);
                Iterator it = mutableList.iterator();
                while (it.hasNext()) {
                    ((Operation) it.next()).setSeeking$fragment_release(false);
                }
                for (Operation operation : mutableList) {
                    if (FragmentManager.isLoggingEnabled(2)) {
                        if (!zIsAttachedToWindow) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("Container ");
                            sb2.append(this.f13944a);
                            sb2.append(" is not attached to window. ");
                        }
                        Objects.toString(operation);
                    }
                    operation.cancel(this.f13944a);
                }
                List<Operation> mutableList2 = kotlin.collections.p0.toMutableList((Collection) this.f13945b);
                Iterator it2 = mutableList2.iterator();
                while (it2.hasNext()) {
                    ((Operation) it2.next()).setSeeking$fragment_release(false);
                }
                for (Operation operation2 : mutableList2) {
                    if (FragmentManager.isLoggingEnabled(2)) {
                        if (!zIsAttachedToWindow) {
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append("Container ");
                            sb3.append(this.f13944a);
                            sb3.append(" is not attached to window. ");
                        }
                        Objects.toString(operation2);
                    }
                    operation2.cancel(this.f13944a);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void forcePostponedExecutePendingOperations() {
        if (this.f13949f) {
            FragmentManager.isLoggingEnabled(2);
            this.f13949f = false;
            executePendingOperations();
        }
    }

    public final Operation g(Fragment fragment) {
        Object next;
        Iterator it = this.f13946c.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Operation operation = (Operation) next;
            if (Intrinsics.areEqual(operation.getFragment(), fragment) && !operation.isCanceled()) {
                break;
            }
        }
        return (Operation) next;
    }

    public final Operation.LifecycleImpact getAwaitingCompletionLifecycleImpact(@NotNull l0 fragmentStateManager) {
        Intrinsics.checkNotNullParameter(fragmentStateManager, "fragmentStateManager");
        Fragment fragmentK = fragmentStateManager.k();
        Intrinsics.checkNotNullExpressionValue(fragmentK, "fragmentStateManager.fragment");
        Operation operationF = f(fragmentK);
        Operation.LifecycleImpact lifecycleImpact = operationF != null ? operationF.getLifecycleImpact() : null;
        Operation operationG = g(fragmentK);
        Operation.LifecycleImpact lifecycleImpact2 = operationG != null ? operationG.getLifecycleImpact() : null;
        int i10 = lifecycleImpact == null ? -1 : d.$EnumSwitchMapping$0[lifecycleImpact.ordinal()];
        return (i10 == -1 || i10 == 1) ? lifecycleImpact2 : lifecycleImpact;
    }

    @NotNull
    public final ViewGroup getContainer() {
        return this.f13944a;
    }

    public final boolean h(List list) {
        boolean z10;
        List<Operation> list2 = list;
        loop0: while (true) {
            z10 = true;
            for (Operation operation : list2) {
                if (!operation.getEffects$fragment_release().isEmpty()) {
                    List<b> effects$fragment_release = operation.getEffects$fragment_release();
                    if (!(effects$fragment_release instanceof Collection) || !effects$fragment_release.isEmpty()) {
                        Iterator<T> it = effects$fragment_release.iterator();
                        while (it.hasNext()) {
                            if (!((b) it.next()).isSeekingSupported()) {
                                break;
                            }
                        }
                    }
                }
                z10 = false;
            }
            break loop0;
        }
        if (z10) {
            ArrayList arrayList = new ArrayList();
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                kotlin.collections.k0.addAll(arrayList, ((Operation) it2.next()).getEffects$fragment_release());
            }
            if (!arrayList.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public final boolean i(List list) {
        Iterator it = list.iterator();
        boolean z10 = true;
        while (it.hasNext()) {
            if (!((Operation) it.next()).getFragment().mTransitioning) {
                z10 = false;
            }
        }
        return z10;
    }

    public final boolean isPendingExecute() {
        return !this.f13945b.isEmpty();
    }

    public final void j(List list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((Operation) list.get(i10)).onStart();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            kotlin.collections.k0.addAll(arrayList, ((Operation) it.next()).getEffects$fragment_release());
        }
        List list2 = kotlin.collections.p0.toList(kotlin.collections.p0.toSet(arrayList));
        int size2 = list2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            ((b) list2.get(i11)).performStart(this.f13944a);
        }
    }

    public final void k() {
        for (Operation operation : this.f13945b) {
            if (operation.getLifecycleImpact() == Operation.LifecycleImpact.ADDING) {
                View viewRequireView = operation.getFragment().requireView();
                Intrinsics.checkNotNullExpressionValue(viewRequireView, "fragment.requireView()");
                operation.mergeWith(Operation.State.INSTANCE.from(viewRequireView.getVisibility()), Operation.LifecycleImpact.NONE);
            }
        }
    }

    public final void markPostponedState() {
        Object objPrevious;
        synchronized (this.f13945b) {
            try {
                k();
                List list = this.f13945b;
                ListIterator listIterator = list.listIterator(list.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                    Operation operation = (Operation) objPrevious;
                    Operation.State.Companion companion = Operation.State.INSTANCE;
                    View view = operation.getFragment().mView;
                    Intrinsics.checkNotNullExpressionValue(view, "operation.fragment.mView");
                    Operation.State stateAsOperationState = companion.asOperationState(view);
                    Operation.State finalState = operation.getFinalState();
                    Operation.State state = Operation.State.VISIBLE;
                    if (finalState == state && stateAsOperationState != state) {
                        break;
                    }
                }
                Operation operation2 = (Operation) objPrevious;
                Fragment fragment = operation2 != null ? operation2.getFragment() : null;
                this.f13949f = fragment != null ? fragment.isPostponed() : false;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void processProgress(@NotNull androidx.activity.c backEvent) {
        Intrinsics.checkNotNullParameter(backEvent, "backEvent");
        if (FragmentManager.isLoggingEnabled(2)) {
            backEvent.getProgress();
        }
        List list = this.f13946c;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            kotlin.collections.k0.addAll(arrayList, ((Operation) it.next()).getEffects$fragment_release());
        }
        List list2 = kotlin.collections.p0.toList(kotlin.collections.p0.toSet(arrayList));
        int size = list2.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((b) list2.get(i10)).onProgress(backEvent, this.f13944a);
        }
    }

    public final void updateOperationDirection(boolean z10) {
        this.f13948e = z10;
    }

    @NotNull
    public static final SpecialEffectsController getOrCreateController(@NotNull ViewGroup viewGroup, @NotNull w0 w0Var) {
        return Companion.getOrCreateController(viewGroup, w0Var);
    }
}
