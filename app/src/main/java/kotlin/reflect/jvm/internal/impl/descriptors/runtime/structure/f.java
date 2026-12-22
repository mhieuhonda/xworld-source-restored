package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.annotation.Annotation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends e implements hc.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Annotation f31020b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull Annotation annotation) {
        super(fVar, null);
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        this.f31020b = annotation;
    }

    @Override // hc.c
    @NotNull
    public hc.a getAnnotation() {
        return new d(this.f31020b);
    }
}
