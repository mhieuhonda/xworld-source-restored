package s3;

import java.util.Map;
import kotlin.jvm.internal.markers.KMutableMap;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface j extends e {

    public interface a extends Map, KMutableMap {
        @NotNull
        j build();
    }

    @NotNull
    a builder();

    @Override // java.util.Map
    @NotNull
    j clear();

    @Override // s3.e, androidx.compose.runtime.x1
    @NotNull
    /* synthetic */ f getEntries();

    @Override // s3.e
    @NotNull
    /* synthetic */ f getKeys();

    @Override // s3.e
    @NotNull
    /* synthetic */ b getValues();

    @Override // java.util.Map
    @NotNull
    j put(Object obj, Object obj2);

    @Override // java.util.Map
    @NotNull
    j putAll(@NotNull Map<Object, Object> map);

    @Override // java.util.Map
    @NotNull
    j remove(Object obj);

    @Override // java.util.Map
    @NotNull
    j remove(Object obj, Object obj2);
}
