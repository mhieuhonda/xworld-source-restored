package com.appsflyer.internal;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class AFb1zSDK implements AFb1ySDK {

    @NotNull
    private Map<String, String> values = new LinkedHashMap();

    @Override // com.appsflyer.internal.AFb1ySDK
    @NotNull
    public final Map<String, String> AFInAppEventType(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        if (this.values.isEmpty()) {
            Resources resources = context.getResources();
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            int i10 = resources.getConfiguration().screenLayout & 15;
            this.values.put("xdp", String.valueOf(displayMetrics.xdpi));
            this.values.put("ydp", String.valueOf(displayMetrics.ydpi));
            this.values.put("x_px", String.valueOf(displayMetrics.widthPixels));
            this.values.put("y_px", String.valueOf(displayMetrics.heightPixels));
            this.values.put("d_dpi", String.valueOf(displayMetrics.densityDpi));
            this.values.put("size", String.valueOf(i10));
        }
        return this.values;
    }
}
