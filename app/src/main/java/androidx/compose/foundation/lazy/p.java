package androidx.compose.foundation.lazy;

import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface p extends androidx.compose.foundation.lazy.layout.n {
    @Override // androidx.compose.foundation.lazy.layout.n
    /* synthetic */ void Item(int i10, @NotNull Object obj, androidx.compose.runtime.k kVar, int i11);

    @Override // androidx.compose.foundation.lazy.layout.n
    /* bridge */ /* synthetic */ Object getContentType(int i10);

    @NotNull
    List<Integer> getHeaderIndexes();

    @Override // androidx.compose.foundation.lazy.layout.n
    /* bridge */ /* synthetic */ int getIndex(@NotNull Object obj);

    @Override // androidx.compose.foundation.lazy.layout.n
    /* synthetic */ int getItemCount();

    @NotNull
    c getItemScope();

    @Override // androidx.compose.foundation.lazy.layout.n
    @NotNull
    /* bridge */ /* synthetic */ Object getKey(int i10);

    @NotNull
    androidx.compose.foundation.lazy.layout.q getKeyIndexMap();
}
