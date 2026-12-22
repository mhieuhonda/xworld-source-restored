package net.mikaelzero.mojito.view.sketch.core.decode;

import androidx.annotation.NonNull;
import net.mikaelzero.mojito.view.sketch.core.request.ImageFrom;

/* JADX INFO: loaded from: classes7.dex */
public interface c {
    @NonNull
    g getImageAttrs();

    ImageFrom getImageFrom();

    boolean isBanProcess();

    boolean isProcessed();

    void recycle(@NonNull od.a aVar);

    @NonNull
    c setBanProcess(boolean z10);

    void setImageFrom(@NonNull ImageFrom imageFrom);

    @NonNull
    c setProcessed(boolean z10);
}
