package kn;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes7.dex */
public interface a {
    Intent createIntent(Context context, String str);

    String getKey();

    boolean match(String str);

    boolean navigation(Context context, String str);
}
