package androidx.compose.ui.text.input;

import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.InputMethodManager;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class InputMethodManagerImpl implements z {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f10506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlin.i f10507b = kotlin.j.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<InputMethodManager>() { // from class: androidx.compose.ui.text.input.InputMethodManagerImpl$imm$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final InputMethodManager invoke() {
            Object systemService = this.this$0.f10506a.getContext().getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            return (InputMethodManager) systemService;
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.core.view.d1 f10508c;

    public InputMethodManagerImpl(@NotNull View view) {
        this.f10506a = view;
        this.f10508c = new androidx.core.view.d1(view);
    }

    public final InputMethodManager a() {
        return (InputMethodManager) this.f10507b.getValue();
    }

    @Override // androidx.compose.ui.text.input.z
    public void hideSoftInput() {
        this.f10508c.hide();
    }

    @Override // androidx.compose.ui.text.input.z
    public boolean isActive() {
        return a().isActive(this.f10506a);
    }

    @Override // androidx.compose.ui.text.input.z
    public void restartInput() {
        a().restartInput(this.f10506a);
    }

    @Override // androidx.compose.ui.text.input.z
    public void showSoftInput() {
        this.f10508c.show();
    }

    @Override // androidx.compose.ui.text.input.z
    public void updateCursorAnchorInfo(@NotNull CursorAnchorInfo cursorAnchorInfo) {
        a().updateCursorAnchorInfo(this.f10506a, cursorAnchorInfo);
    }

    @Override // androidx.compose.ui.text.input.z
    public void updateExtractedText(int i10, @NotNull ExtractedText extractedText) {
        a().updateExtractedText(this.f10506a, i10, extractedText);
    }

    @Override // androidx.compose.ui.text.input.z
    public void updateSelection(int i10, int i11, int i12, int i13) {
        a().updateSelection(this.f10506a, i10, i11, i12, i13);
    }
}
