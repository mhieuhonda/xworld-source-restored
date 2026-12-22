package com.google.android.play.core.integrity;

import android.app.Activity;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes4.dex */
public abstract class IntegrityTokenResponse {
    @Deprecated
    public abstract Task<Integer> showDialog(Activity activity, int i10);

    public abstract String token();
}
