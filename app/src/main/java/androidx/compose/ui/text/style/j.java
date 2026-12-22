package androidx.compose.ui.text.style;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class j {
    public static final int $stable = 0;

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j f10719b = new j(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j f10720c = new j(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final j f10721d = new j(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10722a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getLineThrough$annotations() {
        }

        public static /* synthetic */ void getNone$annotations() {
        }

        public static /* synthetic */ void getUnderline$annotations() {
        }

        @NotNull
        public final j combine(@NotNull List<j> list) {
            Integer numValueOf = 0;
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                numValueOf = Integer.valueOf(numValueOf.intValue() | list.get(i10).getMask());
            }
            return new j(numValueOf.intValue());
        }

        @NotNull
        public final j getLineThrough() {
            return j.f10721d;
        }

        @NotNull
        public final j getNone() {
            return j.f10719b;
        }

        @NotNull
        public final j getUnderline() {
            return j.f10720c;
        }

        public a() {
        }
    }

    public j(int i10) {
        this.f10722a = i10;
    }

    public final boolean contains(@NotNull j jVar) {
        int i10 = this.f10722a;
        return (jVar.f10722a | i10) == i10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j) && this.f10722a == ((j) obj).f10722a;
    }

    public final int getMask() {
        return this.f10722a;
    }

    public int hashCode() {
        return this.f10722a;
    }

    @NotNull
    public final j plus(@NotNull j jVar) {
        return new j(jVar.f10722a | this.f10722a);
    }

    @NotNull
    public String toString() {
        if (this.f10722a == 0) {
            return "TextDecoration.None";
        }
        ArrayList arrayList = new ArrayList();
        if ((this.f10722a & f10720c.f10722a) != 0) {
            arrayList.add("Underline");
        }
        if ((this.f10722a & f10721d.f10722a) != 0) {
            arrayList.add("LineThrough");
        }
        if (arrayList.size() == 1) {
            return "TextDecoration." + ((String) arrayList.get(0));
        }
        return "TextDecoration[" + q4.a.fastJoinToString$default(arrayList, ", ", null, null, 0, null, null, 62, null) + kotlinx.serialization.json.internal.b.END_LIST;
    }
}
