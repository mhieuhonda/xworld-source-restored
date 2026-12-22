package androidx.compose.ui.platform;

import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface x1 {
    @NotNull
    Sequence<h5> getInspectableElements();

    String getNameFallback();

    Object getValueOverride();
}
