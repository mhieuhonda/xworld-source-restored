package androidx.activity.result;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface b {
    @NotNull
    <I, O> c registerForActivityResult(@NotNull n1.a aVar, @NotNull ActivityResultRegistry activityResultRegistry, @NotNull a aVar2);

    @NotNull
    <I, O> c registerForActivityResult(@NotNull n1.a aVar, @NotNull a aVar2);
}
