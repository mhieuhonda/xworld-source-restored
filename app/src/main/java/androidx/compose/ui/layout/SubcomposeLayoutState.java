package androidx.compose.ui.layout;

import androidx.compose.ui.node.LayoutNode;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class SubcomposeLayoutState {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r1 f9357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LayoutNodeSubcompositionsState f9358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function2 f9359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function2 f9360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function2 f9361e;

    public interface a {
        void dispose();

        int getPlaceablesCount();

        /* JADX INFO: renamed from: premeasure-0kLqBqw */
        void mo2977premeasure0kLqBqw(int i10, long j10);
    }

    public SubcomposeLayoutState(@NotNull r1 r1Var) {
        this.f9357a = r1Var;
        this.f9359c = new Function2<LayoutNode, SubcomposeLayoutState, Unit>() { // from class: androidx.compose.ui.layout.SubcomposeLayoutState$setRoot$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(LayoutNode layoutNode, SubcomposeLayoutState subcomposeLayoutState) {
                invoke2(layoutNode, subcomposeLayoutState);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull LayoutNode layoutNode, @NotNull SubcomposeLayoutState subcomposeLayoutState) {
                SubcomposeLayoutState subcomposeLayoutState2 = this.this$0;
                LayoutNodeSubcompositionsState subcompositionsState$ui_release = layoutNode.getSubcompositionsState$ui_release();
                if (subcompositionsState$ui_release == null) {
                    subcompositionsState$ui_release = new LayoutNodeSubcompositionsState(layoutNode, this.this$0.f9357a);
                    layoutNode.setSubcompositionsState$ui_release(subcompositionsState$ui_release);
                }
                subcomposeLayoutState2.f9358b = subcompositionsState$ui_release;
                this.this$0.a().makeSureStateIsConsistent();
                this.this$0.a().setSlotReusePolicy(this.this$0.f9357a);
            }
        };
        this.f9360d = new Function2<LayoutNode, androidx.compose.runtime.o, Unit>() { // from class: androidx.compose.ui.layout.SubcomposeLayoutState$setCompositionContext$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(LayoutNode layoutNode, androidx.compose.runtime.o oVar) {
                invoke2(layoutNode, oVar);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull LayoutNode layoutNode, @NotNull androidx.compose.runtime.o oVar) {
                this.this$0.a().setCompositionContext(oVar);
            }
        };
        this.f9361e = new Function2<LayoutNode, Function2<? super q1, ? super o4.b, ? extends m0>, Unit>() { // from class: androidx.compose.ui.layout.SubcomposeLayoutState$setMeasurePolicy$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(LayoutNode layoutNode, Function2<? super q1, ? super o4.b, ? extends m0> function2) {
                invoke2(layoutNode, function2);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull LayoutNode layoutNode, @NotNull Function2<? super q1, ? super o4.b, ? extends m0> function2) {
                layoutNode.setMeasurePolicy(this.this$0.a().createMeasurePolicy(function2));
            }
        };
    }

    public final LayoutNodeSubcompositionsState a() {
        LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = this.f9358b;
        if (layoutNodeSubcompositionsState != null) {
            return layoutNodeSubcompositionsState;
        }
        throw new IllegalArgumentException("SubcomposeLayoutState is not attached to SubcomposeLayout");
    }

    public final void forceRecomposeChildren$ui_release() {
        a().forceRecomposeChildren();
    }

    @NotNull
    public final Function2<LayoutNode, androidx.compose.runtime.o, Unit> getSetCompositionContext$ui_release() {
        return this.f9360d;
    }

    @NotNull
    public final Function2<LayoutNode, Function2<? super q1, ? super o4.b, ? extends m0>, Unit> getSetMeasurePolicy$ui_release() {
        return this.f9361e;
    }

    @NotNull
    public final Function2<LayoutNode, SubcomposeLayoutState, Unit> getSetRoot$ui_release() {
        return this.f9359c;
    }

    @NotNull
    public final a precompose(Object obj, @NotNull Function2<? super androidx.compose.runtime.k, ? super Integer, Unit> function2) {
        return a().precompose(obj, function2);
    }

    public SubcomposeLayoutState() {
        this(v0.INSTANCE);
    }

    public SubcomposeLayoutState(int i10) {
        this(SubcomposeLayoutKt.SubcomposeSlotReusePolicy(i10));
    }
}
