package androidx.compose.ui.text.font;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class a0 {
    public static final int $stable = 0;

    @NotNull
    public static final a0 INSTANCE = new a0();

    public interface a {
        @NotNull
        String getAxisName();

        boolean getNeedsDensity();

        float toVariationValue(o4.e eVar);
    }

    public static final class b implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f10406a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f10407b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f10408c;

        public b(@NotNull String str, float f10) {
            this.f10406a = str;
            this.f10407b = f10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.areEqual(getAxisName(), bVar.getAxisName()) && this.f10407b == bVar.f10407b;
        }

        @Override // androidx.compose.ui.text.font.a0.a
        @NotNull
        public String getAxisName() {
            return this.f10406a;
        }

        @Override // androidx.compose.ui.text.font.a0.a
        public boolean getNeedsDensity() {
            return this.f10408c;
        }

        public final float getValue() {
            return this.f10407b;
        }

        public int hashCode() {
            return (getAxisName().hashCode() * 31) + Float.floatToIntBits(this.f10407b);
        }

        @NotNull
        public String toString() {
            return "FontVariation.Setting(axisName='" + getAxisName() + "', value=" + this.f10407b + ')';
        }

        @Override // androidx.compose.ui.text.font.a0.a
        public float toVariationValue(o4.e eVar) {
            return this.f10407b;
        }
    }

    public static final class c implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f10409a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f10410b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f10411c;

        public c(@NotNull String str, int i10) {
            this.f10409a = str;
            this.f10410b = i10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.areEqual(getAxisName(), cVar.getAxisName()) && this.f10410b == cVar.f10410b;
        }

        @Override // androidx.compose.ui.text.font.a0.a
        @NotNull
        public String getAxisName() {
            return this.f10409a;
        }

        @Override // androidx.compose.ui.text.font.a0.a
        public boolean getNeedsDensity() {
            return this.f10411c;
        }

        public final int getValue() {
            return this.f10410b;
        }

        public int hashCode() {
            return (getAxisName().hashCode() * 31) + this.f10410b;
        }

        @NotNull
        public String toString() {
            return "FontVariation.Setting(axisName='" + getAxisName() + "', value=" + this.f10410b + ')';
        }

        @Override // androidx.compose.ui.text.font.a0.a
        public float toVariationValue(o4.e eVar) {
            return this.f10410b;
        }
    }

    public static final class d implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f10412a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f10413b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f10414c;

        public /* synthetic */ d(String str, long j10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, j10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Intrinsics.areEqual(getAxisName(), dVar.getAxisName()) && o4.x.m5780equalsimpl0(this.f10413b, dVar.f10413b);
        }

        @Override // androidx.compose.ui.text.font.a0.a
        @NotNull
        public String getAxisName() {
            return this.f10412a;
        }

        @Override // androidx.compose.ui.text.font.a0.a
        public boolean getNeedsDensity() {
            return this.f10414c;
        }

        /* JADX INFO: renamed from: getValue-XSAIIZE, reason: not valid java name */
        public final long m3396getValueXSAIIZE() {
            return this.f10413b;
        }

        public int hashCode() {
            return (getAxisName().hashCode() * 31) + o4.x.m5784hashCodeimpl(this.f10413b);
        }

        @NotNull
        public String toString() {
            return "FontVariation.Setting(axisName='" + getAxisName() + "', value=" + ((Object) o4.x.m5790toStringimpl(this.f10413b)) + ')';
        }

        @Override // androidx.compose.ui.text.font.a0.a
        public float toVariationValue(o4.e eVar) {
            if (eVar != null) {
                return o4.x.m5783getValueimpl(this.f10413b) * eVar.getFontScale();
            }
            throw new IllegalArgumentException("density must not be null");
        }

        public d(String str, long j10) {
            this.f10412a = str;
            this.f10413b = j10;
            this.f10414c = true;
        }
    }

    public static final class e {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List f10415a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f10416b;

        public e(@NotNull a... aVarArr) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            boolean z10 = false;
            for (a aVar : aVarArr) {
                String axisName = aVar.getAxisName();
                Object arrayList = linkedHashMap.get(axisName);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(axisName, arrayList);
                }
                ((List) arrayList).add(aVar);
            }
            ArrayList arrayList2 = new ArrayList();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                String str = (String) entry.getKey();
                List list = (List) entry.getValue();
                if (list.size() != 1) {
                    throw new IllegalArgumentException(('\'' + str + "' must be unique. Actual [ [" + kotlin.collections.p0.joinToString$default(list, null, null, null, 0, null, null, 63, null) + kotlinx.serialization.json.internal.b.END_LIST).toString());
                }
                kotlin.collections.k0.addAll(arrayList2, list);
            }
            ArrayList arrayList3 = new ArrayList(arrayList2);
            this.f10415a = arrayList3;
            int size = arrayList3.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    break;
                }
                if (((a) arrayList3.get(i10)).getNeedsDensity()) {
                    z10 = true;
                    break;
                }
                i10++;
            }
            this.f10416b = z10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof e) && Intrinsics.areEqual(this.f10415a, ((e) obj).f10415a);
        }

        public final boolean getNeedsDensity$ui_text_release() {
            return this.f10416b;
        }

        @NotNull
        public final List<a> getSettings() {
            return this.f10415a;
        }

        public int hashCode() {
            return this.f10415a.hashCode();
        }
    }

    @NotNull
    public final a Setting(@NotNull String str, float f10) {
        if (str.length() == 4) {
            return new b(str, f10);
        }
        throw new IllegalArgumentException(("Name must be exactly four characters. Actual: '" + str + '\'').toString());
    }

    @NotNull
    /* JADX INFO: renamed from: Settings-6EWAqTQ, reason: not valid java name */
    public final e m3394Settings6EWAqTQ(@NotNull b0 b0Var, int i10, @NotNull a... aVarArr) {
        SpreadBuilder spreadBuilder = new SpreadBuilder(3);
        spreadBuilder.add(weight(b0Var.getWeight()));
        spreadBuilder.add(italic(i10));
        spreadBuilder.addSpread(aVarArr);
        return new e((a[]) spreadBuilder.toArray(new a[spreadBuilder.size()]));
    }

    @NotNull
    public final a grade(int i10) {
        if (-1000 > i10 || i10 >= 1001) {
            throw new IllegalArgumentException("'GRAD' must be in -1000..1000");
        }
        return new c("GRAD", i10);
    }

    @NotNull
    public final a italic(float f10) {
        if (0.0f <= f10 && f10 <= 1.0f) {
            return new b("ital", f10);
        }
        throw new IllegalArgumentException(("'ital' must be in 0.0f..1.0f. Actual: " + f10).toString());
    }

    @NotNull
    /* JADX INFO: renamed from: opticalSizing--R2X_6o, reason: not valid java name */
    public final a m3395opticalSizingR2X_6o(long j10) {
        if (o4.x.m5786isSpimpl(j10)) {
            return new d("opsz", j10, null);
        }
        throw new IllegalArgumentException("'opsz' must be provided in sp units");
    }

    @NotNull
    public final a slant(float f10) {
        if (-90.0f <= f10 && f10 <= 90.0f) {
            return new b("slnt", f10);
        }
        throw new IllegalArgumentException(("'slnt' must be in -90f..90f. Actual: " + f10).toString());
    }

    @NotNull
    public final a weight(int i10) {
        if (1 <= i10 && i10 < 1001) {
            return new c("wght", i10);
        }
        throw new IllegalArgumentException(("'wght' value must be in [1, 1000]. Actual: " + i10).toString());
    }

    @NotNull
    public final a width(float f10) {
        if (f10 > 0.0f) {
            return new b("wdth", f10);
        }
        throw new IllegalArgumentException(("'wdth' must be strictly > 0.0f. Actual: " + f10).toString());
    }
}
