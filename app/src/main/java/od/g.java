package od;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes7.dex */
public interface g {
    void clear();

    void close();

    net.mikaelzero.mojito.view.sketch.core.drawable.h get(@NonNull String str);

    long getMaxSize();

    long getSize();

    boolean isClosed();

    boolean isDisabled();

    void put(@NonNull String str, @NonNull net.mikaelzero.mojito.view.sketch.core.drawable.h hVar);

    net.mikaelzero.mojito.view.sketch.core.drawable.h remove(@NonNull String str);

    void setDisabled(boolean z10);

    void trimMemory(int i10);
}
