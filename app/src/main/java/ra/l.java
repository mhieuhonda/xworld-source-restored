package ra;

import android.content.Context;
import android.util.Log;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.f0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class l {

    @NotNull
    public static final l INSTANCE = new l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f45190a = f0.listOf((Object[]) new j[]{j.CHROME_BROWSER, j.CHROME_CUSTOM_TAB, j.FIREFOX_CUSTOM_TAB, j.FIREFOX_BROWSER, j.SAMSUNG_BROWSER, j.SAMSUNG_CUSTOM_TAB});
    public static final int $stable = 8;

    public final a selectBestBrowser(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            List<a> allBrowsers = c.INSTANCE.getAllBrowsers(context);
            for (a aVar : allBrowsers) {
                Iterator it = f45190a.iterator();
                while (it.hasNext()) {
                    if (((j) it.next()).matches(aVar)) {
                        return aVar;
                    }
                }
            }
            if (allBrowsers.isEmpty()) {
                return null;
            }
            return allBrowsers.get(0);
        } catch (Exception e10) {
            Log.e("BrowserSelector", "Exception in select browser", e10);
            return null;
        }
    }
}
