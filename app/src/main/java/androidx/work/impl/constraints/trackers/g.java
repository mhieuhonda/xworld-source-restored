package androidx.work.impl.constraints.trackers;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static g f15869e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f15870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f15871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f15872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public f f15873d;

    public g(Context context, t6.a aVar) {
        Context applicationContext = context.getApplicationContext();
        this.f15870a = new a(applicationContext, aVar);
        this.f15871b = new b(applicationContext, aVar);
        this.f15872c = new e(applicationContext, aVar);
        this.f15873d = new f(applicationContext, aVar);
    }

    @NonNull
    public static synchronized g getInstance(Context context, t6.a aVar) {
        try {
            if (f15869e == null) {
                f15869e = new g(context, aVar);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f15869e;
    }

    public static synchronized void setInstance(@NonNull g gVar) {
        f15869e = gVar;
    }

    @NonNull
    public a getBatteryChargingTracker() {
        return this.f15870a;
    }

    @NonNull
    public b getBatteryNotLowTracker() {
        return this.f15871b;
    }

    @NonNull
    public e getNetworkStateTracker() {
        return this.f15872c;
    }

    @NonNull
    public f getStorageNotLowTracker() {
        return this.f15873d;
    }
}
