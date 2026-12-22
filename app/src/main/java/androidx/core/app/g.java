package androidx.core.app;

import android.os.Bundle;
import android.os.IBinder;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g {
    public static IBinder getBinder(@NonNull Bundle bundle, String str) {
        return bundle.getBinder(str);
    }

    public static void putBinder(@NonNull Bundle bundle, String str, IBinder iBinder) {
        bundle.putBinder(str, iBinder);
    }
}
