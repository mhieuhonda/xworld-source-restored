package androidx.compose.foundation.text;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class j {
    public static final int $stable = 0;

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final j f6077g = new j(null, null, null, null, null, null, 63, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f6078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function1 f6079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f6080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f6081d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f6082e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function1 f6083f;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getDefault$annotations() {
        }

        @NotNull
        public final j getDefault() {
            return j.f6077g;
        }

        public a() {
        }
    }

    public j() {
        this(null, null, null, null, null, null, 63, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.areEqual(this.f6078a, jVar.f6078a) && Intrinsics.areEqual(this.f6079b, jVar.f6079b) && Intrinsics.areEqual(this.f6080c, jVar.f6080c) && Intrinsics.areEqual(this.f6081d, jVar.f6081d) && Intrinsics.areEqual(this.f6082e, jVar.f6082e) && Intrinsics.areEqual(this.f6083f, jVar.f6083f);
    }

    public final Function1<i, Unit> getOnDone() {
        return this.f6078a;
    }

    public final Function1<i, Unit> getOnGo() {
        return this.f6079b;
    }

    public final Function1<i, Unit> getOnNext() {
        return this.f6080c;
    }

    public final Function1<i, Unit> getOnPrevious() {
        return this.f6081d;
    }

    public final Function1<i, Unit> getOnSearch() {
        return this.f6082e;
    }

    public final Function1<i, Unit> getOnSend() {
        return this.f6083f;
    }

    public int hashCode() {
        Function1 function1 = this.f6078a;
        int iHashCode = (function1 != null ? function1.hashCode() : 0) * 31;
        Function1 function12 = this.f6079b;
        int iHashCode2 = (iHashCode + (function12 != null ? function12.hashCode() : 0)) * 31;
        Function1 function13 = this.f6080c;
        int iHashCode3 = (iHashCode2 + (function13 != null ? function13.hashCode() : 0)) * 31;
        Function1 function14 = this.f6081d;
        int iHashCode4 = (iHashCode3 + (function14 != null ? function14.hashCode() : 0)) * 31;
        Function1 function15 = this.f6082e;
        int iHashCode5 = (iHashCode4 + (function15 != null ? function15.hashCode() : 0)) * 31;
        Function1 function16 = this.f6083f;
        return iHashCode5 + (function16 != null ? function16.hashCode() : 0);
    }

    public j(Function1<? super i, Unit> function1, Function1<? super i, Unit> function12, Function1<? super i, Unit> function13, Function1<? super i, Unit> function14, Function1<? super i, Unit> function15, Function1<? super i, Unit> function16) {
        this.f6078a = function1;
        this.f6079b = function12;
        this.f6080c = function13;
        this.f6081d = function14;
        this.f6082e = function15;
        this.f6083f = function16;
    }

    public /* synthetic */ j(Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15, Function1 function16, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : function1, (i10 & 2) != 0 ? null : function12, (i10 & 4) != 0 ? null : function13, (i10 & 8) != 0 ? null : function14, (i10 & 16) != 0 ? null : function15, (i10 & 32) != 0 ? null : function16);
    }
}
