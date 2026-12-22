package pro.xworld.app.ui;

import android.content.Intent;

/* JADX INFO: loaded from: classes8.dex */
public interface a {
    void setRequestCodeCallback(int i10, b bVar);

    void startActivityForResult(Intent intent, int i10, b bVar);

    void unregisterStartActivityCallback(b bVar);
}
