package kd;

import android.content.Context;

/* JADX INFO: loaded from: classes7.dex */
public class f {
    public static int dip2px(Context context, float f10) {
        return (int) ((f10 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
