package net.mikaelzero.mojito.view.sketch.core.http;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes7.dex */
public class RedirectsException extends Exception {

    @NonNull
    private String newUrl;

    public RedirectsException(@NonNull String str) {
        this.newUrl = str;
    }

    @NonNull
    public String getNewUrl() {
        return this.newUrl;
    }
}
