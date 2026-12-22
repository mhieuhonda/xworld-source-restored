package pj;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f37597a;

    /* JADX WARN: Multi-variable type inference failed */
    public c() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ c copy$default(c cVar, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function1 = cVar.f37597a;
        }
        return cVar.copy(function1);
    }

    public final Function1<Object, Unit> component1() {
        return this.f37597a;
    }

    @NotNull
    public final c copy(Function1<Object, Unit> function1) {
        return new c(function1);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.areEqual(this.f37597a, ((c) obj).f37597a);
    }

    public final Function1<Object, Unit> getOnClose() {
        return this.f37597a;
    }

    public int hashCode() {
        Function1 function1 = this.f37597a;
        if (function1 == null) {
            return 0;
        }
        return function1.hashCode();
    }

    @NotNull
    public String toString() {
        return "Callbacks(onClose=" + this.f37597a + ')';
    }

    public c(Function1<Object, Unit> function1) {
        this.f37597a = function1;
    }

    public /* synthetic */ c(Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : function1);
    }
}
