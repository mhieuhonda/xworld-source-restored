package v;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.net.UnknownHostException;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class e {
    public static final Pattern Sudfor = Pattern.compile(".*\\\\|/([^\\\\|/|?]*)\\??");

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public Boolean f46918Suddo = null;

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public ConnectivityManager f46919Sudif = null;

    public static int Suddo(int i10, boolean z10, o0.g gVar, String str) {
        String str2 = gVar.Sudfor;
        if (i10 == 412) {
            return 5;
        }
        if (!i0.d.Suddo(str2) && !i0.d.Suddo(str) && !str.equals(str2)) {
            return 4;
        }
        if (i10 == 201 && z10) {
            return 6;
        }
        return (i10 == 205 && z10) ? 7 : 0;
    }

    public final void Suddo() throws UnknownHostException {
        if (this.f46918Suddo == null) {
            this.f46918Suddo = Boolean.valueOf(k0.f.Suddo().Sudcase.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0);
        }
        if (this.f46918Suddo.booleanValue()) {
            if (this.f46919Sudif == null) {
                this.f46919Sudif = (ConnectivityManager) k0.f.Suddo().Sudcase.getApplicationContext().getSystemService("connectivity");
            }
            ConnectivityManager connectivityManager = this.f46919Sudif;
            if (connectivityManager == null) {
                return;
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                throw new UnknownHostException("network is not available!");
            }
        }
    }

    public final void Suddo(k0.e eVar) {
        if (this.f46918Suddo == null) {
            this.f46918Suddo = Boolean.valueOf(k0.f.Suddo().Sudcase.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0);
        }
        eVar.getClass();
    }
}
