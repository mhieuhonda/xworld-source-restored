package com.google.android.material.motion;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public interface MaterialBackHandler {
    void cancelBackProgress();

    void handleBackInvoked();

    void startBackProgress(@NonNull androidx.activity.c cVar);

    void updateBackProgress(@NonNull androidx.activity.c cVar);
}
