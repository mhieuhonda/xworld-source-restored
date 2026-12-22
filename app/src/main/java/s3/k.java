package s3;

import java.util.Collection;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.markers.KMutableSet;
import org.jetbrains.annotations.NotNull;
import s3.g;

/* JADX INFO: loaded from: classes.dex */
public interface k extends f, g {

    public interface a extends Set, g.a, KMutableSet {
        @Override // s3.g.a
        @NotNull
        /* synthetic */ g build();

        @Override // s3.g.a
        @NotNull
        k build();
    }

    @Override // java.util.Set, s3.k, s3.g, s3.i
    @NotNull
    /* synthetic */ g add(Object obj);

    @Override // java.util.Set, s3.k, s3.g, s3.i
    @NotNull
    k add(Object obj);

    @Override // java.util.Set, s3.k, s3.g, s3.i
    @NotNull
    /* synthetic */ g addAll(@NotNull Collection collection);

    @Override // java.util.Set, s3.k, s3.g, s3.i
    @NotNull
    k addAll(@NotNull Collection<Object> collection);

    @NotNull
    /* synthetic */ g.a builder();

    @NotNull
    a builder();

    @Override // java.util.Set, s3.k, s3.g, s3.i
    @NotNull
    /* synthetic */ g clear();

    @Override // java.util.Set, s3.k, s3.g, s3.i
    @NotNull
    k clear();

    @Override // java.util.Set, s3.k, s3.g, s3.i
    @NotNull
    /* synthetic */ g remove(Object obj);

    @Override // java.util.Set, s3.k, s3.g, s3.i
    @NotNull
    k remove(Object obj);

    @Override // java.util.Set, s3.k, s3.g, s3.i
    @NotNull
    /* synthetic */ g removeAll(@NotNull Collection collection);

    @NotNull
    /* synthetic */ g removeAll(@NotNull Function1 function1);

    @Override // java.util.Set, s3.k, s3.g, s3.i
    @NotNull
    k removeAll(@NotNull Collection<Object> collection);

    @NotNull
    k removeAll(@NotNull Function1<Object, Boolean> function1);

    @Override // java.util.Set, s3.k, s3.g, s3.i
    @NotNull
    /* synthetic */ g retainAll(@NotNull Collection collection);

    @Override // java.util.Set, s3.k, s3.g, s3.i
    @NotNull
    k retainAll(@NotNull Collection<Object> collection);
}
