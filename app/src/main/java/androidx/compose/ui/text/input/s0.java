package androidx.compose.ui.text.input;

import androidx.compose.ui.graphics.u4;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface s0 {
    void hideSoftwareKeyboard();

    void notifyFocusedRect(@NotNull z3.h hVar);

    void showSoftwareKeyboard();

    void startInput();

    void startInput(@NotNull TextFieldValue textFieldValue, @NotNull x xVar, @NotNull Function1<? super List<? extends o>, Unit> function1, @NotNull Function1<? super w, Unit> function12);

    void stopInput();

    void updateState(TextFieldValue textFieldValue, @NotNull TextFieldValue textFieldValue2);

    void updateTextLayoutResult(@NotNull TextFieldValue textFieldValue, @NotNull n0 n0Var, @NotNull androidx.compose.ui.text.b0 b0Var, @NotNull Function1<? super u4, Unit> function1, @NotNull z3.h hVar, @NotNull z3.h hVar2);
}
