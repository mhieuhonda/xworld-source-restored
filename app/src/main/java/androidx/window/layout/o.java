package androidx.window.layout;

import android.app.Activity;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface o {

    public interface a {
        void onWindowLayoutChanged(@NotNull Activity activity, @NotNull a0 a0Var);
    }

    void onWindowLayoutChangeListenerAdded(@NotNull Activity activity);

    void onWindowLayoutChangeListenerRemoved(@NotNull Activity activity);

    void setExtensionCallback(@NotNull a aVar);

    boolean validateExtensionInterface();
}
