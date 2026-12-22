package w2;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.hardware.camera2.CameraAccessException;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f47323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g f47324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g f47325c;

    public f(Context context) {
        this.f47323a = context;
        if (Build.VERSION.SDK_INT >= 35) {
            this.f47325c = new d(context);
        }
        this.f47324b = a();
    }

    public final g a() {
        String string;
        try {
            ServiceInfo[] serviceInfoArr = this.f47323a.getPackageManager().getPackageInfo(this.f47323a.getPackageName(), 132).services;
            if (serviceInfoArr == null) {
                return null;
            }
            String str = null;
            for (ServiceInfo serviceInfo : serviceInfoArr) {
                Bundle bundle = serviceInfo.metaData;
                if (bundle != null && (string = bundle.getString("androidx.camera.featurecombinationquery.PLAY_SERVICES_IMPL_PROVIDER_KEY")) != null) {
                    if (str != null) {
                        throw new IllegalStateException("Multiple Play Services CameraDeviceSetupCompat implementations found in the manifest.");
                    }
                    str = string;
                }
            }
            if (str == null) {
                return null;
            }
            return b(str);
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public final g b(String str) {
        try {
            return (g) Class.forName(str).getConstructor(Context.class).newInstance(this.f47323a);
        } catch (Exception e10) {
            throw new IllegalStateException("Failed to instantiate Play Services CameraDeviceSetupCompat implementation", e10);
        }
    }

    public e getCameraDeviceSetupCompat(String str) throws CameraAccessException {
        ArrayList arrayList = new ArrayList();
        g gVar = this.f47324b;
        if (gVar != null) {
            arrayList.add(gVar.getCameraDeviceSetupCompat(str));
        }
        g gVar2 = this.f47325c;
        if (gVar2 != null) {
            try {
                arrayList.add(gVar2.getCameraDeviceSetupCompat(str));
            } catch (UnsupportedOperationException unused) {
            }
        }
        return new a(arrayList);
    }
}
