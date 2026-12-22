package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.Pair;
import kotlin.collections.c1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.q;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kotlin.reflect.jvm.internal.impl.name.c f31281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final kotlin.reflect.jvm.internal.impl.name.c f31282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final kotlin.reflect.jvm.internal.impl.name.c f31283c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final kotlin.reflect.jvm.internal.impl.name.c f31284d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f31285e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final kotlin.reflect.jvm.internal.impl.name.c[] f31286f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final v f31287g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final q f31288h;

    static {
        kotlin.reflect.jvm.internal.impl.name.c cVar = new kotlin.reflect.jvm.internal.impl.name.c("org.jspecify.nullness");
        f31281a = cVar;
        kotlin.reflect.jvm.internal.impl.name.c cVar2 = new kotlin.reflect.jvm.internal.impl.name.c("org.jspecify.annotations");
        f31282b = cVar2;
        kotlin.reflect.jvm.internal.impl.name.c cVar3 = new kotlin.reflect.jvm.internal.impl.name.c("io.reactivex.rxjava3.annotations");
        f31283c = cVar3;
        kotlin.reflect.jvm.internal.impl.name.c cVar4 = new kotlin.reflect.jvm.internal.impl.name.c("org.checkerframework.checker.nullness.compatqual");
        f31284d = cVar4;
        String strAsString = cVar3.asString();
        Intrinsics.checkNotNullExpressionValue(strAsString, "RXJAVA3_ANNOTATIONS_PACKAGE.asString()");
        f31285e = strAsString;
        f31286f = new kotlin.reflect.jvm.internal.impl.name.c[]{new kotlin.reflect.jvm.internal.impl.name.c(strAsString + ".Nullable"), new kotlin.reflect.jvm.internal.impl.name.c(strAsString + ".NonNull")};
        kotlin.reflect.jvm.internal.impl.name.c cVar5 = new kotlin.reflect.jvm.internal.impl.name.c("org.jetbrains.annotations");
        q.a aVar = q.Companion;
        Pair pair = kotlin.m.to(cVar5, aVar.getDEFAULT());
        Pair pair2 = kotlin.m.to(new kotlin.reflect.jvm.internal.impl.name.c("androidx.annotation"), aVar.getDEFAULT());
        Pair pair3 = kotlin.m.to(new kotlin.reflect.jvm.internal.impl.name.c("android.support.annotation"), aVar.getDEFAULT());
        Pair pair4 = kotlin.m.to(new kotlin.reflect.jvm.internal.impl.name.c("android.annotation"), aVar.getDEFAULT());
        Pair pair5 = kotlin.m.to(new kotlin.reflect.jvm.internal.impl.name.c("com.android.annotations"), aVar.getDEFAULT());
        Pair pair6 = kotlin.m.to(new kotlin.reflect.jvm.internal.impl.name.c("org.eclipse.jdt.annotation"), aVar.getDEFAULT());
        Pair pair7 = kotlin.m.to(new kotlin.reflect.jvm.internal.impl.name.c("org.checkerframework.checker.nullness.qual"), aVar.getDEFAULT());
        Pair pair8 = kotlin.m.to(cVar4, aVar.getDEFAULT());
        Pair pair9 = kotlin.m.to(new kotlin.reflect.jvm.internal.impl.name.c("javax.annotation"), aVar.getDEFAULT());
        Pair pair10 = kotlin.m.to(new kotlin.reflect.jvm.internal.impl.name.c("edu.umd.cs.findbugs.annotations"), aVar.getDEFAULT());
        Pair pair11 = kotlin.m.to(new kotlin.reflect.jvm.internal.impl.name.c("io.reactivex.annotations"), aVar.getDEFAULT());
        kotlin.reflect.jvm.internal.impl.name.c cVar6 = new kotlin.reflect.jvm.internal.impl.name.c("androidx.annotation.RecentlyNullable");
        ReportLevel reportLevel = ReportLevel.WARN;
        Pair pair12 = kotlin.m.to(cVar6, new q(reportLevel, null, null, 4, null));
        Pair pair13 = kotlin.m.to(new kotlin.reflect.jvm.internal.impl.name.c("androidx.annotation.RecentlyNonNull"), new q(reportLevel, null, null, 4, null));
        Pair pair14 = kotlin.m.to(new kotlin.reflect.jvm.internal.impl.name.c("lombok"), aVar.getDEFAULT());
        kotlin.g gVar = new kotlin.g(1, 9);
        ReportLevel reportLevel2 = ReportLevel.STRICT;
        f31287g = new NullabilityAnnotationStatesImpl(c1.mapOf(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, pair11, pair12, pair13, pair14, kotlin.m.to(cVar, new q(reportLevel, gVar, reportLevel2)), kotlin.m.to(cVar2, new q(reportLevel, new kotlin.g(1, 9), reportLevel2)), kotlin.m.to(cVar3, new q(reportLevel, new kotlin.g(1, 8), reportLevel2))));
        f31288h = new q(reportLevel, null, null, 4, null);
    }

    @NotNull
    public static final Jsr305Settings getDefaultJsr305Settings(@NotNull kotlin.g configuredKotlinVersion) {
        Intrinsics.checkNotNullParameter(configuredKotlinVersion, "configuredKotlinVersion");
        q qVar = f31288h;
        ReportLevel reportLevelBefore = (qVar.getSinceVersion() == null || qVar.getSinceVersion().compareTo(configuredKotlinVersion) > 0) ? qVar.getReportLevelBefore() : qVar.getReportLevelAfter();
        return new Jsr305Settings(reportLevelBefore, getDefaultMigrationJsr305ReportLevelForGivenGlobal(reportLevelBefore), null, 4, null);
    }

    public static /* synthetic */ Jsr305Settings getDefaultJsr305Settings$default(kotlin.g gVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            gVar = kotlin.g.CURRENT;
        }
        return getDefaultJsr305Settings(gVar);
    }

    public static final ReportLevel getDefaultMigrationJsr305ReportLevelForGivenGlobal(@NotNull ReportLevel globalReportLevel) {
        Intrinsics.checkNotNullParameter(globalReportLevel, "globalReportLevel");
        if (globalReportLevel == ReportLevel.WARN) {
            return null;
        }
        return globalReportLevel;
    }

    @NotNull
    public static final ReportLevel getDefaultReportLevelForAnnotation(@NotNull kotlin.reflect.jvm.internal.impl.name.c annotationFqName) {
        Intrinsics.checkNotNullParameter(annotationFqName, "annotationFqName");
        return getReportLevelForAnnotation$default(annotationFqName, v.Companion.getEMPTY(), null, 4, null);
    }

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.c getJSPECIFY_ANNOTATIONS_PACKAGE() {
        return f31282b;
    }

    @NotNull
    public static final kotlin.reflect.jvm.internal.impl.name.c[] getRXJAVA3_ANNOTATIONS() {
        return f31286f;
    }

    @NotNull
    public static final ReportLevel getReportLevelForAnnotation(@NotNull kotlin.reflect.jvm.internal.impl.name.c annotation, @NotNull v configuredReportLevels, @NotNull kotlin.g configuredKotlinVersion) {
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        Intrinsics.checkNotNullParameter(configuredReportLevels, "configuredReportLevels");
        Intrinsics.checkNotNullParameter(configuredKotlinVersion, "configuredKotlinVersion");
        ReportLevel reportLevel = (ReportLevel) configuredReportLevels.get(annotation);
        if (reportLevel != null) {
            return reportLevel;
        }
        q qVar = (q) f31287g.get(annotation);
        return qVar == null ? ReportLevel.IGNORE : (qVar.getSinceVersion() == null || qVar.getSinceVersion().compareTo(configuredKotlinVersion) > 0) ? qVar.getReportLevelBefore() : qVar.getReportLevelAfter();
    }

    public static /* synthetic */ ReportLevel getReportLevelForAnnotation$default(kotlin.reflect.jvm.internal.impl.name.c cVar, v vVar, kotlin.g gVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            gVar = new kotlin.g(1, 7, 20);
        }
        return getReportLevelForAnnotation(cVar, vVar, gVar);
    }
}
