package aa;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface a {
    @NotNull
    String getAppPackageName();

    @NotNull
    String getSignature();

    boolean isAppInstalled();
}
