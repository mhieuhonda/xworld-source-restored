package io.adjoe.core.net;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class t6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f26580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlin.i f26581b;

    public t6(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f26580a = context;
        this.f26581b = kotlin.j.lazy(new s6(this));
    }

    public final String a() {
        Intrinsics.checkNotNullParameter("wrapper", v8.a.DID_METHOD_KEY);
        Bundle bundle = (Bundle) this.f26581b.getValue();
        if (bundle != null) {
            return bundle.getString("wrapper", "java");
        }
        return null;
    }

    public static final Bundle a(t6 t6Var) throws PackageManager.NameNotFoundException {
        ApplicationInfo applicationInfo;
        PackageManager packageManager = t6Var.f26580a.getPackageManager();
        if (Build.VERSION.SDK_INT >= 33) {
            applicationInfo = packageManager.getApplicationInfo(t6Var.f26580a.getPackageName(), PackageManager.ApplicationInfoFlags.of(128L));
            Intrinsics.checkNotNull(applicationInfo);
        } else {
            applicationInfo = packageManager.getApplicationInfo(t6Var.f26580a.getPackageName(), 128);
            Intrinsics.checkNotNull(applicationInfo);
        }
        return applicationInfo.metaData;
    }
}
