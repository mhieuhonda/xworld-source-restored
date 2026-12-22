package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.EnumMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EnumMap f31293a;

    public r(@NotNull EnumMap<AnnotationQualifierApplicabilityType, l> defaultQualifiers) {
        Intrinsics.checkNotNullParameter(defaultQualifiers, "defaultQualifiers");
        this.f31293a = defaultQualifiers;
    }

    public final l get(AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType) {
        return (l) this.f31293a.get(annotationQualifierApplicabilityType);
    }

    @NotNull
    public final EnumMap<AnnotationQualifierApplicabilityType, l> getDefaultQualifiers() {
        return this.f31293a;
    }
}
