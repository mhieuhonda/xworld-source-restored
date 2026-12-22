package androidx.compose.foundation.lazy.layout;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f5615a;

    public /* synthetic */ e0(Object obj) {
        this.f5615a = obj;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ e0 m734boximpl(Object obj) {
        return new e0(obj);
    }

    @NotNull
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static <T> Object m735constructorimpl(T t10) {
        return t10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m736equalsimpl(Object obj, Object obj2) {
        return (obj2 instanceof e0) && Intrinsics.areEqual(obj, ((e0) obj2).m740unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m737equalsimpl0(Object obj, Object obj2) {
        return Intrinsics.areEqual(obj, obj2);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m738hashCodeimpl(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m739toStringimpl(Object obj) {
        return "StableValue(value=" + obj + ')';
    }

    public boolean equals(Object obj) {
        return m736equalsimpl(this.f5615a, obj);
    }

    public final Object getValue() {
        return this.f5615a;
    }

    public int hashCode() {
        return m738hashCodeimpl(this.f5615a);
    }

    public String toString() {
        return m739toStringimpl(this.f5615a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ Object m740unboximpl() {
        return this.f5615a;
    }
}
