package net.mikaelzero.mojito.view.sketch.core.request;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes7.dex */
public interface d extends r {
    @Override // net.mikaelzero.mojito.view.sketch.core.request.r
    /* synthetic */ void onCanceled(@NonNull CancelCause cancelCause);

    void onCompleted(@NonNull Drawable drawable, @NonNull ImageFrom imageFrom, @NonNull net.mikaelzero.mojito.view.sketch.core.decode.g gVar);

    @Override // net.mikaelzero.mojito.view.sketch.core.request.r
    /* synthetic */ void onError(@NonNull ErrorCause errorCause);

    @Override // net.mikaelzero.mojito.view.sketch.core.request.r
    void onStarted();
}
