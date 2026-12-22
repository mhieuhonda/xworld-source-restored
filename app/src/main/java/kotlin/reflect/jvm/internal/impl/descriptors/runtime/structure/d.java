package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.e;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends n implements hc.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Annotation f31018a;

    public d(@NotNull Annotation annotation) {
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        this.f31018a = annotation;
    }

    public boolean equals(Object obj) {
        return (obj instanceof d) && this.f31018a == ((d) obj).f31018a;
    }

    @NotNull
    public final Annotation getAnnotation() {
        return this.f31018a;
    }

    @Override // hc.a
    @NotNull
    public Collection<hc.b> getArguments() throws IllegalAccessException, InvocationTargetException {
        Method[] declaredMethods = tb.a.getJavaClass(tb.a.getAnnotationClass(this.f31018a)).getDeclaredMethods();
        Intrinsics.checkNotNullExpressionValue(declaredMethods, "annotation.annotationClass.java.declaredMethods");
        ArrayList arrayList = new ArrayList(declaredMethods.length);
        for (Method method : declaredMethods) {
            e.a aVar = e.Factory;
            Object objInvoke = method.invoke(this.f31018a, null);
            Intrinsics.checkNotNullExpressionValue(objInvoke, "method.invoke(annotation)");
            arrayList.add(aVar.create(objInvoke, kotlin.reflect.jvm.internal.impl.name.f.identifier(method.getName())));
        }
        return arrayList;
    }

    @Override // hc.a
    @NotNull
    public kotlin.reflect.jvm.internal.impl.name.b getClassId() {
        return ReflectClassUtilKt.getClassId(tb.a.getJavaClass(tb.a.getAnnotationClass(this.f31018a)));
    }

    public int hashCode() {
        return System.identityHashCode(this.f31018a);
    }

    @Override // hc.a
    public boolean isFreshlySupportedTypeUseAnnotation() {
        return false;
    }

    @Override // hc.a
    public boolean isIdeExternalAnnotation() {
        return false;
    }

    @NotNull
    public String toString() {
        return d.class.getName() + ": " + this.f31018a;
    }

    @Override // hc.a
    @NotNull
    public ReflectJavaClass resolve() {
        return new ReflectJavaClass(tb.a.getJavaClass(tb.a.getAnnotationClass(this.f31018a)));
    }
}
