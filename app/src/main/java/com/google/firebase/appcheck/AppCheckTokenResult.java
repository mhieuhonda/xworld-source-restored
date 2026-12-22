package com.google.firebase.appcheck;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AppCheckTokenResult {
    public abstract Exception getError();

    @NonNull
    public abstract String getToken();
}
