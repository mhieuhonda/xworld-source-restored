package androidx.compose.ui.node;

import android.view.KeyEvent;
import androidx.compose.ui.layout.h1;
import androidx.compose.ui.modifier.ModifierLocalManager;
import androidx.compose.ui.platform.c5;
import androidx.compose.ui.platform.e5;
import androidx.compose.ui.platform.m2;
import androidx.compose.ui.platform.n5;
import androidx.compose.ui.platform.z5;
import androidx.compose.ui.text.font.l;
import androidx.compose.ui.text.font.m;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface f1 extends m2 {

    @NotNull
    public static final a Companion = a.f9610a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f9610a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static boolean f9611b;

        public final boolean getEnableExtraAssertions() {
            return f9611b;
        }

        public final void setEnableExtraAssertions(boolean z10) {
            f9611b = z10;
        }
    }

    public interface b {
        void onLayoutComplete();
    }

    /* JADX INFO: renamed from: calculateLocalPosition-MK-Hz9U, reason: not valid java name */
    long mo3109calculateLocalPositionMKHz9U(long j10);

    /* JADX INFO: renamed from: calculatePositionInWindow-MK-Hz9U, reason: not valid java name */
    long mo3110calculatePositionInWindowMKHz9U(long j10);

    @NotNull
    d1 createLayer(@NotNull Function1<? super androidx.compose.ui.graphics.t1, Unit> function1, @NotNull Function0<Unit> function0);

    void forceMeasureTheSubtree(@NotNull LayoutNode layoutNode, boolean z10);

    @NotNull
    androidx.compose.ui.platform.i getAccessibilityManager();

    y3.j getAutofill();

    @NotNull
    y3.a0 getAutofillTree();

    @NotNull
    androidx.compose.ui.platform.k1 getClipboardManager();

    @NotNull
    CoroutineContext getCoroutineContext();

    @NotNull
    o4.e getDensity();

    @NotNull
    androidx.compose.ui.draganddrop.c getDragAndDropManager();

    /* JADX INFO: renamed from: getFocusDirection-P8AzH3I, reason: not valid java name */
    androidx.compose.ui.focus.d mo3111getFocusDirectionP8AzH3I(@NotNull KeyEvent keyEvent);

    @NotNull
    androidx.compose.ui.focus.l getFocusOwner();

    @NotNull
    m.b getFontFamilyResolver();

    @NotNull
    l.b getFontLoader();

    @NotNull
    b4.a getHapticFeedBack();

    @NotNull
    c4.b getInputModeManager();

    @NotNull
    LayoutDirection getLayoutDirection();

    long getMeasureIteration();

    @NotNull
    ModifierLocalManager getModifierLocalManager();

    @NotNull
    h1.a getPlacementScope();

    @NotNull
    androidx.compose.ui.input.pointer.w getPointerIconService();

    @NotNull
    LayoutNode getRoot();

    @NotNull
    n1 getRootForTest();

    @NotNull
    g0 getSharedDrawScope();

    boolean getShowLayoutBounds();

    @NotNull
    OwnerSnapshotObserver getSnapshotObserver();

    @NotNull
    c5 getSoftwareKeyboardController();

    @NotNull
    androidx.compose.ui.text.input.y0 getTextInputService();

    @NotNull
    e5 getTextToolbar();

    @NotNull
    n5 getViewConfiguration();

    @NotNull
    z5 getWindowInfo();

    void measureAndLayout(boolean z10);

    /* JADX INFO: renamed from: measureAndLayout-0kLqBqw, reason: not valid java name */
    void mo3112measureAndLayout0kLqBqw(@NotNull LayoutNode layoutNode, long j10);

    void onAttach(@NotNull LayoutNode layoutNode);

    void onDetach(@NotNull LayoutNode layoutNode);

    void onEndApplyChanges();

    void onLayoutChange(@NotNull LayoutNode layoutNode);

    void onRequestMeasure(@NotNull LayoutNode layoutNode, boolean z10, boolean z11, boolean z12);

    void onRequestRelayout(@NotNull LayoutNode layoutNode, boolean z10, boolean z11);

    void onSemanticsChange();

    void registerOnEndApplyChangesListener(@NotNull Function0<Unit> function0);

    void registerOnLayoutCompletedListener(@NotNull b bVar);

    boolean requestFocus();

    void requestOnPositionedCallback(@NotNull LayoutNode layoutNode);

    void setShowLayoutBounds(boolean z10);

    @Override // androidx.compose.ui.platform.m2
    /* synthetic */ Object textInputSession(@NotNull Function2 function2, @NotNull kotlin.coroutines.e eVar);
}
