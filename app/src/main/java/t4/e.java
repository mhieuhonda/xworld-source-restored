package t4;

import android.os.RemoteException;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public s4.a f45907a;

    public e(@NonNull s4.a aVar) {
        this.f45907a = aVar;
    }

    public void onResult(boolean z10, boolean z11) throws RemoteException {
        this.f45907a.onIsPermissionRevocationEnabledForAppResult(z10, z11);
    }
}
