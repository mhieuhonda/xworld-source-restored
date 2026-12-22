package androidx.datastore.preferences.core;

import androidx.datastore.preferences.core.c;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d {
    @NotNull
    public static final c create(@NotNull c.b... pairs) {
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        return createMutable((c.b[]) Arrays.copyOf(pairs, pairs.length));
    }

    @NotNull
    public static final c createEmpty() {
        return new MutablePreferences(null, true, 1, null);
    }

    @NotNull
    public static final MutablePreferences createMutable(@NotNull c.b... pairs) {
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        MutablePreferences mutablePreferences = new MutablePreferences(null, false, 1, null);
        mutablePreferences.putAll((c.b[]) Arrays.copyOf(pairs, pairs.length));
        return mutablePreferences;
    }
}
