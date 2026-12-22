package b;

import B.Sudif;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.os.Build;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static final c Sudtry = new c();

    /* JADX INFO: renamed from: Sudif, reason: collision with root package name */
    public Context f16019Sudif;

    /* JADX INFO: renamed from: Suddo, reason: collision with root package name */
    public final ArrayList f16018Suddo = new ArrayList();
    public final a Sudfor = new a(this);
    public boolean Sudint = false;
    public final Sudif Sudnew = new Sudif(this);

    public static int Suddo(Context context) {
        NetworkCapabilities networkCapabilities;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) != null) {
                if (networkCapabilities.hasTransport(1)) {
                    return 1;
                }
                if (networkCapabilities.hasTransport(0)) {
                    return 2;
                }
            }
        } catch (Exception unused) {
        }
        return 0;
    }

    public final void Sudif(Context context) {
        if (this.Sudint) {
            return;
        }
        this.f16019Sudif = context;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
            if (Build.VERSION.SDK_INT >= 24) {
                connectivityManager.registerDefaultNetworkCallback(this.Sudfor);
            } else {
                connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().build(), this.Sudfor);
            }
            this.Sudint = true;
        } catch (Exception unused) {
        }
    }
}
