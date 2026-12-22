package androidx.compose.foundation.lazy.layout;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface n {
    void Item(int i10, @NotNull Object obj, androidx.compose.runtime.k kVar, int i11);

    Object getContentType(int i10);

    int getIndex(@NotNull Object obj);

    int getItemCount();

    @NotNull
    Object getKey(int i10);
}
