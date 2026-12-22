package pro.xworld.app.deeplink;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import java.lang.ref.WeakReference;
import pro.xworld.app.utils.w1;

/* JADX INFO: loaded from: classes7.dex */
public class DeferredDeepLink {
    public static final String KEY_APPSFLYER_DEF_DEEPLINK = "key.appsflyer_def_deeplink";
    private final WeakReference<FragmentActivity> activityReference;

    public DeferredDeepLink(FragmentActivity fragmentActivity) {
        this.activityReference = new WeakReference<>(fragmentActivity);
    }

    public static String getAppsFlyerDefDeepLink(Context context) {
        return w1.getString(context, KEY_APPSFLYER_DEF_DEEPLINK, null);
    }

    public static void setAppsFlyerDefDeepLink(Context context, String str) {
        w1.putString(context, KEY_APPSFLYER_DEF_DEEPLINK, str);
    }

    public void destory() {
        this.activityReference.clear();
    }

    public void fetchDeepLink() {
    }
}
