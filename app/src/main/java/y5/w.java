package y5;

import android.adservices.common.FrequencyCapFilters;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class w {
    public static final int AD_EVENT_TYPE_CLICK = 3;
    public static final int AD_EVENT_TYPE_IMPRESSION = 1;
    public static final int AD_EVENT_TYPE_VIEW = 2;
    public static final int AD_EVENT_TYPE_WIN = 0;

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f47848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f47849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f47850c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f47851d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public w() {
        this(null, null, null, null, 15, null);
    }

    public final List a(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((y) it.next()).convertToAdServices$ads_adservices_release());
        }
        return arrayList;
    }

    @NotNull
    public final FrequencyCapFilters convertToAdServices$ads_adservices_release() {
        FrequencyCapFilters frequencyCapFiltersBuild = q.a().setKeyedFrequencyCapsForWinEvents(a(this.f47848a)).setKeyedFrequencyCapsForImpressionEvents(a(this.f47849b)).setKeyedFrequencyCapsForViewEvents(a(this.f47850c)).setKeyedFrequencyCapsForClickEvents(a(this.f47851d)).build();
        Intrinsics.checkNotNullExpressionValue(frequencyCapFiltersBuild, "Builder()\n            .s…   )\n            .build()");
        return frequencyCapFiltersBuild;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return Intrinsics.areEqual(this.f47848a, wVar.f47848a) && Intrinsics.areEqual(this.f47849b, wVar.f47849b) && Intrinsics.areEqual(this.f47850c, wVar.f47850c) && Intrinsics.areEqual(this.f47851d, wVar.f47851d);
    }

    @NotNull
    public final List<y> getKeyedFrequencyCapsForClickEvents() {
        return this.f47851d;
    }

    @NotNull
    public final List<y> getKeyedFrequencyCapsForImpressionEvents() {
        return this.f47849b;
    }

    @NotNull
    public final List<y> getKeyedFrequencyCapsForViewEvents() {
        return this.f47850c;
    }

    @NotNull
    public final List<y> getKeyedFrequencyCapsForWinEvents() {
        return this.f47848a;
    }

    public int hashCode() {
        return (((((this.f47848a.hashCode() * 31) + this.f47849b.hashCode()) * 31) + this.f47850c.hashCode()) * 31) + this.f47851d.hashCode();
    }

    @NotNull
    public String toString() {
        return "FrequencyCapFilters: keyedFrequencyCapsForWinEvents=" + this.f47848a + ", keyedFrequencyCapsForImpressionEvents=" + this.f47849b + ", keyedFrequencyCapsForViewEvents=" + this.f47850c + ", keyedFrequencyCapsForClickEvents=" + this.f47851d;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public w(@NotNull List<y> keyedFrequencyCapsForWinEvents) {
        this(keyedFrequencyCapsForWinEvents, null, null, null, 14, null);
        Intrinsics.checkNotNullParameter(keyedFrequencyCapsForWinEvents, "keyedFrequencyCapsForWinEvents");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public w(@NotNull List<y> keyedFrequencyCapsForWinEvents, @NotNull List<y> keyedFrequencyCapsForImpressionEvents) {
        this(keyedFrequencyCapsForWinEvents, keyedFrequencyCapsForImpressionEvents, null, null, 12, null);
        Intrinsics.checkNotNullParameter(keyedFrequencyCapsForWinEvents, "keyedFrequencyCapsForWinEvents");
        Intrinsics.checkNotNullParameter(keyedFrequencyCapsForImpressionEvents, "keyedFrequencyCapsForImpressionEvents");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public w(@NotNull List<y> keyedFrequencyCapsForWinEvents, @NotNull List<y> keyedFrequencyCapsForImpressionEvents, @NotNull List<y> keyedFrequencyCapsForViewEvents) {
        this(keyedFrequencyCapsForWinEvents, keyedFrequencyCapsForImpressionEvents, keyedFrequencyCapsForViewEvents, null, 8, null);
        Intrinsics.checkNotNullParameter(keyedFrequencyCapsForWinEvents, "keyedFrequencyCapsForWinEvents");
        Intrinsics.checkNotNullParameter(keyedFrequencyCapsForImpressionEvents, "keyedFrequencyCapsForImpressionEvents");
        Intrinsics.checkNotNullParameter(keyedFrequencyCapsForViewEvents, "keyedFrequencyCapsForViewEvents");
    }

    public w(@NotNull List<y> keyedFrequencyCapsForWinEvents, @NotNull List<y> keyedFrequencyCapsForImpressionEvents, @NotNull List<y> keyedFrequencyCapsForViewEvents, @NotNull List<y> keyedFrequencyCapsForClickEvents) {
        Intrinsics.checkNotNullParameter(keyedFrequencyCapsForWinEvents, "keyedFrequencyCapsForWinEvents");
        Intrinsics.checkNotNullParameter(keyedFrequencyCapsForImpressionEvents, "keyedFrequencyCapsForImpressionEvents");
        Intrinsics.checkNotNullParameter(keyedFrequencyCapsForViewEvents, "keyedFrequencyCapsForViewEvents");
        Intrinsics.checkNotNullParameter(keyedFrequencyCapsForClickEvents, "keyedFrequencyCapsForClickEvents");
        this.f47848a = keyedFrequencyCapsForWinEvents;
        this.f47849b = keyedFrequencyCapsForImpressionEvents;
        this.f47850c = keyedFrequencyCapsForViewEvents;
        this.f47851d = keyedFrequencyCapsForClickEvents;
    }

    public /* synthetic */ w(List list, List list2, List list3, List list4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? f0.emptyList() : list, (i10 & 2) != 0 ? f0.emptyList() : list2, (i10 & 4) != 0 ? f0.emptyList() : list3, (i10 & 8) != 0 ? f0.emptyList() : list4);
    }
}
