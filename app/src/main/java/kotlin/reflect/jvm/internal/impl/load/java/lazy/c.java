package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class c {
    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.descriptors.annotations.e resolveAnnotations(@NotNull d dVar, @NotNull hc.d annotationsOwner) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Intrinsics.checkNotNullParameter(annotationsOwner, "annotationsOwner");
        return new LazyJavaAnnotations(dVar, annotationsOwner, false, 4, null);
    }
}
