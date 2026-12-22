package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import java.util.Iterator;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.g;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.e;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class LazyJavaAnnotations implements kotlin.reflect.jvm.internal.impl.descriptors.annotations.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f31134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hc.d f31135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f31136c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.storage.g f31137d;

    public LazyJavaAnnotations(@NotNull d c10, @NotNull hc.d annotationOwner, boolean z10) {
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(annotationOwner, "annotationOwner");
        this.f31134a = c10;
        this.f31135b = annotationOwner;
        this.f31136c = z10;
        this.f31137d = c10.getComponents().getStorageManager().createMemoizedFunctionWithNullableValues(new Function1<hc.a, kotlin.reflect.jvm.internal.impl.descriptors.annotations.c>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotations$annotationDescriptors$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final kotlin.reflect.jvm.internal.impl.descriptors.annotations.c invoke(@NotNull hc.a annotation) {
                Intrinsics.checkNotNullParameter(annotation, "annotation");
                return kotlin.reflect.jvm.internal.impl.load.java.components.b.INSTANCE.mapOrResolveJavaAnnotation(annotation, this.this$0.f31134a, this.this$0.f31136c);
            }
        });
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.e
    /* JADX INFO: renamed from: findAnnotation */
    public kotlin.reflect.jvm.internal.impl.descriptors.annotations.c mo5007findAnnotation(@NotNull kotlin.reflect.jvm.internal.impl.name.c fqName) {
        kotlin.reflect.jvm.internal.impl.descriptors.annotations.c cVar;
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        hc.a aVarFindAnnotation = this.f31135b.findAnnotation(fqName);
        return (aVarFindAnnotation == null || (cVar = (kotlin.reflect.jvm.internal.impl.descriptors.annotations.c) this.f31137d.invoke(aVarFindAnnotation)) == null) ? kotlin.reflect.jvm.internal.impl.load.java.components.b.INSTANCE.findMappedJavaAnnotation(fqName, this.f31135b, this.f31134a) : cVar;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.e
    public boolean hasAnnotation(@NotNull kotlin.reflect.jvm.internal.impl.name.c cVar) {
        return e.b.hasAnnotation(this, cVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.e
    public boolean isEmpty() {
        return this.f31135b.getAnnotations().isEmpty() && !this.f31135b.isDeprecatedInJavaDoc();
    }

    @Override // java.lang.Iterable
    @NotNull
    public Iterator<kotlin.reflect.jvm.internal.impl.descriptors.annotations.c> iterator() {
        return SequencesKt___SequencesKt.filterNotNull(SequencesKt___SequencesKt.plus((Sequence<? extends kotlin.reflect.jvm.internal.impl.descriptors.annotations.c>) SequencesKt___SequencesKt.map(p0.asSequence(this.f31135b.getAnnotations()), this.f31137d), kotlin.reflect.jvm.internal.impl.load.java.components.b.INSTANCE.findMappedJavaAnnotation(g.a.deprecated, this.f31135b, this.f31134a))).iterator();
    }

    public /* synthetic */ LazyJavaAnnotations(d dVar, hc.d dVar2, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(dVar, dVar2, (i10 & 4) != 0 ? false : z10);
    }
}
