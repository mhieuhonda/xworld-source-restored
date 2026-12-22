package pro.xworld.app.ui.main;

import android.content.Intent;
import android.os.Bundle;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface n6 {
    @NotNull
    String getIdentifier();

    boolean onBackPressed();

    void onEnter(Bundle bundle);

    void onNewIntent(Intent intent);

    void onScrollStatus(boolean z10);

    void onTop(boolean z10);
}
