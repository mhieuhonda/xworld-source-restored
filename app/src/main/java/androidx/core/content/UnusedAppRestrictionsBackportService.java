package androidx.core.content;

import android.annotation.SuppressLint;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import s4.b;
import t4.e;

/* JADX INFO: loaded from: classes3.dex */
public abstract class UnusedAppRestrictionsBackportService extends Service {

    @SuppressLint({"ActionValue"})
    public static final String ACTION_UNUSED_APP_RESTRICTIONS_BACKPORT_CONNECTION = "android.support.unusedapprestrictions.action.CustomUnusedAppRestrictionsBackportService";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b.a f12445a = new a();

    public class a extends b.a {
        public a() {
        }

        @Override // s4.b.a, s4.b
        public void isPermissionRevocationEnabledForApp(s4.a aVar) throws RemoteException {
            if (aVar == null) {
                return;
            }
            UnusedAppRestrictionsBackportService.this.isPermissionRevocationEnabled(new e(aVar));
        }
    }

    public abstract void isPermissionRevocationEnabled(@NonNull e eVar);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f12445a;
    }
}
