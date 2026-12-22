package com.airbnb.lottie.utils;

import android.util.Log;
import com.airbnb.lottie.y0;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class f implements y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f17513a = new HashSet();

    @Override // com.airbnb.lottie.y0
    public void debug(String str) {
        debug(str, null);
    }

    @Override // com.airbnb.lottie.y0
    public void error(String str, Throwable th2) {
        boolean z10 = com.airbnb.lottie.d.DBG;
    }

    @Override // com.airbnb.lottie.y0
    public void warning(String str) {
        warning(str, null);
    }

    @Override // com.airbnb.lottie.y0
    public void debug(String str, Throwable th2) {
        boolean z10 = com.airbnb.lottie.d.DBG;
    }

    @Override // com.airbnb.lottie.y0
    public void warning(String str, Throwable th2) {
        Set set = f17513a;
        if (set.contains(str)) {
            return;
        }
        Log.w(com.airbnb.lottie.d.TAG, str, th2);
        set.add(str);
    }
}
