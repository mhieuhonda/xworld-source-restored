package pro.xworld.app.utils.stats;

import android.os.Build;
import androidx.annotation.Keep;
import com.xb.library.stats.StatsEvent;

/* JADX INFO: loaded from: classes8.dex */
@Keep
public abstract class AppStatsEvent extends StatsEvent {
    private String osVer = "android_" + Build.VERSION.RELEASE;
    private String appVer = "3.2.042";

    public String getAppVer() {
        return this.appVer;
    }

    public String getOsVer() {
        return this.osVer;
    }
}
