package aa;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.text.TextUtils;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f187a;

    public b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f187a = context;
    }

    @Override // aa.a
    @NotNull
    public abstract /* synthetic */ String getAppPackageName();

    @NotNull
    public Context getContext() {
        return this.f187a;
    }

    @Override // aa.a
    @NotNull
    public abstract /* synthetic */ String getSignature();

    @Override // aa.a
    public boolean isAppInstalled() {
        if (TextUtils.isEmpty(getAppPackageName())) {
            return false;
        }
        try {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(getAppPackageName(), ca.a.INSTANCE.concatPackageAndClassPath(getAppPackageName(), "openauthorize.AwemeAuthorizedActivity")));
            ActivityInfo activityInfoResolveActivityInfo = intent.resolveActivityInfo(getContext().getPackageManager(), 65536);
            if (activityInfoResolveActivityInfo != null && activityInfoResolveActivityInfo.exported) {
                if (ca.b.INSTANCE.validateSign(getContext(), getAppPackageName(), getSignature())) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }
}
