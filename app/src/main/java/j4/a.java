package j4;

import androidx.compose.ui.state.ToggleableState;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    @NotNull
    public static final ToggleableState ToggleableState(boolean z10) {
        return z10 ? ToggleableState.On : ToggleableState.Off;
    }
}
