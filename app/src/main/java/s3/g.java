package s3;

import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.markers.KMutableCollection;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface g extends b {

    public interface a extends Collection, KMutableCollection {
        @NotNull
        g build();
    }

    @NotNull
    g add(Object obj);

    @NotNull
    g addAll(@NotNull Collection<Object> collection);

    @NotNull
    a builder();

    @NotNull
    g clear();

    @NotNull
    g remove(Object obj);

    @NotNull
    g removeAll(@NotNull Collection<Object> collection);

    @NotNull
    g removeAll(@NotNull Function1<Object, Boolean> function1);

    @NotNull
    g retainAll(@NotNull Collection<Object> collection);
}
