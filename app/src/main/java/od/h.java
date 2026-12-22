package od;

import android.app.ActivityManager;
import android.content.Context;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import androidx.annotation.NonNull;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* JADX INFO: loaded from: classes7.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f34167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34168b;

    public h(@NonNull Context context) {
        Context applicationContext = context.getApplicationContext();
        ActivityManager activityManager = (ActivityManager) applicationContext.getSystemService("activity");
        DisplayMetrics displayMetrics = applicationContext.getResources().getDisplayMetrics();
        int iA = a(activityManager);
        int i10 = displayMetrics.widthPixels * displayMetrics.heightPixels * 12;
        int i11 = i10 + i10;
        if (i11 <= iA) {
            this.f34168b = i10;
            this.f34167a = i10;
        } else {
            int iRound = Math.round(iA / 6.0f) * 3;
            this.f34168b = iRound;
            this.f34167a = iRound;
        }
        if (nd.e.isLoggable(IjkMediaPlayer.OnNativeInvokeListener.CTRL_DID_TCP_OPEN)) {
            nd.e.d("MemorySizeCalculator", "Calculated memory cache size: %s pool size: %s memory class limited? %s max size: %s memoryClass: %d isLowMemoryDevice: %s", c(applicationContext, this.f34168b), c(applicationContext, this.f34167a), Boolean.valueOf(i11 > iA), c(applicationContext, iA), Integer.valueOf(activityManager != null ? activityManager.getMemoryClass() : -1), Boolean.valueOf(b(activityManager)));
        }
    }

    public static int a(ActivityManager activityManager) {
        return Math.round((activityManager != null ? activityManager.getMemoryClass() * 1048576 : 100) * (b(activityManager) ? 0.33f : 0.4f));
    }

    public static boolean b(ActivityManager activityManager) {
        return activityManager == null || activityManager.isLowRamDevice();
    }

    public static String c(Context context, int i10) {
        return Formatter.formatFileSize(context, i10);
    }

    public int getBitmapPoolSize() {
        return this.f34167a;
    }

    public int getMemoryCacheSize() {
        return this.f34168b;
    }
}
