package androidx.appcompat.app;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Calendar;
import pro.xworld.app.ui.tokendetail.TokenDetailActivity;

/* JADX INFO: loaded from: classes.dex */
public class f0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static f0 f796d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LocationManager f798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f799c = new a();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f800a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f801b;
    }

    public f0(Context context, LocationManager locationManager) {
        this.f797a = context;
        this.f798b = locationManager;
    }

    public static f0 a(Context context) {
        if (f796d == null) {
            Context applicationContext = context.getApplicationContext();
            f796d = new f0(applicationContext, (LocationManager) applicationContext.getSystemService(FirebaseAnalytics.Param.LOCATION));
        }
        return f796d;
    }

    public final Location b() {
        Location locationC = t4.d.checkSelfPermission(this.f797a, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? c(TokenDetailActivity.TOKEN_NETWORK) : null;
        Location locationC2 = t4.d.checkSelfPermission(this.f797a, "android.permission.ACCESS_FINE_LOCATION") == 0 ? c("gps") : null;
        return (locationC2 == null || locationC == null) ? locationC2 != null ? locationC2 : locationC : locationC2.getTime() > locationC.getTime() ? locationC2 : locationC;
    }

    public final Location c(String str) {
        try {
            if (this.f798b.isProviderEnabled(str)) {
                return this.f798b.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public boolean d() {
        a aVar = this.f799c;
        if (e()) {
            return aVar.f800a;
        }
        Location locationB = b();
        if (locationB != null) {
            f(locationB);
            return aVar.f800a;
        }
        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
        int i10 = Calendar.getInstance().get(11);
        return i10 < 6 || i10 >= 22;
    }

    public final boolean e() {
        return this.f799c.f801b > System.currentTimeMillis();
    }

    public final void f(Location location) {
        long j10;
        a aVar = this.f799c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        e0 e0VarA = e0.a();
        e0VarA.calculateTwilight(jCurrentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
        e0VarA.calculateTwilight(jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z10 = e0VarA.state == 1;
        long j11 = e0VarA.sunrise;
        long j12 = e0VarA.sunset;
        e0VarA.calculateTwilight(jCurrentTimeMillis + 86400000, location.getLatitude(), location.getLongitude());
        long j13 = e0VarA.sunrise;
        if (j11 == -1 || j12 == -1) {
            j10 = jCurrentTimeMillis + 43200000;
        } else {
            if (jCurrentTimeMillis > j12) {
                j11 = j13;
            } else if (jCurrentTimeMillis > j11) {
                j11 = j12;
            }
            j10 = j11 + 60000;
        }
        aVar.f800a = z10;
        aVar.f801b = j10;
    }
}
