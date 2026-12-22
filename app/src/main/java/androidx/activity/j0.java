package androidx.activity;

import androidx.lifecycle.Lifecycle;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface j0 extends androidx.lifecycle.a0 {
    @NotNull
    /* synthetic */ Lifecycle getLifecycle();

    @NotNull
    OnBackPressedDispatcher getOnBackPressedDispatcher();
}
