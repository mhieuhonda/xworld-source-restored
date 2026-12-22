package net.mikaelzero.mojito.view.sketch.core.decode;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes7.dex */
public class ProcessException extends Exception {
    public ProcessException(@NonNull Throwable th2) {
        super(th2);
    }

    public ProcessException(@NonNull String str, @NonNull Throwable th2) {
        super(str, th2);
    }

    public ProcessException(@NonNull String str) {
        super(str);
    }
}
