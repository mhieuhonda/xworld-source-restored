package io.adjoe.utils;

import android.content.Context;
import android.os.Build;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lio/adjoe/utils/ApplicationInfoProvider;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "packageName", "getVersionName", "(Ljava/lang/String;)Ljava/lang/String;", "getCurrentPackageName", "()Ljava/lang/String;", "", "getVersionCode", "(Ljava/lang/String;)Ljava/lang/Long;", "utils_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ApplicationInfoProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f27999a;

    public ApplicationInfoProvider(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f27999a = context;
    }

    public static /* synthetic */ Long getVersionCode$default(ApplicationInfoProvider applicationInfoProvider, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = applicationInfoProvider.f27999a.getPackageName();
            Intrinsics.checkNotNullExpressionValue(str, "getPackageName(...)");
        }
        return applicationInfoProvider.getVersionCode(str);
    }

    public static /* synthetic */ String getVersionName$default(ApplicationInfoProvider applicationInfoProvider, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = applicationInfoProvider.f27999a.getPackageName();
            Intrinsics.checkNotNullExpressionValue(str, "getPackageName(...)");
        }
        return applicationInfoProvider.getVersionName(str);
    }

    public final String getCurrentPackageName() {
        String packageName = this.f27999a.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        return packageName;
    }

    public final Long getVersionCode(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            return Long.valueOf(Build.VERSION.SDK_INT >= 28 ? this.f27999a.getPackageManager().getPackageInfo(packageName, 0).getLongVersionCode() : this.f27999a.getPackageManager().getPackageInfo(packageName, 0).versionCode);
        } catch (Exception unused) {
            return null;
        }
    }

    public final String getVersionName(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            return this.f27999a.getPackageManager().getPackageInfo(packageName, 0).versionName;
        } catch (Exception unused) {
            return null;
        }
    }
}
