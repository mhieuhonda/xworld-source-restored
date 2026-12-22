package s3;

import java.util.Map;
import kotlin.jvm.internal.markers.KMappedMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface e extends Map, KMappedMarker {
    @NotNull
    f getEntries();

    @NotNull
    f getKeys();

    @NotNull
    b getValues();
}
