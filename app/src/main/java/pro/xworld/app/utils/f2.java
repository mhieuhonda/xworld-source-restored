package pro.xworld.app.utils;

import android.content.res.Resources;
import android.util.TypedValue;
import org.jetbrains.annotations.NotNull;
import pro.xworld.app.WorldApplication;

/* JADX INFO: loaded from: classes8.dex */
public final class f2 {
    public static final int FLAG = 33;

    @NotNull
    public static final f2 INSTANCE = new f2();
    public static final int TYPE_BOLD = 1;
    public static final int TYPE_BOLD_ITALIC = 3;
    public static final int TYPE_ITALIC = 2;

    public final int dp2px(float f10) {
        return (int) ((f10 * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }

    public final int getDimen(float f10) {
        try {
            return (int) TypedValue.applyDimension(1, f10, WorldApplication.INSTANCE.instance().getResources().getDisplayMetrics());
        } catch (Exception unused) {
            return dp2px(f10);
        }
    }
}
