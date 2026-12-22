package androidx.compose.ui.layout;

import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface m0 {
    @NotNull
    Map<a, Integer> getAlignmentLines();

    int getHeight();

    int getWidth();

    void placeChildren();
}
