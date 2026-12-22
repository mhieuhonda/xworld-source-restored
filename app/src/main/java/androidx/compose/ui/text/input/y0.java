package androidx.compose.ui.text.input;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public class y0 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s0 f10607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference f10608b = new AtomicReference(null);

    public y0(@NotNull s0 s0Var) {
        this.f10607a = s0Var;
    }

    public final d1 getCurrentInputSession$ui_text_release() {
        return (d1) this.f10608b.get();
    }

    public final void hideSoftwareKeyboard() {
        this.f10607a.hideSoftwareKeyboard();
    }

    public final void showSoftwareKeyboard() {
        if (getCurrentInputSession$ui_text_release() != null) {
            this.f10607a.showSoftwareKeyboard();
        }
    }

    @NotNull
    public d1 startInput(@NotNull TextFieldValue textFieldValue, @NotNull x xVar, @NotNull Function1<? super List<? extends o>, Unit> function1, @NotNull Function1<? super w, Unit> function12) {
        this.f10607a.startInput(textFieldValue, xVar, function1, function12);
        d1 d1Var = new d1(this, this.f10607a);
        this.f10608b.set(d1Var);
        return d1Var;
    }

    public void stopInput(@NotNull d1 d1Var) {
        if (g3.w.a(this.f10608b, d1Var, null)) {
            this.f10607a.stopInput();
        }
    }

    public final void stopInput() {
        this.f10607a.stopInput();
    }

    public final void startInput() {
        this.f10607a.startInput();
    }
}
