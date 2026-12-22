package tech.sud.runtime.component.h;

import android.content.Context;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes8.dex */
public class a {
    public static boolean a(Context context, String str) throws IOException {
        if (str.startsWith("file:////android_asset/")) {
            str = str.substring(23);
        }
        try {
            InputStream inputStreamOpen = context.getResources().getAssets().open(str);
            z = inputStreamOpen != null;
            if (inputStreamOpen != null) {
                inputStreamOpen.close();
            }
        } catch (IOException | Exception unused) {
        }
        return z;
    }
}
