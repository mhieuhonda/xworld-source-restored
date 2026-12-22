package com.google.android.play.core.integrity;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class IntegrityManagerFactory {
    private IntegrityManagerFactory() {
    }

    @NonNull
    public static IntegrityManager create(Context context) {
        return (IntegrityManager) ah.a(context).f18697e.a();
    }

    @NonNull
    public static StandardIntegrityManager createStandard(Context context) {
        return (StandardIntegrityManager) bb.a(context, false).f18555f.a();
    }
}
