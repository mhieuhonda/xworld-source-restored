package cd;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KTypeProjection;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class x0 implements kotlin.reflect.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.reflect.q f16699a;

    public x0(@NotNull kotlin.reflect.q origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.f16699a = origin;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        kotlin.reflect.q qVar = this.f16699a;
        x0 x0Var = obj instanceof x0 ? (x0) obj : null;
        if (!Intrinsics.areEqual(qVar, x0Var != null ? x0Var.f16699a : null)) {
            return false;
        }
        kotlin.reflect.f classifier = getClassifier();
        if (classifier instanceof kotlin.reflect.d) {
            kotlin.reflect.q qVar2 = obj instanceof kotlin.reflect.q ? (kotlin.reflect.q) obj : null;
            kotlin.reflect.f classifier2 = qVar2 != null ? qVar2.getClassifier() : null;
            if (classifier2 != null && (classifier2 instanceof kotlin.reflect.d)) {
                return Intrinsics.areEqual(tb.a.getJavaClass((kotlin.reflect.d) classifier), tb.a.getJavaClass((kotlin.reflect.d) classifier2));
            }
        }
        return false;
    }

    @Override // kotlin.reflect.q, kotlin.reflect.b
    @NotNull
    public List<Annotation> getAnnotations() {
        return this.f16699a.getAnnotations();
    }

    @Override // kotlin.reflect.q
    @NotNull
    public List<KTypeProjection> getArguments() {
        return this.f16699a.getArguments();
    }

    @Override // kotlin.reflect.q
    public kotlin.reflect.f getClassifier() {
        return this.f16699a.getClassifier();
    }

    public int hashCode() {
        return this.f16699a.hashCode();
    }

    @Override // kotlin.reflect.q
    public boolean isMarkedNullable() {
        return this.f16699a.isMarkedNullable();
    }

    @NotNull
    public String toString() {
        return "KTypeWrapper: " + this.f16699a;
    }
}
