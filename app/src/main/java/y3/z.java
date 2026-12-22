package y3;

import androidx.compose.ui.autofill.AutofillType;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.f0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f47835e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f47836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public z3.h f47837b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f47838c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f47839d;

    @NotNull
    public static final a Companion = new a(null);
    public static final int $stable = 8;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            int i10;
            synchronized (this) {
                z.f47835e++;
                i10 = z.f47835e;
            }
            return i10;
        }

        public a() {
        }
    }

    public z(@NotNull List<? extends AutofillType> list, z3.h hVar, Function1<? super String, Unit> function1) {
        this.f47836a = list;
        this.f47837b = hVar;
        this.f47838c = function1;
        this.f47839d = Companion.a();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return Intrinsics.areEqual(this.f47836a, zVar.f47836a) && Intrinsics.areEqual(this.f47837b, zVar.f47837b) && Intrinsics.areEqual(this.f47838c, zVar.f47838c);
    }

    @NotNull
    public final List<AutofillType> getAutofillTypes() {
        return this.f47836a;
    }

    public final z3.h getBoundingBox() {
        return this.f47837b;
    }

    public final int getId() {
        return this.f47839d;
    }

    public final Function1<String, Unit> getOnFill() {
        return this.f47838c;
    }

    public int hashCode() {
        int iHashCode = this.f47836a.hashCode() * 31;
        z3.h hVar = this.f47837b;
        int iHashCode2 = (iHashCode + (hVar != null ? hVar.hashCode() : 0)) * 31;
        Function1 function1 = this.f47838c;
        return iHashCode2 + (function1 != null ? function1.hashCode() : 0);
    }

    public final void setBoundingBox(z3.h hVar) {
        this.f47837b = hVar;
    }

    public /* synthetic */ z(List list, z3.h hVar, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? f0.emptyList() : list, (i10 & 2) != 0 ? null : hVar, function1);
    }
}
