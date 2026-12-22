package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.List;
import java.util.Map;
import kotlin.collections.c1;
import kotlin.collections.e0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class Jsr305Settings {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReportLevel f31055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ReportLevel f31056b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f31057c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlin.i f31058d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f31059e;

    public Jsr305Settings(@NotNull ReportLevel globalLevel, ReportLevel reportLevel, @NotNull Map<kotlin.reflect.jvm.internal.impl.name.c, ? extends ReportLevel> userDefinedLevelForSpecificAnnotation) {
        Intrinsics.checkNotNullParameter(globalLevel, "globalLevel");
        Intrinsics.checkNotNullParameter(userDefinedLevelForSpecificAnnotation, "userDefinedLevelForSpecificAnnotation");
        this.f31055a = globalLevel;
        this.f31056b = reportLevel;
        this.f31057c = userDefinedLevelForSpecificAnnotation;
        this.f31058d = kotlin.j.lazy(new Function0<String[]>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.Jsr305Settings$description$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String[] invoke() {
                Jsr305Settings jsr305Settings = this.this$0;
                List listCreateListBuilder = e0.createListBuilder();
                listCreateListBuilder.add(jsr305Settings.getGlobalLevel().getDescription());
                ReportLevel migrationLevel = jsr305Settings.getMigrationLevel();
                if (migrationLevel != null) {
                    listCreateListBuilder.add("under-migration:" + migrationLevel.getDescription());
                }
                for (Map.Entry<kotlin.reflect.jvm.internal.impl.name.c, ReportLevel> entry : jsr305Settings.getUserDefinedLevelForSpecificAnnotation().entrySet()) {
                    listCreateListBuilder.add('@' + entry.getKey() + kotlinx.serialization.json.internal.b.COLON + entry.getValue().getDescription());
                }
                return (String[]) e0.build(listCreateListBuilder).toArray(new String[0]);
            }
        });
        ReportLevel reportLevel2 = ReportLevel.IGNORE;
        this.f31059e = globalLevel == reportLevel2 && reportLevel == reportLevel2 && userDefinedLevelForSpecificAnnotation.isEmpty();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Jsr305Settings)) {
            return false;
        }
        Jsr305Settings jsr305Settings = (Jsr305Settings) obj;
        return this.f31055a == jsr305Settings.f31055a && this.f31056b == jsr305Settings.f31056b && Intrinsics.areEqual(this.f31057c, jsr305Settings.f31057c);
    }

    @NotNull
    public final ReportLevel getGlobalLevel() {
        return this.f31055a;
    }

    public final ReportLevel getMigrationLevel() {
        return this.f31056b;
    }

    @NotNull
    public final Map<kotlin.reflect.jvm.internal.impl.name.c, ReportLevel> getUserDefinedLevelForSpecificAnnotation() {
        return this.f31057c;
    }

    public int hashCode() {
        int iHashCode = this.f31055a.hashCode() * 31;
        ReportLevel reportLevel = this.f31056b;
        return ((iHashCode + (reportLevel == null ? 0 : reportLevel.hashCode())) * 31) + this.f31057c.hashCode();
    }

    public final boolean isDisabled() {
        return this.f31059e;
    }

    @NotNull
    public String toString() {
        return "Jsr305Settings(globalLevel=" + this.f31055a + ", migrationLevel=" + this.f31056b + ", userDefinedLevelForSpecificAnnotation=" + this.f31057c + ')';
    }

    public /* synthetic */ Jsr305Settings(ReportLevel reportLevel, ReportLevel reportLevel2, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(reportLevel, (i10 & 2) != 0 ? null : reportLevel2, (i10 & 4) != 0 ? c1.emptyMap() : map);
    }
}
