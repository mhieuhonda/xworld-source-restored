package androidx.compose.runtime;

import java.util.Map;
import org.jetbrains.annotations.NotNull;
import s3.j;

/* JADX INFO: loaded from: classes.dex */
public interface x1 extends s3.j, v, t {

    public interface a extends j.a {
        @NotNull
        x1 build();

        @Override // s3.j.a, androidx.compose.runtime.x1.a
        @NotNull
        /* synthetic */ s3.j build();
    }

    @NotNull
    a builder();

    @Override // s3.j, androidx.compose.runtime.x1
    @NotNull
    /* synthetic */ j.a builder();

    @Override // s3.j, java.util.Map
    @NotNull
    /* synthetic */ s3.j clear();

    @Override // androidx.compose.runtime.v
    /* synthetic */ Object get(@NotNull s sVar);

    <T> T getCurrentValue(@NotNull s sVar);

    @NotNull
    /* synthetic */ s3.f getEntries();

    @Override // s3.j, s3.e
    @NotNull
    /* synthetic */ s3.f getKeys();

    @Override // s3.j, s3.e
    @NotNull
    /* synthetic */ s3.b getValues();

    @Override // s3.j, java.util.Map
    @NotNull
    /* synthetic */ s3.j put(Object obj, Object obj2);

    @Override // s3.j, java.util.Map
    @NotNull
    /* synthetic */ s3.j putAll(@NotNull Map map);

    @NotNull
    x1 putValue(@NotNull s sVar, @NotNull w3 w3Var);

    @Override // s3.j, java.util.Map
    @NotNull
    /* synthetic */ s3.j remove(Object obj);

    @Override // s3.j, java.util.Map
    @NotNull
    /* synthetic */ s3.j remove(Object obj, Object obj2);
}
