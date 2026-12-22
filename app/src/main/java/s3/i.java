package s3;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.markers.KMutableList;
import org.jetbrains.annotations.NotNull;
import s3.g;

/* JADX INFO: loaded from: classes.dex */
public interface i extends d, g {

    public interface a extends List, g.a, KMutableList {
        @Override // s3.g.a
        @NotNull
        /* synthetic */ g build();

        @Override // s3.g.a
        @NotNull
        i build();
    }

    @Override // java.util.List, s3.i, s3.g
    @NotNull
    /* synthetic */ g add(Object obj);

    @Override // s3.i
    @NotNull
    i add(int i10, Object obj);

    @Override // java.util.List, s3.i, s3.g, s3.i
    @NotNull
    i add(Object obj);

    @Override // java.util.List, s3.i, s3.g
    @NotNull
    /* synthetic */ g addAll(@NotNull Collection collection);

    @Override // s3.i
    @NotNull
    i addAll(int i10, @NotNull Collection<Object> collection);

    @Override // java.util.List, s3.i, s3.g, s3.i
    @NotNull
    i addAll(@NotNull Collection<Object> collection);

    @NotNull
    /* synthetic */ g.a builder();

    @NotNull
    a builder();

    @Override // java.util.List, s3.i, s3.g
    @NotNull
    /* synthetic */ g clear();

    @Override // java.util.List, s3.i, s3.g, s3.i
    @NotNull
    i clear();

    @Override // java.util.List, s3.i, s3.g
    @NotNull
    /* synthetic */ g remove(Object obj);

    @Override // java.util.List, s3.i, s3.g, s3.i
    @NotNull
    i remove(Object obj);

    @Override // java.util.List, s3.i, s3.g
    @NotNull
    /* synthetic */ g removeAll(@NotNull Collection collection);

    @NotNull
    /* synthetic */ g removeAll(@NotNull Function1 function1);

    @Override // java.util.List, s3.i, s3.g, s3.i
    @NotNull
    i removeAll(@NotNull Collection<Object> collection);

    @NotNull
    i removeAll(@NotNull Function1<Object, Boolean> function1);

    @NotNull
    i removeAt(int i10);

    @Override // java.util.List, s3.i, s3.g
    @NotNull
    /* synthetic */ g retainAll(@NotNull Collection collection);

    @Override // java.util.List, s3.i, s3.g, s3.i
    @NotNull
    i retainAll(@NotNull Collection<Object> collection);

    @Override // s3.i
    @NotNull
    i set(int i10, Object obj);

    @Override // s3.i, s3.d
    /* bridge */ /* synthetic */ List subList(int i10, int i11);

    @Override // s3.d, java.util.List
    @NotNull
    /* bridge */ /* synthetic */ d subList(int i10, int i11);
}
