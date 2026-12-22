package androidx.compose.foundation.text2.input.internal;

import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.InputMethodManager;
import androidx.core.view.d1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class g implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f6532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InputMethodManager f6533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d1 f6534c;

    public g(@NotNull View view) {
        this.f6532a = view;
        this.f6534c = new d1(view);
    }

    public final InputMethodManager a() {
        Object systemService = this.f6532a.getContext().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        return (InputMethodManager) systemService;
    }

    @NotNull
    public final View getView() {
        return this.f6532a;
    }

    @Override // androidx.compose.foundation.text2.input.internal.f
    public void hideSoftInput() {
        this.f6534c.hide();
    }

    @NotNull
    public final InputMethodManager requireImm() {
        InputMethodManager inputMethodManager = this.f6533b;
        if (inputMethodManager != null) {
            return inputMethodManager;
        }
        InputMethodManager inputMethodManagerA = a();
        this.f6533b = inputMethodManagerA;
        return inputMethodManagerA;
    }

    @Override // androidx.compose.foundation.text2.input.internal.f
    public void restartInput() {
        requireImm().restartInput(this.f6532a);
    }

    @Override // androidx.compose.foundation.text2.input.internal.f
    public abstract /* synthetic */ void sendKeyEvent(@NotNull KeyEvent keyEvent);

    @Override // androidx.compose.foundation.text2.input.internal.f
    public void showSoftInput() {
        this.f6534c.show();
    }

    @Override // androidx.compose.foundation.text2.input.internal.f
    public void updateExtractedText(int i10, @NotNull ExtractedText extractedText) {
        requireImm().updateExtractedText(this.f6532a, i10, extractedText);
    }

    @Override // androidx.compose.foundation.text2.input.internal.f
    public void updateSelection(int i10, int i11, int i12, int i13) {
        requireImm().updateSelection(this.f6532a, i10, i11, i12, i13);
    }
}
