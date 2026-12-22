package net.mikaelzero.mojito.view.sketch.core.request;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes7.dex */
public interface r {
    void onCanceled(@NonNull CancelCause cancelCause);

    void onError(@NonNull ErrorCause errorCause);

    void onStarted();
}
