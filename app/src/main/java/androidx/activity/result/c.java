package androidx.activity.result;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    @NotNull
    public abstract n1.a getContract();

    public void launch(Object obj) {
        launch(obj, null);
    }

    public abstract void launch(Object obj, androidx.core.app.c cVar);

    public abstract void unregister();
}
