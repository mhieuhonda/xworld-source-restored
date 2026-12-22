package androidx.activity.contextaware;

import android.content.Context;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface a {
    void addOnContextAvailableListener(@NotNull d dVar);

    Context peekAvailableContext();

    void removeOnContextAvailableListener(@NotNull d dVar);
}
