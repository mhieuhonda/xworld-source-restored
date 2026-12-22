package androidx.compose.foundation.gestures.snapping;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f5003b = m468constructorimpl(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f5004c = m468constructorimpl(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f5005d = m468constructorimpl(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5006a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getClosestItem-bbeMdSM, reason: not valid java name */
        public final int m474getClosestItembbeMdSM() {
            return c.f5003b;
        }

        /* JADX INFO: renamed from: getNextItem-bbeMdSM, reason: not valid java name */
        public final int m475getNextItembbeMdSM() {
            return c.f5004c;
        }

        /* JADX INFO: renamed from: getPreviousItem-bbeMdSM, reason: not valid java name */
        public final int m476getPreviousItembbeMdSM() {
            return c.f5005d;
        }

        public a() {
        }
    }

    public /* synthetic */ c(int i10) {
        this.f5006a = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ c m467boximpl(int i10) {
        return new c(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m468constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m469equalsimpl(int i10, Object obj) {
        return (obj instanceof c) && i10 == ((c) obj).m473unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m470equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m471hashCodeimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m472toStringimpl(int i10) {
        return "FinalSnappingItem(value=" + i10 + ')';
    }

    public boolean equals(Object obj) {
        return m469equalsimpl(this.f5006a, obj);
    }

    public int hashCode() {
        return m471hashCodeimpl(this.f5006a);
    }

    public String toString() {
        return m472toStringimpl(this.f5006a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m473unboximpl() {
        return this.f5006a;
    }
}
