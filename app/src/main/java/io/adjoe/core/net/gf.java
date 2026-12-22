package io.adjoe.core.net;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public abstract class gf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f26148a = kotlin.collections.f0.listOf((Object[]) new String[]{"android.", "androidx.", "com.android.", "com.asus.", "com.att.", "com.chrome.", "com.color.", "com.dsi.", "com.dsl.", "com.fingerprints.", "com.hicloud.", "com.huawei.", "com.knox.", "com.lenovo.", "com.lge.", "com.lguplus.", "com.mediatek.", "com.mi.", "com.monotype.", "com.motorola.", "com.oneplus.", "com.oppo.", "com.osp.", "com.qti.", "com.qualcomm.", "com.quicinc.", "com.realme.", "com.samsung.", "com.sec.", "com.skms.", "com.sonyericsson.", "com.sonymobile.", "com.swiftkey.", "com.tmobile.", "com.transsion.", "com.uplus.", "com.verizon.", "com.vivo.", "com.wapi.", "com.xiaomi.", "de.telekom.", "ohos.media.", "org.codeaurora.", "qualcomm.com."});

    public static final boolean a(PackageManager packageManager, String packageName, boolean z10) {
        Intrinsics.checkNotNullParameter(packageManager, "packageManager");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(packageName, 0);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
            if ((applicationInfo.flags & 1) != 0) {
                return true;
            }
            if (z10) {
                String str = applicationInfo.packageName;
                Intrinsics.checkNotNull(str);
                Iterator it = f26148a.iterator();
                while (it.hasNext()) {
                    if (kotlin.text.z.startsWith$default(str, (String) it.next(), false, 2, null)) {
                        return true;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }
}
