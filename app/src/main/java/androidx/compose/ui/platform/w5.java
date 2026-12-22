package androidx.compose.ui.platform;

import android.view.KeyEvent;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface w5 extends androidx.compose.ui.node.n1 {

    @NotNull
    public static final a Companion = a.f10091a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f10091a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static Function1 f10092b;

        public static /* synthetic */ void getOnViewCreatedCallback$annotations() {
        }

        public final Function1<w5, Unit> getOnViewCreatedCallback() {
            return f10092b;
        }

        public final void setOnViewCreatedCallback(Function1<? super w5, Unit> function1) {
            f10092b = function1;
        }
    }

    @Override // androidx.compose.ui.node.n1
    @NotNull
    /* synthetic */ o4.e getDensity();

    boolean getHasPendingMeasureOrLayout();

    @Override // androidx.compose.ui.node.n1
    @NotNull
    /* synthetic */ androidx.compose.ui.semantics.q getSemanticsOwner();

    @Override // androidx.compose.ui.node.n1
    @NotNull
    /* synthetic */ androidx.compose.ui.text.input.y0 getTextInputService();

    @NotNull
    View getView();

    void invalidateDescendants();

    boolean isLifecycleInResumedState();

    @Override // androidx.compose.ui.node.n1
    /* bridge */ /* synthetic */ void measureAndLayoutForTest();

    @Override // androidx.compose.ui.node.n1
    /* JADX INFO: renamed from: sendKeyEvent-ZmokQxo */
    /* synthetic */ boolean mo3144sendKeyEventZmokQxo(@NotNull KeyEvent keyEvent);
}
