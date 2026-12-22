package t;

import android.app.Application;
import android.os.Process;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static boolean Suddo(Application application) {
        return application.checkPermission("android.permission.ACCESS_NETWORK_STATE", Process.myPid(), Process.myUid()) == 0;
    }
}
