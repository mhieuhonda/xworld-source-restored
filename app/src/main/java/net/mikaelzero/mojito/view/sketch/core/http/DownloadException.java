package net.mikaelzero.mojito.view.sketch.core.http;

import androidx.annotation.NonNull;
import net.mikaelzero.mojito.view.sketch.core.request.ErrorCause;

/* JADX INFO: loaded from: classes7.dex */
public class DownloadException extends Exception {

    @NonNull
    private ErrorCause errorCause;

    public DownloadException(@NonNull String str, @NonNull ErrorCause errorCause) {
        super(str);
        this.errorCause = errorCause;
    }

    @NonNull
    public ErrorCause getErrorCause() {
        return this.errorCause;
    }

    public DownloadException(@NonNull String str, @NonNull Throwable th2, @NonNull ErrorCause errorCause) {
        super(str, th2);
        this.errorCause = errorCause;
    }
}
