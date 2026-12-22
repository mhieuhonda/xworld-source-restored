package io.adjoe.utils;

import android.os.Looper;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u0006\u0010\u0000\u001a\u00020\u0001¨\u0006\u0002"}, d2 = {"isMainThread", "", "utils_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class ThredingUtilsKt {
    public static final boolean isMainThread() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }
}
