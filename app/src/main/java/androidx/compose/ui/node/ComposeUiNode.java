package androidx.compose.ui.node;

import androidx.compose.ui.platform.n5;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface ComposeUiNode {

    @NotNull
    public static final Companion Companion = Companion.f9460a;

    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ Companion f9460a = new Companion();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Function0 f9461b = LayoutNode.Companion.getConstructor$ui_release();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Function0 f9462c = new Function0<LayoutNode>() { // from class: androidx.compose.ui.node.ComposeUiNode$Companion$VirtualConstructor$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final LayoutNode invoke() {
                return new LayoutNode(true, 0, 2, null);
            }
        };

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Function2 f9463d = new Function2<ComposeUiNode, androidx.compose.ui.m, Unit>() { // from class: androidx.compose.ui.node.ComposeUiNode$Companion$SetModifier$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(ComposeUiNode composeUiNode, androidx.compose.ui.m mVar) {
                invoke2(composeUiNode, mVar);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull ComposeUiNode composeUiNode, @NotNull androidx.compose.ui.m mVar) {
                composeUiNode.setModifier(mVar);
            }
        };

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Function2 f9464e = new Function2<ComposeUiNode, o4.e, Unit>() { // from class: androidx.compose.ui.node.ComposeUiNode$Companion$SetDensity$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(ComposeUiNode composeUiNode, o4.e eVar) {
                invoke2(composeUiNode, eVar);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull ComposeUiNode composeUiNode, @NotNull o4.e eVar) {
                composeUiNode.setDensity(eVar);
            }
        };

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final Function2 f9465f = new Function2<ComposeUiNode, androidx.compose.runtime.v, Unit>() { // from class: androidx.compose.ui.node.ComposeUiNode$Companion$SetResolvedCompositionLocals$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(ComposeUiNode composeUiNode, androidx.compose.runtime.v vVar) {
                invoke2(composeUiNode, vVar);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull ComposeUiNode composeUiNode, @NotNull androidx.compose.runtime.v vVar) {
                composeUiNode.setCompositionLocalMap(vVar);
            }
        };

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final Function2 f9466g = new Function2<ComposeUiNode, androidx.compose.ui.layout.l0, Unit>() { // from class: androidx.compose.ui.node.ComposeUiNode$Companion$SetMeasurePolicy$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(ComposeUiNode composeUiNode, androidx.compose.ui.layout.l0 l0Var) {
                invoke2(composeUiNode, l0Var);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull ComposeUiNode composeUiNode, @NotNull androidx.compose.ui.layout.l0 l0Var) {
                composeUiNode.setMeasurePolicy(l0Var);
            }
        };

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final Function2 f9467h = new Function2<ComposeUiNode, LayoutDirection, Unit>() { // from class: androidx.compose.ui.node.ComposeUiNode$Companion$SetLayoutDirection$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(ComposeUiNode composeUiNode, LayoutDirection layoutDirection) {
                invoke2(composeUiNode, layoutDirection);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull ComposeUiNode composeUiNode, @NotNull LayoutDirection layoutDirection) {
                composeUiNode.setLayoutDirection(layoutDirection);
            }
        };

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final Function2 f9468i = new Function2<ComposeUiNode, n5, Unit>() { // from class: androidx.compose.ui.node.ComposeUiNode$Companion$SetViewConfiguration$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(ComposeUiNode composeUiNode, n5 n5Var) {
                invoke2(composeUiNode, n5Var);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull ComposeUiNode composeUiNode, @NotNull n5 n5Var) {
                composeUiNode.setViewConfiguration(n5Var);
            }
        };

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final Function2 f9469j = new Function2<ComposeUiNode, Integer, Unit>() { // from class: androidx.compose.ui.node.ComposeUiNode$Companion$SetCompositeKeyHash$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(ComposeUiNode composeUiNode, Integer num) {
                invoke(composeUiNode, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull ComposeUiNode composeUiNode, int i10) {
                composeUiNode.setCompositeKeyHash(i10);
            }
        };

        public static /* synthetic */ void getSetCompositeKeyHash$annotations() {
        }

        @NotNull
        public final Function0<ComposeUiNode> getConstructor() {
            return f9461b;
        }

        @NotNull
        public final Function2<ComposeUiNode, Integer, Unit> getSetCompositeKeyHash() {
            return f9469j;
        }

        @NotNull
        public final Function2<ComposeUiNode, o4.e, Unit> getSetDensity() {
            return f9464e;
        }

        @NotNull
        public final Function2<ComposeUiNode, LayoutDirection, Unit> getSetLayoutDirection() {
            return f9467h;
        }

        @NotNull
        public final Function2<ComposeUiNode, androidx.compose.ui.layout.l0, Unit> getSetMeasurePolicy() {
            return f9466g;
        }

        @NotNull
        public final Function2<ComposeUiNode, androidx.compose.ui.m, Unit> getSetModifier() {
            return f9463d;
        }

        @NotNull
        public final Function2<ComposeUiNode, androidx.compose.runtime.v, Unit> getSetResolvedCompositionLocals() {
            return f9465f;
        }

        @NotNull
        public final Function2<ComposeUiNode, n5, Unit> getSetViewConfiguration() {
            return f9468i;
        }

        @NotNull
        public final Function0<ComposeUiNode> getVirtualConstructor() {
            return f9462c;
        }
    }

    int getCompositeKeyHash();

    @NotNull
    androidx.compose.runtime.v getCompositionLocalMap();

    @NotNull
    o4.e getDensity();

    @NotNull
    LayoutDirection getLayoutDirection();

    @NotNull
    androidx.compose.ui.layout.l0 getMeasurePolicy();

    @NotNull
    androidx.compose.ui.m getModifier();

    @NotNull
    n5 getViewConfiguration();

    void setCompositeKeyHash(int i10);

    void setCompositionLocalMap(@NotNull androidx.compose.runtime.v vVar);

    void setDensity(@NotNull o4.e eVar);

    void setLayoutDirection(@NotNull LayoutDirection layoutDirection);

    void setMeasurePolicy(@NotNull androidx.compose.ui.layout.l0 l0Var);

    void setModifier(@NotNull androidx.compose.ui.m mVar);

    void setViewConfiguration(@NotNull n5 n5Var);
}
