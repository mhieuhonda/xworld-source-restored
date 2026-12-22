package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class q {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final q f31289d = new q(ReportLevel.STRICT, null, null, 6, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReportLevel f31290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlin.g f31291b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ReportLevel f31292c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final q getDEFAULT() {
            return q.f31289d;
        }

        public a() {
        }
    }

    public q(@NotNull ReportLevel reportLevelBefore, kotlin.g gVar, @NotNull ReportLevel reportLevelAfter) {
        Intrinsics.checkNotNullParameter(reportLevelBefore, "reportLevelBefore");
        Intrinsics.checkNotNullParameter(reportLevelAfter, "reportLevelAfter");
        this.f31290a = reportLevelBefore;
        this.f31291b = gVar;
        this.f31292c = reportLevelAfter;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f31290a == qVar.f31290a && Intrinsics.areEqual(this.f31291b, qVar.f31291b) && this.f31292c == qVar.f31292c;
    }

    @NotNull
    public final ReportLevel getReportLevelAfter() {
        return this.f31292c;
    }

    @NotNull
    public final ReportLevel getReportLevelBefore() {
        return this.f31290a;
    }

    public final kotlin.g getSinceVersion() {
        return this.f31291b;
    }

    public int hashCode() {
        int iHashCode = this.f31290a.hashCode() * 31;
        kotlin.g gVar = this.f31291b;
        return ((iHashCode + (gVar == null ? 0 : gVar.getVersion())) * 31) + this.f31292c.hashCode();
    }

    @NotNull
    public String toString() {
        return "JavaNullabilityAnnotationsStatus(reportLevelBefore=" + this.f31290a + ", sinceVersion=" + this.f31291b + ", reportLevelAfter=" + this.f31292c + ')';
    }

    public /* synthetic */ q(ReportLevel reportLevel, kotlin.g gVar, ReportLevel reportLevel2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(reportLevel, (i10 & 2) != 0 ? new kotlin.g(1, 0) : gVar, (i10 & 4) != 0 ? reportLevel : reportLevel2);
    }
}
