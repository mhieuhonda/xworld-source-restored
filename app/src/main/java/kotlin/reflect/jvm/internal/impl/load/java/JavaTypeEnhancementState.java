package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class JavaTypeEnhancementState {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final JavaTypeEnhancementState f31051d = new JavaTypeEnhancementState(p.getDefaultJsr305Settings$default(null, 1, null), JavaTypeEnhancementState$Companion$DEFAULT$1.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Jsr305Settings f31052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function1 f31053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f31054c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final JavaTypeEnhancementState getDEFAULT() {
            return JavaTypeEnhancementState.f31051d;
        }

        public a() {
        }
    }

    public JavaTypeEnhancementState(@NotNull Jsr305Settings jsr305, @NotNull Function1<? super kotlin.reflect.jvm.internal.impl.name.c, ? extends ReportLevel> getReportLevelForAnnotation) {
        Intrinsics.checkNotNullParameter(jsr305, "jsr305");
        Intrinsics.checkNotNullParameter(getReportLevelForAnnotation, "getReportLevelForAnnotation");
        this.f31052a = jsr305;
        this.f31053b = getReportLevelForAnnotation;
        this.f31054c = jsr305.isDisabled() || getReportLevelForAnnotation.invoke(p.getJSPECIFY_ANNOTATIONS_PACKAGE()) == ReportLevel.IGNORE;
    }

    public final boolean getDisabledDefaultAnnotations() {
        return this.f31054c;
    }

    @NotNull
    public final Function1<kotlin.reflect.jvm.internal.impl.name.c, ReportLevel> getGetReportLevelForAnnotation() {
        return this.f31053b;
    }

    @NotNull
    public final Jsr305Settings getJsr305() {
        return this.f31052a;
    }

    @NotNull
    public String toString() {
        return "JavaTypeEnhancementState(jsr305=" + this.f31052a + ", getReportLevelForAnnotation=" + this.f31053b + ')';
    }
}
