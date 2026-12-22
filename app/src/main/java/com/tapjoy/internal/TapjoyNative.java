package com.tapjoy.internal;

import android.content.Context;
import com.tapjoy.TJPlacementListener;

/* JADX INFO: loaded from: classes6.dex */
@t5
public class TapjoyNative {
    @t5
    public static Object createPlacement(Context context, String str, TJPlacementListener tJPlacementListener) {
        return d6.f22525b.a(context, str, tJPlacementListener);
    }

    @t5
    public static Object getPrivacyPolicy() {
        return d6.f22525b.a();
    }
}
