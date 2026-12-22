package net.mikaelzero.mojito.view.sketch.core.decode;

import androidx.annotation.NonNull;
import net.mikaelzero.mojito.view.sketch.core.request.ErrorCause;

/* JADX INFO: loaded from: classes7.dex */
public class DecodeException extends Exception {

    @NonNull
    private ErrorCause errorCause;

    public DecodeException(@NonNull Throwable th2, @NonNull ErrorCause errorCause) {
        super(th2);
        this.errorCause = errorCause;
    }

    @NonNull
    public ErrorCause getErrorCause() {
        return this.errorCause;
    }

    public DecodeException(@NonNull String str, @NonNull ErrorCause errorCause) {
        super(str);
        this.errorCause = errorCause;
    }

    public DecodeException(@NonNull String str, @NonNull Throwable th2, @NonNull ErrorCause errorCause) {
        super(str, th2);
        this.errorCause = errorCause;
    }
}
